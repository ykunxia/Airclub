package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalTrackDetailDTO;

import java.util.List;
import java.util.Map;

public interface PortalTrackDetailService {

	/***
	 * 增加实体
	 * @param portalTrackDetailDto
	 * @return
	 * @throws Exception
	 */
	PortalTrackDetailDTO addEntity(PortalTrackDetailDTO portalTrackDetailDto) throws BaseException;

	/***
	 * 删除实体
	 * @param trackId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long trackId) throws BaseException;

	/***
	 * 修改实体
	 * @param portalTrackDetailDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(PortalTrackDetailDTO portalTrackDetailDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  trackId
	 * @return
	 * @throws Exception
	 */
	PortalTrackDetailDTO findEntity(Long trackId) throws BaseException;

	/***
	 * 查询实体List(不分页)
	 * @param map
	 * @return
	 * @throws Exception
	 */
	List<PortalTrackDetailDTO> findList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<PortalTrackDetailDTO> findEntityList(Map map) throws BaseException;

}
