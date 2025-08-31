package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.SyHarvestDTO;
import java.util.Map;

public interface SyHarvestService {

	/***
	 * 增加实体
	 * @param syHarvestDto
	 * @return
	 * @throws Exception
	 */
	SyHarvestDTO addEntity(SyHarvestDTO syHarvestDto) throws BaseException;

	/***
	 * 删除实体
	 * @param harvestId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long harvestId) throws BaseException;

	/***
	 * 修改实体
	 * @param syHarvestDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(SyHarvestDTO syHarvestDto) throws BaseException;

	/***
	 * 评优
	 * @param syHarvestDto
	 * @return
	 * @throws BaseException
	 */
	Integer updateEntityScore(SyHarvestDTO syHarvestDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  harvestId
	 * @return
	 * @throws Exception
	 */
	SyHarvestDTO findEntity(Long harvestId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<SyHarvestDTO> findEntityList(Map map) throws BaseException;

}
