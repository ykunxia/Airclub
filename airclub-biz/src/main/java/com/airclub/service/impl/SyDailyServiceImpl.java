package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrStaffDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.model.*;
import com.airclub.domain.SyDailyDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.SyDailyMapper;
import com.airclub.service.*;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

@Service("syDailyService")
public class SyDailyServiceImpl implements SyDailyService {

private Logger logger = LoggerFactory.getLogger(SyDailyServiceImpl.class);

	@Autowired
	private SyDailyMapper syDailyMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	SyDailyAuditTaskService syDailyAuditTaskService;
	@Autowired
	PortalMessageBoardService portalMessageBoardService;
	@Autowired
	PortalJobUserService portalJobUserService;

	@Autowired
	PortalJobService portalJobService;

	@Autowired
	PortalUserService portalUserService;

	@Autowired
	private CrStaffService crStaffService;

	@Autowired
	private SyPointConfigService syPointConfigService;

	@Autowired
	private SyPointRecordService syPointRecordService;

	@Autowired
	private CrStaffMapper crStaffMapper;

	@Autowired
	private PortalMessageRemindService portalMessageRemindService;

	@Transactional
	@Override
	public SyDailyDTO addEntity(SyDailyDTO syDailyDto) throws BaseException {
		logger.info("===addEntity:{}", JSON.toJSONString(syDailyDto));
		SyDailyDO syDailyDo = new SyDailyDO();
		BeanUtils.copyProperties(syDailyDto, syDailyDo);
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
			syDailyDo.setUserId(loginUserDTO.getUserId());
		}
		else {
			throw new BaseException("login.info.get.fail");
		}

		// 在同部门随机找一位来审核
		Long auditUser = null;
		Map qryMap;
		// 查询当前用户所在部门，如果有兼职，可能查到多个部门信息
		qryMap = new HashMap();
		qryMap.put("userId", loginUserDTO.getUserId());
		// 获取不包含自己的同部门的人
		List<PortalJobUserDTO> portalJobUserDTOList = portalJobUserService.findSameDepartmentStaffList(qryMap);
		if (CollectionUtils.isEmpty(portalJobUserDTOList)) {
			throw new BaseException("digital.employees.lack.department.staff");
		}

		// 取同部门人的UserId
		List<Long> departmentUserIdList = portalJobUserDTOList.stream().map(PortalJobUserDTO::getUserId).collect(Collectors.toList());
		Random random = new Random();
		// 随机索引
		int rdmIndex = random.nextInt(departmentUserIdList.size());
		// 随机取到的人
		// FIXME: 2021/3/3 后期可以加入根据同部门人当前手上的任务量来随机分配
		auditUser = departmentUserIdList.get(rdmIndex);
		PortalUserDTO portalUserDTO = portalUserService.findPortalUserById(auditUser);
		// 指定的审核人姓名
		syDailyDo.setAuditOperator(portalUserDTO.getUserName());

		if (null != syDailyDto.getDailyDate()) {
			syDailyDo.setDailyDate(ACDateUtils.getInstance().string2Date(syDailyDto.getDailyDate(), ACDateUtils.PATTERN_DATE));
		}
		syDailyDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = syDailyMapper.checkRepeat(syDailyDo);
		syDailyDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long dailyId = sequenceService.getSequenceId("SY_DAILY.DAILY_ID_SEQ");
		syDailyDo.setDailyId(dailyId);
		syDailyDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
//		syDailyDo.setDailyState("0AA");
		if (StringUtils.isBlank(syDailyDo.getDailyState())) {
			syDailyDo.setDailyState("0BB");
		}
		syDailyDo.setVersion(0L);
		record = syDailyMapper.add(syDailyDo);
		if (null == record || record <= 0) {
			return null;
		}

		SyDailyAuditTaskDTO syDailyAuditTaskDto = new SyDailyAuditTaskDTO();
		syDailyAuditTaskDto.setDailyId(syDailyDo.getDailyId());
		syDailyAuditTaskDto.setUserId(auditUser);
		syDailyAuditTaskDto = syDailyAuditTaskService.addEntity(syDailyAuditTaskDto);
		if (null == syDailyAuditTaskDto) {
			logger.error("");
			throw new BaseException("save.fail");
		}
		// 新增日报时添加待办提醒（草稿除外）
		if (("0AA").equals(syDailyDo.getDailyState())) {
			PortalMessageRemindDTO portalMessageRemindDTO = new PortalMessageRemindDTO();
			portalMessageRemindDTO.setMessageFkType("A");
			portalMessageRemindDTO.setMessageFkId(syDailyAuditTaskDto.getTaskId());
			portalMessageRemindDTO.setMessageFlag("0");
			portalMessageRemindDTO.setMessageToUserId(syDailyAuditTaskDto.getUserId());
			portalMessageRemindDTO.setTenantId(syDailyDto.getTenantId());
			portalMessageRemindDTO = portalMessageRemindService.addEntity(portalMessageRemindDTO);
			if (null == portalMessageRemindDTO) {
				throw new BaseException("add.message.remind.fail");
			}
		}

		//赋值
		BeanUtils.copyProperties(syDailyDo, syDailyDto);

		// 添加积分记录
		addPoint(syDailyDto);

		return syDailyDto;
	}

	public void addPoint(SyDailyDTO syDailyDto) throws BaseException {
		// 添加积分
		PortalUserDTO userDTO = portalUserService.findPortalUserById(syDailyDto.getUserId());
		// 判断是否有员工信息
		if (null == userDTO.getStaffId()) {
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			crStaffDTO.setStaffName(userDTO.getUserName());
			crStaffDTO.setStaffSort(0f);
			crStaffDTO.setStaffTel(userDTO.getUserNbr());
			crStaffDTO.setTenantId(userDTO.getTenantId());
			// 根据提交日报对应的积分进行计算
			Map map = new HashMap();
			map.put("tenantId", syDailyDto.getTenantId());
			map.put("pointClassId", 1L);
			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
				SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);
				// 添加员工
				crStaffDTO.setPointTotalValue(syPointConfigDTO.getPointConfigValue());
				crStaffDTO = crStaffService.addEntityNotUser(crStaffDTO);
				if (null == crStaffDTO) {
					throw new BaseException("add.staff.fail");
				}

				SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
				syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
				syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
				syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
				syPointRecordDTO.setTenantId(syDailyDto.getTenantId());
				syPointRecordDTO.setRecordFkId(syDailyDto.getDailyId());
				syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
				if (null == syPointRecordDTO) {
					throw new BaseException("add.pointRecord.fail");
				}
				// user表添加staffId
				userDTO.setStaffId(crStaffDTO.getStaffId());
				portalUserService.updatePortalUser(userDTO);
			}
		}
		else {
			CrStaffDO crStaffDO = new CrStaffDO();
			crStaffDO.setStaffId(userDTO.getStaffId());
			crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			BeanUtils.copyProperties(crStaffDO, crStaffDTO);

			// 根据提交日报对应的积分进行计算
			Map map = new HashMap();
			map.put("tenantId", syDailyDto.getTenantId());
			map.put("pointClassId", 1L);
			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
				SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);

				SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
				syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
				syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
				syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
				syPointRecordDTO.setTenantId(syDailyDto.getTenantId());
				syPointRecordDTO.setRecordFkId(syDailyDto.getDailyId());
				syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
				if (null == syPointRecordDTO) {
					throw new BaseException("add.pointRecord.fail");
				}

				// 修改积分总数
				crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() + syPointConfigDTO.getPointConfigValue());
				Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
				if (updateRecord != 1) {
					throw new BaseException("modify.fail");
				}
			}

		}
	}

	public void addAuditPoint(SyDailyDTO syDailyDto) throws BaseException {
		// 查询审核人信息
		Map auditMap = new HashMap();
		auditMap.put("currentPage", 1);
		auditMap.put("pageSize", 1000);
		auditMap.put("tenantId", syDailyDto.getTenantId());
		auditMap.put("dailyId", syDailyDto.getDailyId());
		List<SyDailyAuditTaskDTO> syDailyAuditTaskDTOList = syDailyAuditTaskService.findEntityList(auditMap).getDataList();
		SyDailyAuditTaskDTO syDailyAuditTaskDTO = new SyDailyAuditTaskDTO();
		if (CollectionUtils.isNotEmpty(syDailyAuditTaskDTOList)) {
			syDailyAuditTaskDTO = syDailyAuditTaskDTOList.get(0);
		}
		// 添加积分
		syDailyDto = findEntity(syDailyDto.getDailyId());
		PortalUserDTO userDTO = portalUserService.findPortalUserById(syDailyAuditTaskDTO.getUserId());

		// 判断是否有员工信息
		if (null == userDTO.getStaffId()) {
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			crStaffDTO.setStaffName(userDTO.getUserName());
			crStaffDTO.setStaffSort(0f);
			crStaffDTO.setStaffTel(userDTO.getUserNbr());
			crStaffDTO.setTenantId(userDTO.getTenantId());
			// 根据提交日报对应的积分进行计算
			Map map = new HashMap();
			map.put("tenantId", syDailyDto.getTenantId());
			map.put("pointClassId", 2L);
			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
				SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);
				// 添加员工
				crStaffDTO.setPointTotalValue(syPointConfigDTO.getPointConfigValue());
				crStaffDTO = crStaffService.addEntityNotUser(crStaffDTO);
				if (null == crStaffDTO) {
					throw new BaseException("add.staff.fail");
				}

				SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
				syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
				syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
				syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
				syPointRecordDTO.setTenantId(syDailyDto.getTenantId());
				syPointRecordDTO.setRecordFkId(syDailyDto.getDailyId());
				syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
				if (null == syPointRecordDTO) {
					throw new BaseException("add.pointRecord.fail");
				}
				// user表添加staffId
				userDTO.setStaffId(crStaffDTO.getStaffId());
				portalUserService.updatePortalUser(userDTO);
			}
		}
		else {
			CrStaffDO crStaffDO = new CrStaffDO();
			crStaffDO.setStaffId(userDTO.getStaffId());
			crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			BeanUtils.copyProperties(crStaffDO, crStaffDTO);

			// 查询对应日报的积分记录
			Map auditRecordMap = new HashMap();
			auditRecordMap.put("tenantId", syDailyDto.getTenantId());
			auditRecordMap.put("staffId", crStaffDTO.getStaffId());
			auditRecordMap.put("pointClassId", 2L);
			auditRecordMap.put("recordFkId", syDailyDto.getDailyId());
			List<SyPointRecordDTO> syPointRecordDTOList = syPointRecordService.getEntityList(auditRecordMap);
			if (CollectionUtils.isNotEmpty(syPointRecordDTOList)) {

			}
			else {
				// 根据提交日报对应的积分进行计算
				Map map = new HashMap();
				map.put("tenantId", syDailyDto.getTenantId());
				map.put("pointClassId", 2L);
				List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
				if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
					SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);

					SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
					syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
					syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
					syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
					syPointRecordDTO.setTenantId(syDailyDto.getTenantId());
					syPointRecordDTO.setRecordFkId(syDailyDto.getDailyId());
					syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
					if (null == syPointRecordDTO) {
						throw new BaseException("add.pointRecord.fail");
					}

					// 修改积分总数
					crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() + syPointConfigDTO.getPointConfigValue());
					Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
					if (updateRecord != 1) {
						throw new BaseException("modify.fail");
					}
				}
			}



		}
	}

	public void deletePoint(SyDailyDTO syDailyDto) throws BaseException {
		// 添加积分
		PortalUserDTO userDTO = portalUserService.findPortalUserById(syDailyDto.getUserId());
		// 判断是否有员工信息
		CrStaffDO crStaffDO = new CrStaffDO();
		if (null != userDTO.getStaffId()) {
			crStaffDO.setStaffId(userDTO.getStaffId());
			crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			BeanUtils.copyProperties(crStaffDO, crStaffDTO);

			// 查询对应日报的积分记录
			Map map = new HashMap();
			map.put("tenantId", syDailyDto.getTenantId());
			map.put("staffId", crStaffDTO.getStaffId());
			map.put("pointClassId", 1L);
			map.put("recordFkId", syDailyDto.getDailyId());
			List<SyPointRecordDTO> syPointRecordDTOList = syPointRecordService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(syPointRecordDTOList) && syPointRecordDTOList.size() == 1) {
				SyPointRecordDTO syPointRecordDTO = syPointRecordDTOList.get(0);

				Boolean del = syPointRecordService.deleteEntity(syPointRecordDTO.getRecordId());
				if (!del) {
					throw new BaseException("delete.point.record.fail");
				}

				// 修改积分总数
				crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() - syPointRecordDTO.getPointValue());
				Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
				if (updateRecord != 1) {
					throw new BaseException("modify.fail");
				}
			}
		}

	}

	@Override
	public boolean deleteEntity(Long dailyId) throws BaseException {
		logger.info("===deleteEntity:{}", JSON.toJSONString(dailyId));
		SyDailyDO syDailyDo = new SyDailyDO();
		syDailyDo.setDailyId(dailyId);
		syDailyDo = syDailyMapper.findEntity(syDailyDo);
		if (null == syDailyDo) {
			throw new BaseException("not.found");
		}
		// 删除对应的积分记录
		SyDailyDTO syDailyDTO = new SyDailyDTO();
		BeanUtils.copyProperties(syDailyDo, syDailyDTO);
		deletePoint(syDailyDTO);

		// 删除对应的待办提醒(草稿除外)
		if (("0AA").equals(syDailyDo.getDailyState())) {
			Map taskMap = new HashMap();
			taskMap.put("dailyId", syDailyDo.getDailyId());
			List<SyDailyAuditTaskDTO> syDailyAuditTaskDTOList = syDailyAuditTaskService.getList(taskMap);
			SyDailyAuditTaskDTO syDailyAuditTaskDto = new SyDailyAuditTaskDTO();
			if (CollectionUtils.isNotEmpty(syDailyAuditTaskDTOList)) {
				syDailyAuditTaskDto = syDailyAuditTaskDTOList.get(0);
			}
			else{
				logger.error("");
				throw new BaseException("search.daily.task.fail");
			}

			Map messageRemindMap = new HashMap();
			messageRemindMap.put("messageFkType", "A");
			messageRemindMap.put("messageFkId", syDailyAuditTaskDto.getTaskId());
			List<PortalMessageRemindDTO> portalMessageRemindDTOList = portalMessageRemindService.getEntityList(messageRemindMap);
			PortalMessageRemindDTO portalMessageRemindDTO = new PortalMessageRemindDTO();
			if (CollectionUtils.isNotEmpty(portalMessageRemindDTOList)) {
				portalMessageRemindDTO = portalMessageRemindDTOList.get(0);
				Boolean del = portalMessageRemindService.deleteEntity(portalMessageRemindDTO.getMessageId());
				if (!del) {
					throw new BaseException("delete.message.remind.fail");
				}
			}
			else{
				logger.error("");
				throw new BaseException("search.daily.task.fail");
			}
		}

		return syDailyMapper.delEntity(dailyId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(SyDailyDTO syDailyDto) throws BaseException {
		logger.info("===updateEntity:{}", JSON.toJSONString(syDailyDto));
		SyDailyDO syDailyDo = new SyDailyDO();
		SyDailyDTO oldSyDailyDTO = findEntity(syDailyDto.getDailyId());
		if (null == oldSyDailyDTO) {
			throw new BaseException("not.found");
		}
		BeanUtils.copyProperties(syDailyDto, syDailyDo);
		if (null != syDailyDto.getDailyDate()) {
			syDailyDo.setDailyDate(ACDateUtils.getInstance().string2Date(syDailyDto.getDailyDate(), ACDateUtils.PATTERN_DATE));
		}
		if (("0BB").equals(oldSyDailyDTO.getDailyState()) && ("0AA").equals(syDailyDto.getDailyState())) {
			Map taskMap = new HashMap();
			taskMap.put("dailyId", syDailyDo.getDailyId());
			List<SyDailyAuditTaskDTO> syDailyAuditTaskDTOList = syDailyAuditTaskService.getList(taskMap);
			SyDailyAuditTaskDTO syDailyAuditTaskDto = new SyDailyAuditTaskDTO();
			if (CollectionUtils.isNotEmpty(syDailyAuditTaskDTOList)) {
				syDailyAuditTaskDto = syDailyAuditTaskDTOList.get(0);
			}
			else{
				logger.error("");
				throw new BaseException("search.daily.task.fail");
			}
			PortalMessageRemindDTO portalMessageRemindDTO = new PortalMessageRemindDTO();
			portalMessageRemindDTO.setMessageFkType("A");
			portalMessageRemindDTO.setMessageFkId(syDailyAuditTaskDto.getTaskId());
			portalMessageRemindDTO.setMessageFlag("0");
			portalMessageRemindDTO.setMessageToUserId(syDailyAuditTaskDto.getUserId());
			portalMessageRemindDTO.setTenantId(syDailyDto.getTenantId());
			portalMessageRemindDTO = portalMessageRemindService.addEntity(portalMessageRemindDTO);
			if (null == portalMessageRemindDTO) {
				throw new BaseException("add.message.remind.fail");
			}
		}
		if (null == oldSyDailyDTO.getAuditScore() && null != syDailyDto.getAuditScore()) {
			syDailyDo.setAuditTime(ACDateUtils.getInstance().getCurrentDate());
			PortalMessageRemindDTO portalMessageRemindDTO = new PortalMessageRemindDTO();
			portalMessageRemindDTO.setMessageFkType("B");
			portalMessageRemindDTO.setMessageFkId(syDailyDo.getDailyId());
			portalMessageRemindDTO.setMessageFlag("0");
			portalMessageRemindDTO.setMessageToUserId(oldSyDailyDTO.getUserId());
			portalMessageRemindDTO.setTenantId(syDailyDto.getTenantId());
			portalMessageRemindDTO = portalMessageRemindService.addEntity(portalMessageRemindDTO);
			if (null == portalMessageRemindDTO) {
				throw new BaseException("add.message.remind.fail");
			}
			// 审核新增积分
			addAuditPoint(syDailyDto);
		}
		return syDailyMapper.update(syDailyDo);
	}

	@Override
	public SyDailyDTO findEntity(Long dailyId) throws BaseException {
		logger.info("findEntity");
		SyDailyDO syDailyDo = new SyDailyDO();
		syDailyDo.setDailyId(dailyId);
		syDailyDo = syDailyMapper.findEntity(syDailyDo);
		if (null == syDailyDo) {
			return null;
		}
		SyDailyDTO syDailyDto = new SyDailyDTO();
		BeanUtils.copyProperties(syDailyDo, syDailyDto);
		if (null != syDailyDo.getDailyDate()) {
			syDailyDto.setDailyDate(ACDateUtils.getInstance().date2String(syDailyDo.getDailyDate(), ACDateUtils.PATTERN_DATE));
		}
		return syDailyDto;
	}

	/***
	 * 获取登录人信息
	 * @return
	 */
	private PortalUserDTO getLogonInfo() {
		PortalUserDTO loginUserDTO = null;
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
		}
		return loginUserDTO;
	}

	@Override
	public PageInfo<SyDailyDTO> findEntityList(Map map) throws BaseException {

		Integer currentPage = MapUtils.getInteger(map, "currentPage");
		Integer pageSize = MapUtils.getInteger(map, "pageSize");
		map.remove("currentPage");
		map.remove("pageSize");

		//获取登陆人的权限
		PortalUserDTO portalUserDTO = getLogonInfo();
		Map portalJobUserMap = new HashMap();
		portalJobUserMap.put("userId", portalUserDTO.getUserId());
		List<PortalJobUserDTO> portalJobUserDTOList = portalJobUserService.findList(portalJobUserMap);
		PortalJobUserDTO portalJobUserDTO = new PortalJobUserDTO();
		List<Long> jobIdList = portalJobUserDTOList.stream().map(item -> item.getJobId()).distinct().collect(Collectors.toList());
		Map jobIdMap = new HashMap();
		jobIdMap.put("jobIdList", jobIdList);
		List<PortalJobDTO> portalJobDTOList = portalJobService.findList(jobIdMap);

		Integer powerLevelMax = portalJobDTOList.get(0).getPowerLevel();
		for (int i = 0; i < portalJobDTOList.size(); i++) {
			if (powerLevelMax < portalJobDTOList.get(i).getPowerLevel()) {
				powerLevelMax = portalJobDTOList.get(i).getPowerLevel();
			}
		}

//		map.put("powerLevel",powerLevelMax);

		logger.info("findEntityList");
		List<SyDailyDTO> dtoList = new ArrayList<>();
		List<SyDailyDO> doList = syDailyMapper.findSyDailyList(map);
//		List<SyDailyDO> dailyDoList = doList.stream().filter(item -> item.getDailyId() != null).distinct().collect(Collectors.toList());
//		LinkedHashSet<SyDailyDO> hashSet = new LinkedHashSet<>(doList);
//		ArrayList<SyDailyDO> dailyDoList = new ArrayList<>(hashSet);
		if (CollectionUtils.isNotEmpty(doList)) {
			SyDailyDTO syDailyDTO;
			for (SyDailyDO syDailyDO : doList) {
				syDailyDTO = new SyDailyDTO();
				BeanUtils.copyProperties(syDailyDO, syDailyDTO);
				if (null != syDailyDO.getDailyDate()) {
					syDailyDTO.setDailyDate(ACDateUtils.getInstance().date2String(syDailyDO.getDailyDate(), ACDateUtils.PATTERN_DATE));
				}

				Map portalJobuserMap = new HashMap();
				portalJobuserMap.put("userId", syDailyDO.getUserId());
				List<PortalJobUserDTO> portalJobuserDTOList = portalJobUserService.findList(portalJobuserMap);
				PortalJobUserDTO portalJobUserDto = new PortalJobUserDTO();
				List<Long> jobIdlist = portalJobuserDTOList.stream().map(item -> item.getJobId()).distinct().collect(Collectors.toList());
				Map jobIdmap = new HashMap();
				jobIdmap.put("jobIdList", jobIdlist);
				List<PortalJobDTO> portalJobDTOlist = portalJobService.findList(jobIdmap);

				Integer powerLevel = portalJobDTOlist.get(0).getPowerLevel();
				for (int i = 0; i < portalJobDTOlist.size(); i++) {
					if (powerLevel < portalJobDTOlist.get(i).getPowerLevel()) {
						powerLevel = portalJobDTOlist.get(i).getPowerLevel();
					}
				}
				if (powerLevel <= powerLevelMax) {
					dtoList.add(syDailyDTO);
				}

			}
		}
		//若查询的人员权限不足，则展示权限不足的信息
//		else {
//			Long userId = null;
//			if (MapUtils.getLong(map,"userId") != null) {
//				userId = MapUtils.getLong(map,"userId");
//			}
//			Map portalJobUsermap = new HashMap();
//			portalJobUsermap.put("userId",userId);
//			List<PortalJobUserDTO> portalJobUserDtoList = portalJobUserService.findList(portalJobUsermap);
//			PortalJobUserDTO portalJobUserDto = new PortalJobUserDTO();
//			List<Long> jobIdlist = portalJobUserDtoList.stream().map(item -> item.getJobId()).distinct().collect(Collectors.toList());
//			Map jobIdmap = new HashMap();
//			jobIdmap.put("jobIdList",jobIdlist);
//			List<PortalJobDTO> portalJobDtoList = portalJobService.findList(jobIdmap);
//
//			Integer powerLevelmax = portalJobDtoList.get(0).getPowerLevel();
//			for (int i = 0;i<portalJobDtoList.size(); i++) {
//				if (powerLevelmax < portalJobDtoList.get(i).getPowerLevel()){
//					powerLevelmax = portalJobDtoList.get(i).getPowerLevel();
//				}
//			}
//			if (powerLevelmax > powerLevelMax) {
//				throw new BaseException("insufficient.permissions");
//			}
//
//		}
		Map messageListMap = new HashMap();
		messageListMap.put("tenantId", portalUserDTO.getTenantId());
		List<PortalMessageBoardDTO> portalMessageBoardDTOList = portalMessageBoardService.findList(messageListMap);
		if (CollectionUtils.isNotEmpty(dtoList)) {
			for (SyDailyDTO dto : dtoList) {
				List<PortalMessageBoardDTO> dailyEntityMessageList = new ArrayList<>();
				dailyEntityMessageList = portalMessageBoardDTOList.stream().filter(obj -> obj.getMessageFkId().equals(dto.getDailyId()) && ("D").equals(obj.getMessageFkType())).collect(Collectors.toList());
				dto.setMessageNum(Long.valueOf(dailyEntityMessageList.size()));
			}
		}

		Integer totalRecord = dtoList.size();
		// 分页显示
		if (totalRecord >= pageSize * currentPage) {
			dtoList = dtoList.subList((currentPage - 1) * pageSize, pageSize * currentPage);
		}
		else {
			dtoList = dtoList.subList((currentPage - 1) * pageSize, totalRecord);
		}
		PageInfo<SyDailyDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}

	// @Override
	// public List<SyDailyDTO> findEntityByKeyword(String field, String keyword) throws BaseException {
	// 	logger.info("findEntityByKeyword");
	// 	List<SyDailyDO> doList = syDailyMapper.findSyDailyListByKeyword(field,keyword);
	// 	List<SyDailyDTO> dtoList = new ArrayList<>();
	// 	if (CollectionUtils.isNotEmpty(doList)) {
	// 		SyDailyDTO syDailyDTO;
	// 		for (SyDailyDO syDailyDO : doList) {
	// 			syDailyDTO = new SyDailyDTO();
	// 			BeanUtils.copyProperties(syDailyDO, syDailyDTO);
	// 			if (null != syDailyDO.getDailyDate()) {
	// 				syDailyDTO.setDailyDate(ACDateUtils.getInstance().date2String(syDailyDO.getDailyDate(), ACDateUtils.PATTERN_DATE));
	// 			}
	// 			dtoList.add(syDailyDTO);
	// 		}
	// 	}
	// 	return dtoList;
	// }

	@Override
	public PageInfo<SyDailyDTO> findEntityByKeyword(Map map) throws BaseException {

		Integer currentPage = MapUtils.getInteger(map, "currentPage");
		Integer pageSize = MapUtils.getInteger(map, "pageSize");
		map.remove("currentPage");
		map.remove("pageSize");

		//获取登陆人的权限
		PortalUserDTO portalUserDTO = getLogonInfo();
		Map portalJobUserMap = new HashMap();
		portalJobUserMap.put("userId",portalUserDTO.getUserId());
		List<PortalJobUserDTO> portalJobUserDTOList = portalJobUserService.findList(portalJobUserMap);
		PortalJobUserDTO portalJobUserDTO = new PortalJobUserDTO();
		List<Long> jobIdList = portalJobUserDTOList.stream().map(item -> item.getJobId()).distinct().collect(Collectors.toList());
		Map jobIdMap = new HashMap();
		jobIdMap.put("jobIdList", jobIdList);
		List<PortalJobDTO> portalJobDTOList = portalJobService.findList(jobIdMap);

		Integer powerLevelMax = portalJobDTOList.get(0).getPowerLevel();
		for (int i = 0; i < portalJobDTOList.size(); i++) {
			if (powerLevelMax < portalJobDTOList.get(i).getPowerLevel()) {
				powerLevelMax = portalJobDTOList.get(i).getPowerLevel();
			}
		}

//		map.put("powerLevel",powerLevelMax);

		logger.info("findEntityByKeyword");
		List<SyDailyDO> doList = syDailyMapper.findSyDailyListByKeyword(map);
		List<SyDailyDTO> dtoList = new ArrayList<>();
		if (CollectionUtils.isNotEmpty(doList)) {
			SyDailyDTO syDailyDTO;
			for (SyDailyDO syDailyDO : doList) {
				syDailyDTO = new SyDailyDTO();
				BeanUtils.copyProperties(syDailyDO, syDailyDTO);
				if (null != syDailyDO.getDailyDate()) {
					syDailyDTO.setDailyDate(ACDateUtils.getInstance().date2String(syDailyDO.getDailyDate(), ACDateUtils.PATTERN_DATE));
				}

				Map portalJobuserMap = new HashMap();
				portalJobuserMap.put("userId", syDailyDO.getUserId());
				List<PortalJobUserDTO> portalJobuserDTOList = portalJobUserService.findList(portalJobuserMap);
				PortalJobUserDTO portalJobUserDto = new PortalJobUserDTO();
				List<Long> jobIdlist = portalJobuserDTOList.stream().map(item -> item.getJobId()).distinct().collect(Collectors.toList());
				Map jobIdmap = new HashMap();
				jobIdmap.put("jobIdList", jobIdlist);
				List<PortalJobDTO> portalJobDTOlist = portalJobService.findList(jobIdmap);

				Integer powerLevel = portalJobDTOlist.get(0).getPowerLevel();
				for (int i = 0; i < portalJobDTOlist.size(); i++) {
					if (powerLevel < portalJobDTOlist.get(i).getPowerLevel()){
						powerLevel = portalJobDTOlist.get(i).getPowerLevel();
					}
				}
				if (powerLevel <= powerLevelMax) {
					dtoList.add(syDailyDTO);
				}
			}
		}

		Integer totalRecord = dtoList.size();
		// 分页显示
		if (totalRecord >= pageSize * currentPage) {
			dtoList = dtoList.subList((currentPage - 1) * pageSize, pageSize * currentPage);
		}
		else {
			dtoList = dtoList.subList((currentPage - 1) * pageSize, totalRecord);
		}
		PageInfo<SyDailyDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}

	@Override
	public SyDailyDTO addDailySharePoint(Map dailyMap) throws BaseException {
		SyDailyDTO syDailyDto = findEntity(MapUtils.getLong(dailyMap, "dailyId")) ;
		// 添加积分
		PortalUserDTO userDTO = portalUserService.findPortalUserById(syDailyDto.getUserId());
		// 判断是否有员工信息
		if (null == userDTO.getStaffId()) {
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			crStaffDTO.setStaffName(userDTO.getUserName());
			crStaffDTO.setStaffSort(0f);
			crStaffDTO.setStaffTel(userDTO.getUserNbr());
			crStaffDTO.setTenantId(userDTO.getTenantId());
			// 根据提交日报对应的积分进行计算
			Map map = new HashMap();
			map.put("tenantId",syDailyDto.getTenantId());
			if (null != MapUtils.getString(dailyMap, "scen") && MapUtils.getString(dailyMap, "scen").equals("0")) {
				map.put("pointClassId", 10L);
			}
			else {
				map.put("pointClassId", 6L);
			}

			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
				SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);
				// 添加员工
				crStaffDTO.setPointTotalValue(syPointConfigDTO.getPointConfigValue());
				crStaffDTO = crStaffService.addEntityNotUser(crStaffDTO);
				if (null == crStaffDTO) {
					throw new BaseException("add.staff.fail");
				}

				SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
				syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
				syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
				syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
				syPointRecordDTO.setTenantId(syDailyDto.getTenantId());
				syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
				if (null == syPointRecordDTO) {
					throw new BaseException("add.pointRecord.fail");
				}
				// user表添加staffId
				userDTO.setStaffId(crStaffDTO.getStaffId());
				portalUserService.updatePortalUser(userDTO);
			}
		}
		else {
			CrStaffDO crStaffDO = new CrStaffDO();
			crStaffDO.setStaffId(userDTO.getStaffId());
			crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			BeanUtils.copyProperties(crStaffDO, crStaffDTO);

			// 根据提交日报对应的积分进行计算
			Map map = new HashMap();
			map.put("tenantId",syDailyDto.getTenantId());
			if (null != MapUtils.getString(dailyMap, "scen") && MapUtils.getString(dailyMap, "scen").equals("0")) {
				map.put("pointClassId", 10L);
			}
			else {
				map.put("pointClassId", 6L);
			}
			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if(CollectionUtils.isNotEmpty(syPointConfigDTOList)){
				SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);

				SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
				syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
				syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
				syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
				syPointRecordDTO.setTenantId(syDailyDto.getTenantId());
				syPointRecordDTO = syPointRecordService.addEntity(syPointRecordDTO);
				if (null == syPointRecordDTO) {
					throw new BaseException("add.pointRecord.fail");
				}

				// 修改积分总数
				crStaffDTO.setPointTotalValue(crStaffDTO.getPointTotalValue() + syPointConfigDTO.getPointConfigValue());
				Integer updateRecord = crStaffService.updateEntity(crStaffDTO);
				if (updateRecord != 1) {
					throw new BaseException("modify.fail");
				}
			}
		}
		return syDailyDto;
	}
}
