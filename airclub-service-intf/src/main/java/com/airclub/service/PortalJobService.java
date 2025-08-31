package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalJobDTO;

import java.util.List;
import java.util.Map;

public interface PortalJobService {

	/***
	 * 增加实体
	 * @param portalJobDto
	 * @return
	 * @throws Exception
	 */
	PortalJobDTO addEntity(PortalJobDTO portalJobDto) throws BaseException;

	/***
	 * 删除实体
	 * @param jobId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long jobId) throws BaseException;

	/***
	 * 修改实体
	 * @param portalJobDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(PortalJobDTO portalJobDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  jobId
	 * @return
	 * @throws Exception
	 */
	PortalJobDTO findEntity(Long jobId) throws BaseException;

	/***
	 * 查询List
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	List<PortalJobDTO> findList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<PortalJobDTO> findEntityList(Map map) throws BaseException;

}
