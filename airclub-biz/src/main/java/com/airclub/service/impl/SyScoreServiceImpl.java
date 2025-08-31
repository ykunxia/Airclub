package com.airclub.service.impl;

import com.airclub.constant.PositionLevelEnum;
import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalJobUserDTO;
import com.airclub.model.SyScoreDTO;
import com.airclub.domain.SyScoreDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.SyScoreMapper;
import com.airclub.service.PortalJobUserService;
import com.airclub.service.SyScoreService;
import com.airclub.service.SequenceService;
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
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service("syScoreService")
public class SyScoreServiceImpl implements SyScoreService {

	private Logger logger = LoggerFactory.getLogger(SyScoreServiceImpl.class);

	@Autowired
	private SyScoreMapper syScoreMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	PortalJobUserService portalJobUserService;


	public static <T> Predicate<T> distinctByKey(Function<? super T, Object> keyExtractor) {
		Map<Object, Boolean> seen = new ConcurrentHashMap<>();
		// System.out.println("这个函数将应用到每一个item");
		return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
	}

	@Override
	public SyScoreDTO addEntity(SyScoreDTO syScoreDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(syScoreDto));
		SyScoreDO syScoreDo = new SyScoreDO();
		BeanUtils.copyProperties(syScoreDto, syScoreDo);
		syScoreDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = syScoreMapper.checkRepeat(syScoreDo);
		syScoreDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long scoreId = sequenceService.getSequenceId("SY_SCORE.SCORE_ID_SEQ");
		syScoreDo.setScoreId(scoreId);
		syScoreDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		syScoreDo.setScoreState("0AA");
		syScoreDo.setVersion(0L);
		record = syScoreMapper.add(syScoreDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(syScoreDo, syScoreDto);
		return syScoreDto;
	}

	@Override
	public boolean deleteEntity(Long scoreId) throws BaseException {
		logger.info("===deleteEntity:{}", JSON.toJSONString(scoreId));
		SyScoreDO syScoreDo = new SyScoreDO();
		syScoreDo.setScoreId(scoreId);
		syScoreDo = syScoreMapper.findEntity(syScoreDo);
		if (null == syScoreDo) {
			throw new BaseException("not.found");
		}
		return syScoreMapper.delEntity(scoreId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(SyScoreDTO syScoreDto) throws BaseException {
		logger.info("===updateEntity:{}", JSON.toJSONString(syScoreDto));
		SyScoreDO syScoreDo = new SyScoreDO();
		BeanUtils.copyProperties(syScoreDto, syScoreDo);
		return syScoreMapper.update(syScoreDo);
	}

	@Override
	public SyScoreDTO findEntity(Long scoreId) throws BaseException {
		logger.info("findEntity");
		SyScoreDO syScoreDo = new SyScoreDO();
		syScoreDo.setScoreId(scoreId);
		syScoreDo = syScoreMapper.findEntity(syScoreDo);
		if (null == syScoreDo) {
			return null;
		}
		SyScoreDTO syScoreDto = new SyScoreDTO();
		BeanUtils.copyProperties(syScoreDo, syScoreDto);
		return syScoreDto;
	}

	@Override
	public List<SyScoreDTO> findList(Map map) throws BaseException {
		List<SyScoreDTO> dtoList = new ArrayList<>();
		List<SyScoreDO> doList = syScoreMapper.findSyScoreList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, SyScoreDTO.class);
			dtoList.stream().forEach(obj -> {
				if (null != obj.getCourseLevel()) {
					obj.setCourseLevelName(PositionLevelEnum.getName(String.valueOf(obj.getCourseLevel())));
				}
			});
		}
		return dtoList;
	}

	@Override
	public PageInfo<SyScoreDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<SyScoreDTO> dtoList = findList(map);
		Integer totalRecord = syScoreMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<SyScoreDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}

	@Override
	public List<SyScoreDTO> findSameDepartmentStaffScoreList(Map map) throws BaseException {
		List<SyScoreDTO> syScoreDTOList = new ArrayList<>();
		Map qrySameDepartmentStaffMap = new HashMap();
		qrySameDepartmentStaffMap.put("courseId", MapUtils.getLong(map, "courseId"));
		qrySameDepartmentStaffMap.put("departmentId", MapUtils.getLong(map, "departmentId"));
		List<PortalJobUserDTO> portalJobUserDTOList = portalJobUserService.findSameDepartmentStaffList(qrySameDepartmentStaffMap);

		// https://blog.csdn.net/qq_28643437/article/details/95079218
		// 根据多个实体属性去重，我只是举了两个多个的话以此类推。
		// List<entity> list3 = list.stream().filter(distinctByKey((p) -> (p.get属性名称1()))).filter(distinctByKey((p) -> (p.get属性名称2()))).collect(Collectors.toList());
		// [去重] 根据某个实体属性去重
		List<PortalJobUserDTO> portalJobUserDTODistinctList = portalJobUserDTOList.stream().filter(distinctByKey((p) -> (p.getUserId()))).collect(Collectors.toList());

		if (CollectionUtils.isNotEmpty(portalJobUserDTODistinctList)) {
			syScoreDTOList = ObjectConversion.copy(portalJobUserDTODistinctList, SyScoreDTO.class);
			// 根据课程查成绩
			Long courseId = MapUtils.getLong(map, "courseId");
			if (null == courseId) {
				logger.error("===========查询条件没有课程信息：{}", map);
				return syScoreDTOList;
			}
			List<SyScoreDTO> dtoList = findList(map);
			if (CollectionUtils.isNotEmpty(dtoList)) {
				List<SyScoreDTO> tempList;
				for (SyScoreDTO syScoreDTO : syScoreDTOList) {
					tempList = dtoList.stream().filter(syScoreDTO1 -> syScoreDTO.getUserId().equals(syScoreDTO1.getUserId())).collect(Collectors.toList());;
					if (CollectionUtils.isNotEmpty(tempList) && tempList.size() == 1) {
						syScoreDTO.setScore(tempList.get(0).getScore());
						syScoreDTO.setScoreId(tempList.get(0).getScoreId());
						syScoreDTO.setGmtCreated(tempList.get(0).getGmtCreated());
					}
				}
			}
		}
		return syScoreDTOList;
	}

	@Override
	@Transactional
	public Integer saveSameDepartmentStaffScore(SyScoreDTO syScoreDto) throws BaseException {
		List<SyScoreDTO> newStaffScoreList = syScoreDto.getNewStaffScoreList();
		List<SyScoreDTO> oldStaffScoreList = syScoreDto.getOldStaffScoreList();

		List<SyScoreDTO> insertSyScoreDTOList = new ArrayList<>();
		List<SyScoreDTO> deleteSyScoreDTOList = new ArrayList<>();
		List<SyScoreDTO> modifySyScoreDTOList = new ArrayList<>();
		List<SyScoreDTO> noSyScoreDTOList = new ArrayList<>();
		for (SyScoreDTO newSyScoreDTO : newStaffScoreList) {
			for (SyScoreDTO oldSyScoreDTO : oldStaffScoreList) {
				if (oldSyScoreDTO.getUserId().equals(newSyScoreDTO.getUserId())) {
					newSyScoreDTO.setOldScore(oldSyScoreDTO.getScore());
				}
			}
		}
		for (SyScoreDTO newSyScoreDTO : newStaffScoreList) {
			// 旧的没有，新的没有-不用动
			if (null == newSyScoreDTO.getScore() && null == newSyScoreDTO.getOldScore()) {
				noSyScoreDTOList.add(newSyScoreDTO);
			}
			// 旧的有，新的没有-删除
			else if (null == newSyScoreDTO.getScore() && null != newSyScoreDTO.getOldScore()) {
				deleteSyScoreDTOList.add(newSyScoreDTO);
			}
			// 旧的没有，新的有-新增
			else if (null != newSyScoreDTO.getScore() && null == newSyScoreDTO.getOldScore()) {
				insertSyScoreDTOList.add(newSyScoreDTO);
			}
			// 旧的有，新的也有，但值不等-修改
			else if (!newSyScoreDTO.getScore().equals(newSyScoreDTO.getOldScore())) {
				modifySyScoreDTOList.add(newSyScoreDTO);
			}
			else {
				noSyScoreDTOList.add(newSyScoreDTO);
			}
		}
		if (logger.isInfoEnabled()) {
			logger.info("==========没有变化:{}人,详情:{}", noSyScoreDTOList.size(), JSON.toJSONString(noSyScoreDTOList));
		}
		for (SyScoreDTO insertDto : insertSyScoreDTOList) {
			addEntity(insertDto);
		}
		for (SyScoreDTO modifyDto : modifySyScoreDTOList) {
			updateEntity(modifyDto);
		}
		for (SyScoreDTO deleteDto : deleteSyScoreDTOList) {
			deleteEntity(deleteDto.getScoreId());
		}
		int totalRecord = insertSyScoreDTOList.size() + modifySyScoreDTOList.size() + deleteSyScoreDTOList.size();
		if (logger.isInfoEnabled()) {
			logger.info("==========影响:{}人，新增:{}，修改:{}，删除:{}", totalRecord, JSON.toJSONString(insertSyScoreDTOList), JSON.toJSONString(modifySyScoreDTOList), JSON.toJSONString(deleteSyScoreDTOList));
		}
		return totalRecord;
	}
}
