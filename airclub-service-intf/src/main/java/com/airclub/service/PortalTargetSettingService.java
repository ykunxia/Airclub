package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalTargetSettingDTO;

import java.util.List;
import java.util.Map;

public interface PortalTargetSettingService {

	/***
	 * 增加实体
	 * @param portalTargetSettingDto
	 * @return
	 * @throws Exception
	 */
	PortalTargetSettingDTO addEntity(PortalTargetSettingDTO portalTargetSettingDto) throws BaseException;

	/***
	 * 删除实体
	 * @param targetId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long targetId) throws BaseException;

	/***
	 * 修改实体
	 * @param portalTargetSettingDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(PortalTargetSettingDTO portalTargetSettingDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  targetId
	 * @return
	 * @throws Exception
	 */
	PortalTargetSettingDTO findEntity(Long targetId) throws BaseException;

	List<PortalTargetSettingDTO> queryEntityList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<PortalTargetSettingDTO> findEntityList(Map map) throws BaseException;

}
