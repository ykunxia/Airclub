package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.CrStaffDO;
import com.airclub.mapper.CrStaffMapper;
import com.airclub.model.*;
import com.airclub.domain.PortalTrackDetailDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalTrackDetailMapper;
import com.airclub.service.*;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("portalTrackDetailService")
public class PortalTrackDetailServiceImpl implements PortalTrackDetailService {

	private Logger logger = LoggerFactory.getLogger(PortalTrackDetailServiceImpl.class);

	@Autowired
	private PortalTrackDetailMapper portalTrackDetailMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	private SyPointConfigService syPointConfigService;

	@Autowired
	private CrStaffService crStaffService;

	@Autowired
	private SyPointRecordService syPointRecordService;

	@Autowired
	private CrStaffMapper crStaffMapper;

	@Autowired
	PortalUserService portalUserService;

	@Autowired
	private SyPromotionPlanService syPromotionPlanService;

	@Override
	public PortalTrackDetailDTO addEntity(PortalTrackDetailDTO portalTrackDetailDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(portalTrackDetailDto));
		PortalTrackDetailDO portalTrackDetailDo = new PortalTrackDetailDO();
		BeanUtils.copyProperties(portalTrackDetailDto, portalTrackDetailDo);
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
			portalTrackDetailDo.setOperator(loginUserDTO.getUserName());
		}
		else {
			throw new BaseException("login.info.get.fail");
		}
		portalTrackDetailDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = portalTrackDetailMapper.checkRepeat(portalTrackDetailDo);
		portalTrackDetailDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long trackId = sequenceService.getSequenceId("PORTAL_TRACK_DETAIL.TRACK_ID_SEQ");
		portalTrackDetailDo.setTrackId(trackId);
		portalTrackDetailDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		portalTrackDetailDo.setTrackState("0AA");
		portalTrackDetailDo.setVersion(0);
		record = portalTrackDetailMapper.add(portalTrackDetailDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(portalTrackDetailDo, portalTrackDetailDto);
		addPoint(portalTrackDetailDto);
		return portalTrackDetailDto;
	}

	public void addPoint(PortalTrackDetailDTO portalTrackDetailDTO) throws BaseException {
		logger.info("===addEntity:{}", JSON.toJSONString(portalTrackDetailDTO));
		SyPromotionPlanDTO syPromotionPlanDTO = syPromotionPlanService.findEntity(portalTrackDetailDTO.getTrackFkId());
		// 添加积分
		PortalUserDTO userDTO = portalUserService.findPortalUserById(syPromotionPlanDTO.getUserId());
		// 判断是否有员工信息
		if (null == userDTO.getStaffId()) {
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			crStaffDTO.setStaffName(userDTO.getUserName());
			crStaffDTO.setStaffSort(0f);
			crStaffDTO.setStaffTel(userDTO.getUserNbr());
			crStaffDTO.setTenantId(userDTO.getTenantId());
			// 根据审核对应的积分进行计算
			Map map = new HashMap();
			map.put("tenantId", portalTrackDetailDTO.getTenantId());
			map.put("pointClassId", 3L);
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
				syPointRecordDTO.setTenantId(portalTrackDetailDTO.getTenantId());
				syPointRecordDTO.setRecordFkId(portalTrackDetailDTO.getTrackId());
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
			map.put("tenantId", portalTrackDetailDTO.getTenantId());
			map.put("pointClassId", 3L);
			List<SyPointConfigDTO> syPointConfigDTOList = syPointConfigService.getEntityList(map);
			if (CollectionUtils.isNotEmpty(syPointConfigDTOList)) {
				SyPointConfigDTO syPointConfigDTO = syPointConfigDTOList.get(0);

				SyPointRecordDTO syPointRecordDTO = new SyPointRecordDTO();
				syPointRecordDTO.setPointConfigId(syPointConfigDTO.getPointConfigId());
				syPointRecordDTO.setStaffId(crStaffDTO.getStaffId());
				syPointRecordDTO.setPointValue(syPointConfigDTO.getPointConfigValue());
				syPointRecordDTO.setTenantId(portalTrackDetailDTO.getTenantId());
				syPointRecordDTO.setRecordFkId(portalTrackDetailDTO.getTrackId());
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

	public void deletePoint(PortalTrackDetailDTO portalTrackDetailDTO) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(portalTrackDetailDTO));
		SyPromotionPlanDTO syPromotionPlanDTO = syPromotionPlanService.findEntity(portalTrackDetailDTO.getTrackFkId());
		// 添加积分
		PortalUserDTO userDTO = portalUserService.findPortalUserById(syPromotionPlanDTO.getUserId());
		// 判断是否有员工信息
		CrStaffDO crStaffDO = new CrStaffDO();
		if (null != userDTO.getStaffId()) {
			crStaffDO.setStaffId(userDTO.getStaffId());
			crStaffDO = crStaffMapper.findEntityNotClass(crStaffDO);
			CrStaffDTO crStaffDTO = new CrStaffDTO();
			BeanUtils.copyProperties(crStaffDO, crStaffDTO);

			// 查询对应日报的积分记录
			Map map = new HashMap();
			map.put("tenantId",syPromotionPlanDTO.getTenantId());
			map.put("staffId", crStaffDTO.getStaffId());
			map.put("pointClassId", 3L);
			map.put("recordFkId", portalTrackDetailDTO.getTrackId());
			List<SyPointRecordDTO> syPointRecordDTOList = syPointRecordService.getEntityList(map);
			if(CollectionUtils.isNotEmpty(syPointRecordDTOList) && syPointRecordDTOList.size()==1){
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
	public boolean deleteEntity(Long trackId) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(trackId));
		PortalTrackDetailDO portalTrackDetailDo = new PortalTrackDetailDO();
		portalTrackDetailDo.setTrackId(trackId);
		portalTrackDetailDo = portalTrackDetailMapper.findEntity(portalTrackDetailDo);
		if (null == portalTrackDetailDo) {
			throw new BaseException("not.found");
		}
		PortalTrackDetailDTO portalTrackDetailDTO = new PortalTrackDetailDTO();
		BeanUtils.copyProperties(portalTrackDetailDo, portalTrackDetailDTO);

		deletePoint(portalTrackDetailDTO);
		return portalTrackDetailMapper.delEntity(trackId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(PortalTrackDetailDTO portalTrackDetailDto) throws BaseException {
		logger.info("updateEntity:{}", JSON.toJSONString(portalTrackDetailDto));
		if (null == findEntity(portalTrackDetailDto.getTrackId())) {
			throw new BaseException("not.found");
		}
		PortalTrackDetailDO portalTrackDetailDo = new PortalTrackDetailDO();
		BeanUtils.copyProperties(portalTrackDetailDto, portalTrackDetailDo);
		return portalTrackDetailMapper.update(portalTrackDetailDo);
	}

	@Override
	public PortalTrackDetailDTO findEntity(Long trackId) throws BaseException {
		logger.info("findEntity");
		PortalTrackDetailDO portalTrackDetailDo = new PortalTrackDetailDO();
		portalTrackDetailDo.setTrackId(trackId);
		portalTrackDetailDo = portalTrackDetailMapper.findEntity(portalTrackDetailDo);
		if (null == portalTrackDetailDo) {
			return null;
		}
		PortalTrackDetailDTO portalTrackDetailDto = new PortalTrackDetailDTO();
		BeanUtils.copyProperties(portalTrackDetailDo, portalTrackDetailDto);
		return portalTrackDetailDto;
	}

	@Override
	public List<PortalTrackDetailDTO> findList(Map map) throws BaseException {
		List<PortalTrackDetailDTO> dtoList = new ArrayList<>();
		List<PortalTrackDetailDO> doList = portalTrackDetailMapper.findPortalTrackDetailList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalTrackDetailDTO.class);
		}
		return dtoList;
	}

	@Override
	public PageInfo<PortalTrackDetailDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalTrackDetailDTO> dtoList = findList(map);
		Integer totalRecord = portalTrackDetailMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<PortalTrackDetailDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
