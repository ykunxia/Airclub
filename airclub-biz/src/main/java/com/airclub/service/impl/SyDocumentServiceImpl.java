package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalUserDTO;
import com.airclub.model.SyDocumentDTO;
import com.airclub.domain.SyDocumentDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.SyDocumentMapper;
import com.airclub.service.SyCourseService;
import com.airclub.service.SyDocumentService;
import com.airclub.service.SequenceService;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("syDocumentService")
public class SyDocumentServiceImpl implements SyDocumentService {

	private Logger logger = LoggerFactory.getLogger(SyDocumentServiceImpl.class);

	@Autowired
	private SyDocumentMapper syDocumentMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	SyCourseService syCourseService;

	// 文档服务访问路径
	@Value("${document.server.access.path:http://www.xxx.com/document/}")
	private String documentServerAccessPath;

	@Override
	public SyDocumentDTO addEntity(SyDocumentDTO syDocumentDto) throws BaseException {
		
		logger.info("===addEntity:{}", JSON.toJSONString(syDocumentDto));
		SyDocumentDO syDocumentDo = new SyDocumentDO();
		BeanUtils.copyProperties(syDocumentDto, syDocumentDo);
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
			syDocumentDo.setUserId(loginUserDTO.getUserId());
		}
		else {
			throw new BaseException("login.info.get.fail");
		}
		syDocumentDo.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
		Integer record = syDocumentMapper.checkRepeat(syDocumentDo);
		syDocumentDo.setGmtModified(null);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long documentId = sequenceService.getSequenceId("SY_DOCUMENT.DOCUMENT_ID_SEQ");
		syDocumentDo.setDocumentId(documentId);
		syDocumentDo.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
		syDocumentDo.setDocumentState("0AA");
		syDocumentDo.setVersion(0);
		record = syDocumentMapper.add(syDocumentDo);
		if (null == record || record <= 0) {
			return null;
		}
		BeanUtils.copyProperties(syDocumentDo, syDocumentDto);
		return syDocumentDto;
	}

	@Override
	public boolean deleteEntity(Long documentId) throws BaseException {
		logger.info("===deleteEntity:{}", JSON.toJSONString(documentId));
		SyDocumentDO syDocumentDo = new SyDocumentDO();
		syDocumentDo.setDocumentId(documentId);
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
		PortalUserDTO loginUserDTO;
		if (null != object && object instanceof PortalUserDTO) {
			loginUserDTO = (PortalUserDTO) object;
			syDocumentDo.setUserId(loginUserDTO.getUserId());
			syDocumentDo.setTenantId(loginUserDTO.getTenantId());
		}
		else {
			throw new BaseException("login.info.get.fail");
		}
		syDocumentDo = syDocumentMapper.findEntity(syDocumentDo);
		if (null == syDocumentDo) {
			throw new BaseException("not.found");
		}
		return syDocumentMapper.delEntity(documentId) == 1 ? true : false;
	}

	@Override
	public Integer updateEntity(SyDocumentDTO syDocumentDto) throws BaseException {
		logger.info("===updateEntity:{}", JSON.toJSONString(syDocumentDto));
		SyDocumentDO syDocumentDo = new SyDocumentDO();
		BeanUtils.copyProperties(syDocumentDto, syDocumentDo);
		return syDocumentMapper.update(syDocumentDo);
	}

	@Override
	public SyDocumentDTO findEntity(Long documentId) throws BaseException {
		logger.info("findEntity");
		SyDocumentDO syDocumentDo = new SyDocumentDO();
		syDocumentDo.setDocumentId(documentId);
		syDocumentDo = syDocumentMapper.findEntity(syDocumentDo);
		if (null == syDocumentDo) {
			throw new BaseException("not.found");
		}
		SyDocumentDTO syDocumentDto = new SyDocumentDTO();
		BeanUtils.copyProperties(syDocumentDo, syDocumentDto);
		Map paramsMap = new HashMap();
		Map<String, String> levelMap = syCourseService.courseLevelMap(paramsMap);
		syDocumentDto.setCourseLevelName(MapUtils.getString(levelMap, String.valueOf(syDocumentDto.getCourseLevel())));
		return syDocumentDto;
	}

	@Override
	public PageInfo<SyDocumentDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<SyDocumentDTO> dtoList = new ArrayList<>();
		List<SyDocumentDO> doList = syDocumentMapper.findSyDocumentList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, SyDocumentDTO.class);
			Map paramsMap = new HashMap();
			Map<String, String> levelMap = syCourseService.courseLevelMap(paramsMap);
			if (StringUtils.isNotBlank(documentServerAccessPath) && documentServerAccessPath.endsWith(File.separator)) {
				documentServerAccessPath = documentServerAccessPath.substring(0, documentServerAccessPath.length() - 1);
			}
			dtoList.stream().forEach(syDocumentDTO -> {
				syDocumentDTO.setCourseLevelName(MapUtils.getString(levelMap, String.valueOf(syDocumentDTO.getCourseLevel())));
				syDocumentDTO.setDocumentAccessPath(documentServerAccessPath + syDocumentDTO.getDocumentPath() + syDocumentDTO.getDocumentName());
			});
		}
		Integer totalRecord = syDocumentMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
		PageInfo<SyDocumentDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}
}
