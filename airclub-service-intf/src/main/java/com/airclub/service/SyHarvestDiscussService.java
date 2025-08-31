package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.SyHarvestDiscussDTO;

import java.util.List;
import java.util.Map;

public interface SyHarvestDiscussService {

	/***
	 * 增加实体
	 * @param syHarvestDiscussDto
	 * @return
	 * @throws Exception
	 */
	SyHarvestDiscussDTO addEntity(SyHarvestDiscussDTO syHarvestDiscussDto) throws BaseException;

	/***
	 * 删除实体
	 * @param discussId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long discussId) throws BaseException;

	/***
	 * 修改实体
	 * @param syHarvestDiscussDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(SyHarvestDiscussDTO syHarvestDiscussDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  discussId
	 * @return
	 * @throws Exception
	 */
	SyHarvestDiscussDTO findEntity(Long discussId) throws BaseException;

	/***
	 * 查询List
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	List<SyHarvestDiscussDTO> findList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<SyHarvestDiscussDTO> findEntityList(Map map) throws BaseException;

}
