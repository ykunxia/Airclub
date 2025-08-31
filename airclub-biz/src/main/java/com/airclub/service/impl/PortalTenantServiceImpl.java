package com.airclub.service.impl;

import com.airclub.config.ConfigProperties;
import com.airclub.constant.TenantExtAttrKeyDef;
import com.airclub.core.ret.BaseException;
import com.airclub.model.*;
import com.airclub.domain.PortalTenantDO;
import com.airclub.result.obj.PageInfo;
import com.airclub.mapper.PortalTenantMapper;
import com.airclub.service.*;
import com.airclub.spring.SpringContext;
import com.airclub.util.AesUtil;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service("portalTenantService")
public class PortalTenantServiceImpl implements PortalTenantService {
	private Logger logger = LoggerFactory.getLogger(PortalTenantServiceImpl.class);

	@Autowired
	private PortalTenantMapper portalTenantMapper;

	@Autowired
	SequenceService sequenceService;

	@Autowired
	PortalUserService portalUserService;

	@Autowired
	PortalRoleService portalRoleService;

	@Autowired
	ConfigProperties configProperties;

	@Override
	public PortalTenantDTO save(PortalTenantDTO portalTenantDTO) throws BaseException {
		if (null == portalTenantDTO.getTenantId()) {
			portalTenantDTO = addEntity(portalTenantDTO);
		}
		else {
			portalTenantDTO = (updateEntity(portalTenantDTO) > 0 ? portalTenantDTO : null);
		}
		return portalTenantDTO;
	}

	@Override
	public PortalTenantDTO addEntity(PortalTenantDTO portalTenantDTO) throws BaseException {
		logger.info("===addEntity:{}", JSON.toJSONString(portalTenantDTO));
		if (null == portalTenantDTO) {
			return null;
		}
		if (StringUtils.isEmpty(portalTenantDTO.getTenantName())) {
			throw new BaseException("param.error.miss", "tenantName");
		}
		if (StringUtils.isEmpty(portalTenantDTO.getTenantTel())) {
			throw new BaseException("param.error.miss", "tenantTel");
		}
		if (StringUtils.isEmpty(portalTenantDTO.getTenantContact())) {
			throw new BaseException("param.error.miss", "tenantContact");
		}
		PortalTenantDO portalTenantDO = new PortalTenantDO();
		BeanUtils.copyProperties(portalTenantDTO, portalTenantDO);
		Integer record = portalTenantMapper.checkRepeat(portalTenantDO);
		if (record > 0) {
			throw new BaseException("repeat.check.fail");
		}
		Long tenantId = sequenceService.getSequenceId("PORTAL_TENANT.TENANT_ID_SEQ");
		portalTenantDO.setTenantId(tenantId);
		portalTenantDO.setGmtCreated(new Date());
		portalTenantDO.setVersion(0L);
		portalTenantDO.setTenantState("0AA");
		Map<String, Object> tenantExtAttrMap = new HashMap();

		tenantExtAttrMap = setTenantExtAttrMap(tenantExtAttrMap, portalTenantDTO);

		if (MapUtils.isNotEmpty(tenantExtAttrMap)) {
			portalTenantDO.setExtAttr(JSON.toJSONString(tenantExtAttrMap));
		}
		record = portalTenantMapper.add(portalTenantDO);
		if (null == record || record <= 0) {
			throw new BaseException("save.fail");
		}
		/*************创建角色&创建登录账号****************************/
		// 创建角色
		PortalRoleDTO portalRoleDTO = new PortalRoleDTO();
		portalRoleDTO.setRoleName(portalTenantDTO.getTenantName() + "管理员");
		portalRoleDTO.setTenantId(tenantId);
		portalRoleDTO = portalRoleService.saveRole(portalRoleDTO);
		if (null == portalRoleDTO) {
			throw new BaseException("save.success");
		}
		// 给创建的角色分配菜单
		Long roleId = portalRoleDTO.getRoleId();
		logger.info("=============给租户[{}]创建的角色标识:{}", portalTenantDTO.getTenantName(), roleId);
		PortalRoleMenuDTO portalRoleMenuDTO = new PortalRoleMenuDTO();
		portalRoleMenuDTO.setRoleId(roleId);
		// 默认分配，工作台【系统设置、角色管理】、角色管理、个人中心
		Long[] menuIdArray = {36L, 87L, 102L, 101L, 75L};
		List<Long> menuIdList = Arrays.asList(menuIdArray);
		portalRoleMenuDTO.setMenuIdList(menuIdList);
		record = portalRoleService.addRoleMenu(portalRoleMenuDTO);
		if (record < 5) {
			logger.error("========角色菜单保存失败");
		}
		PortalUserDTO portalUserDTO = new PortalUserDTO();
		portalUserDTO.setUserNbr(portalTenantDTO.getTenantTel());
		portalUserDTO.setUserCode(portalTenantDTO.getUserCode());
		portalUserDTO.setUserPwd(portalTenantDTO.getUserPwd());
		portalUserDTO.setUserName(portalTenantDTO.getTenantName() + "管理");
		portalUserDTO.setRoleId(roleId);
		portalUserDTO.setTenantId(portalRoleDTO.getTenantId());
		Long userId = portalUserService.addPortalUser(portalUserDTO);
		if (null == userId || userId <= 0) {
			logger.error("==========创建租户后创建默认用户失败，请检查:{}", JSON.toJSONString(portalUserDTO));
			throw new BaseException("save.fail");
		}

		// 更新记录租户的拥有者UseId
		portalTenantDO = new PortalTenantDO();
		portalTenantDO.setTenantId(tenantId);
		portalTenantDO.setUserId(userId);
		record = portalTenantMapper.update(portalTenantDO);
		if (null == record || record.intValue() < 1) {
			logger.error("==========更新记录租户的拥有者UseId失败：入参：{}，返回值：{}", JSON.toJSONString(portalTenantDO), record);
		}

		BeanUtils.copyProperties(portalTenantDO, portalTenantDTO);
		return portalTenantDTO;
	}

	@Override
	public boolean deleteEntity(Long tenantId) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(tenantId));
		PortalTenantDO portalTenantDO = new PortalTenantDO();
		portalTenantDO.setTenantId(tenantId);
		portalTenantDO = portalTenantMapper.findEntity(portalTenantDO);
		if (null == portalTenantDO) {
			throw new BaseException("not.found");
		}
		return portalTenantMapper.delEntity(tenantId) == 1 ? true : false;
	}

	@Override
	public boolean deleteEntity(List<Long> tenantIdList) throws BaseException {
		logger.info("deleteEntity:{}", JSON.toJSONString(tenantIdList));
		Boolean blDelete = Boolean.FALSE;
		for (Long tenantId : tenantIdList) {
			blDelete = deleteEntity(tenantId);
			if (!blDelete) {
				throw new BaseException("delete.fail");
			}
		}
		return blDelete;
	}

	@Override
	@Transactional
	public Integer updateEntity(PortalTenantDTO portalTenantDTO) throws BaseException {
		logger.info("updateEntity:{}", JSON.toJSONString(portalTenantDTO));
		if (null == portalTenantDTO.getOperateTenantId()) {
			throw new BaseException("param.error.miss", "tenantId");
		}
		portalTenantDTO.setTenantId(portalTenantDTO.getOperateTenantId());

		// 判断是否要更新登录账号信息
		if (null != portalTenantDTO.getUserId() && StringUtils.isNotBlank(portalTenantDTO.getUserCode()) && StringUtils.isNotBlank(portalTenantDTO.getUserPwd())) {
			PortalUserDTO portalUserDTO = portalUserService.findPortalUserById(portalTenantDTO.getUserId());
			if (null != portalUserDTO) {
				// 生成加密态的密码
				String userPwd = AesUtil.aesEncrypt(portalTenantDTO.getUserPwd(), configProperties.getAesKeyWorld());
				if (portalTenantDTO.getUserCode().equals(portalUserDTO.getUserCode()) && userPwd.equals(portalUserDTO.getUserPwd())) {
					logger.info("========用户名、密码没有变化，不用更新");
				}
				else {
					portalUserDTO.setUserCode(portalTenantDTO.getUserCode());
					portalUserDTO.setUserPwd(userPwd);
					// 更新用户名、密码
					Integer record = portalUserService.updatePortalUser(portalUserDTO);
					if (null == record || record.intValue() == 0) {
						logger.error("===========更新租户时，对应的登录信更新失败");
					}
				}
			}
		}
//		if (StringUtils.isNotEmpty(portalTenantDTO.getOldTenantTel())
//				&& portalTenantDTO.getOldTenantTel().equalsIgnoreCase(portalTenantDTO.getTenantTel())) {
//			Map qryMap = new HashMap();
//			qryMap.put("userCode", portalTenantDTO.getOldTenantTel());
//			List<PortalUserDTO> portalUserDTOList = portalUserService.qryEntityList(qryMap);
//			List<PortalUserDTO> existOtherPortalUserDTOList = portalUserDTOList.stream().filter(obj -> !portalTenantDTO.getTenantId().equals(obj.getTenantId())).collect(Collectors.toList());
//			if (existOtherPortalUserDTOList.size() > 0) {
//				throw new BaseException("account.exist.validate.fail", portalUserDTO.getUserCode());
//			}
//			List<PortalUserDTO> currentPortalUserDTOList = portalUserDTOList.stream().filter(obj -> portalTenantDTO.getTenantId().equals(obj.getTenantId())).collect(Collectors.toList());
//			PortalUserDTO currentPortalUserDTO = currentPortalUserDTOList.get(0);
//			currentPortalUserDTO.setUserCode(portalTenantDTO.getOldTenantTel());
//			currentPortalUserDTO.setUserNbr(portalTenantDTO.getOldTenantTel());
//			Integer record = portalUserService.updatePortalUser(portalUserDTO);
//			if (null == record || record.intValue() == 0) {
//				logger.error("===========更新租户时，对应的登录信更新失败");
//			}
//		}
		// 更新租户
		PortalTenantDO portalTenantDO = new PortalTenantDO();
		BeanUtils.copyProperties(portalTenantDTO, portalTenantDO);

		PortalTenantDO qryPortalTenant = new PortalTenantDO();
		qryPortalTenant.setTenantId(portalTenantDTO.getOperateTenantId());
		PortalTenantDO qryReturnTenantDO = portalTenantMapper.findEntity(qryPortalTenant);
		if (null == qryReturnTenantDO) {
			throw new BaseException("not.found");
		}
		Map<String, Object> tenantExtAttrMap = new HashMap<>();
		String tenantExtAttrJSON = qryReturnTenantDO.getExtAttr();
		if (StringUtils.isNotBlank(tenantExtAttrJSON)) {
			tenantExtAttrMap = JSON.parseObject(tenantExtAttrJSON, HashMap.class);
		}
		tenantExtAttrMap = setTenantExtAttrMap(tenantExtAttrMap, portalTenantDTO);
		if (MapUtils.isNotEmpty(tenantExtAttrMap)) {
			portalTenantDO.setExtAttr(JSON.toJSONString(tenantExtAttrMap));
		}

		return portalTenantMapper.update(portalTenantDO);
	}

	/***
	 * 从租户DTO取值存到扩展属性中
	 * @param tenantExtAttrMap
	 * @param portalTenantDTO
	 * @return
	 */
	private Map<String, Object> setTenantExtAttrMap(Map<String, Object> tenantExtAttrMap, PortalTenantDTO portalTenantDTO){
		if (null != portalTenantDTO.getEditDeleteTimeLimit()) {
			tenantExtAttrMap.put(TenantExtAttrKeyDef.editDeleteTimeLimit, portalTenantDTO.getEditDeleteTimeLimit().intValue());
		}
		if (null != portalTenantDTO.getMobileStyleHeadBackgroundColor()) {
			tenantExtAttrMap.put(TenantExtAttrKeyDef.mobileStyleHeadBackgroundColor, portalTenantDTO.getMobileStyleHeadBackgroundColor());
		}
		if (null != portalTenantDTO.getMobileStyleBottomNavigateBackgroundColor()) {
			tenantExtAttrMap.put(TenantExtAttrKeyDef.mobileStyleBottomNavigateBackgroundColor, portalTenantDTO.getMobileStyleBottomNavigateBackgroundColor());
		}
		if (null != portalTenantDTO.getMobileStyleBodyBackgroundColor()) {
			tenantExtAttrMap.put(TenantExtAttrKeyDef.mobileStyleBodyBackgroundColor, portalTenantDTO.getMobileStyleBodyBackgroundColor());
		}
		if (null != portalTenantDTO.getPasswordEffectDuration()) {
			tenantExtAttrMap.put(TenantExtAttrKeyDef.passwordEffectDuration, portalTenantDTO.getPasswordEffectDuration());
		}
		else {
			tenantExtAttrMap.remove(TenantExtAttrKeyDef.passwordEffectDuration);
		}
		if (StringUtils.isNotBlank(portalTenantDTO.getContinueStorageOutFlag()) && ("Y".equals(portalTenantDTO.getContinueStorageOutFlag()) || "N".equals(portalTenantDTO.getContinueStorageOutFlag()))) {
			tenantExtAttrMap.put(TenantExtAttrKeyDef.continueStorageOutFlag, portalTenantDTO.getContinueStorageOutFlag());
		}
		else {
			tenantExtAttrMap.remove(TenantExtAttrKeyDef.continueStorageOutFlag);
		}
		return tenantExtAttrMap;
	}


	@Override
	public PortalTenantDTO findEntity(PortalTenantDTO portalTenantDTO) throws BaseException {
		logger.info("findEntity");
		PortalTenantDO portalTenantDO = new PortalTenantDO();
		BeanUtils.copyProperties(portalTenantDTO, portalTenantDO);
		portalTenantDO = portalTenantMapper.findEntity(portalTenantDO);
		if (null == portalTenantDO) {
			throw new BaseException("not.found");
		}
		if (null != portalTenantDO.getUserId()) {
			PortalUserDTO portalUserDTO = portalUserService.findPortalUserById(portalTenantDO.getUserId());
			if (null != portalUserDTO) {
				portalTenantDO.setUserCode(portalUserDTO.getUserCode());
				// 用户密码-密文
				String userPwd = portalUserDTO.getUserPwd();
				try {
					userPwd = AesUtil.aesDecrypt(userPwd, configProperties.getAesKeyWorld());
					portalTenantDO.setUserPwd(userPwd);
				}
				catch (Exception ex) {
					logger.error("========密码解密失败：", ex);
				}
			}
		}
		BeanUtils.copyProperties(portalTenantDO, portalTenantDTO);
		if (StringUtils.isNotBlank(portalTenantDO.getExtAttr())) {
			String tenantExtAttrJSON = portalTenantDO.getExtAttr();
			if (StringUtils.isNotBlank(tenantExtAttrJSON)) {
				Map<String, Object> tenantExtAttrMap = JSON.parseObject(tenantExtAttrJSON, HashMap.class);
				portalTenantDTO = setTenantFromExtAttrMap(tenantExtAttrMap, portalTenantDTO);
			}
		}
		return portalTenantDTO;
	}

	/***
	 * 从扩展属性取值存到租户DTO中
	 * @param tenantExtAttrMap
	 * @param portalTenantDTO
	 * @return
	 */
	private PortalTenantDTO setTenantFromExtAttrMap(Map<String, Object> tenantExtAttrMap, PortalTenantDTO portalTenantDTO){
		if (null != MapUtils.getLong(tenantExtAttrMap, TenantExtAttrKeyDef.editDeleteTimeLimit)) {
			portalTenantDTO.setEditDeleteTimeLimit(MapUtils.getLong(tenantExtAttrMap, TenantExtAttrKeyDef.editDeleteTimeLimit));
		}
		if (null != MapUtils.getString(tenantExtAttrMap, TenantExtAttrKeyDef.mobileStyleHeadBackgroundColor)) {
			portalTenantDTO.setMobileStyleHeadBackgroundColor(MapUtils.getString(tenantExtAttrMap, TenantExtAttrKeyDef.mobileStyleHeadBackgroundColor));
		}
		else {
			// 默认值
			portalTenantDTO.setMobileStyleHeadBackgroundColor("#CB4139");
		}
		if (null != MapUtils.getString(tenantExtAttrMap, TenantExtAttrKeyDef.mobileStyleBottomNavigateBackgroundColor)) {
			portalTenantDTO.setMobileStyleBottomNavigateBackgroundColor(MapUtils.getString(tenantExtAttrMap, TenantExtAttrKeyDef.mobileStyleBottomNavigateBackgroundColor));
		}
		else {
			// 默认值
			portalTenantDTO.setMobileStyleBottomNavigateBackgroundColor("#353B45");
		}
		if (null != MapUtils.getString(tenantExtAttrMap, TenantExtAttrKeyDef.mobileStyleBodyBackgroundColor)) {
			portalTenantDTO.setMobileStyleBodyBackgroundColor(MapUtils.getString(tenantExtAttrMap, TenantExtAttrKeyDef.mobileStyleBodyBackgroundColor));
		}
		else {
			// 默认值
			portalTenantDTO.setMobileStyleBodyBackgroundColor("#FFFFFF");
		}
		if (null != MapUtils.getString(tenantExtAttrMap, TenantExtAttrKeyDef.passwordEffectDuration)) {
			portalTenantDTO.setPasswordEffectDuration(MapUtils.getLong(tenantExtAttrMap, TenantExtAttrKeyDef.passwordEffectDuration));
		}
		if (null != MapUtils.getString(tenantExtAttrMap, TenantExtAttrKeyDef.continueStorageOutFlag)) {
			portalTenantDTO.setContinueStorageOutFlag(MapUtils.getString(tenantExtAttrMap, TenantExtAttrKeyDef.continueStorageOutFlag));
		}


		return portalTenantDTO;
	}

	@Override
	public PortalTenantDTO findEntity(Long tenantId) throws BaseException {
		PortalTenantDTO portalTenantDTO = new PortalTenantDTO();
		portalTenantDTO.setTenantId(tenantId);
		return findEntity(portalTenantDTO);
	}

	@Override
	public List<PortalTenantDTO> getEntityList(Map map) throws BaseException {
		List<PortalTenantDTO> dtoList = new ArrayList<>();
		List<PortalTenantDO> doList = portalTenantMapper.findPortalTenantList(map);
		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalTenantDTO.class);
		}
		return dtoList;
	}

	@Override
	public PageInfo<PortalTenantDTO> findEntityList(Map map) throws BaseException {
		logger.info("findEntityList");
		List<PortalTenantDTO> dtoList = new ArrayList<>();
		List<PortalTenantDO> doList = portalTenantMapper.findPortalTenantList(map);
		Long tenantId = MapUtils.getLong(map, "tenantId");
		if (null != MapUtils.getLong(map, "operateTenantId")) {
			tenantId = MapUtils.getLong(map, "operateTenantId");
		}

		if (null != tenantId) {
			// 删除自己
			Long finalTenantId = tenantId;
			doList = doList.stream().filter(obj -> !obj.getTenantId().equals(finalTenantId)).collect(Collectors.toList());
		}

		if (CollectionUtils.isNotEmpty(doList)) {
			dtoList = ObjectConversion.copy(doList, PortalTenantDTO.class);
		}



		Integer totalRecord = portalTenantMapper.findCount(map);
		Integer pageSize = MapUtils.getIntValue(map, "pageSize");
		Integer currentPage = MapUtils.getIntValue(map, "currentPage");
//		currentPage = 2;
		PageInfo<PortalTenantDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
		pageInfo.setDataList(dtoList);
		return pageInfo;
	}

	@Override
	public List<PortalTenantDTO> registerShowTenant(Map map) throws BaseException {
		map.remove("pageSize");
		map.remove("offset");
		map.put("registerFlag", "Y");
		List<PortalTenantDO> doList = portalTenantMapper.findPortalTenantList(map);
		List<PortalTenantDTO> portalTenantDTOList = null;
		if (CollectionUtils.isNotEmpty(doList)) {
			portalTenantDTOList = ObjectConversion.copy(doList, PortalTenantDTO.class);
		}
		return portalTenantDTOList;
	}

	@Override
	public PortalTenantDTO findEntityByName(Map paramMap) throws BaseException {
		List<PortalTenantDO> list = portalTenantMapper.findPortalTenantList(paramMap);
		if (CollectionUtils.isEmpty(list)) {
			throw new BaseException("select.outsourcingTenant.not_exist", MapUtils.getString(paramMap, "tenantName"));
		}
		if (list.size() > 1) {
			ThreadI18NMessage threadI18NMessage;
			String i18nMessage;
			threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
			i18nMessage = threadI18NMessage.getMessage("select.outsourcingTenant.no_the_only");
			logger.error("=======ERROR=={}, {}", i18nMessage, paramMap);
			throw new BaseException("select.outsourcingTenant.no_the_only", MapUtils.getString(paramMap, "tenantName"));
		}
		PortalTenantDTO portalTenantDTO = new PortalTenantDTO();
		BeanUtils.copyProperties(list.get(0), portalTenantDTO);
		return portalTenantDTO;
	}
}
