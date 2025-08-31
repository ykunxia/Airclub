package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.SyPointExchangeConfigDTO;
import com.airclub.result.obj.PageInfo;

import java.util.Map;

public interface SyPointExchangeConfigService {

	/***
	 * 增加实体
	 * @param syPointExchangeConfigDto
	 * @return
	 * @throws Exception
	 */
	public SyPointExchangeConfigDTO addEntity(SyPointExchangeConfigDTO syPointExchangeConfigDto) throws BaseException;

	/***
	 * 删除实体
	 * @param exchangeConfigId
	 * @return
	 * @throws Exception
	 */
	public boolean deleteEntity(Long exchangeConfigId) throws BaseException;

	/***
	 * 修改实体
	 * @param syPointExchangeConfigDto
	 * @return
	 * @throws Exception
	 */
	public Integer updateEntity(SyPointExchangeConfigDTO syPointExchangeConfigDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  syPointExchangeConfigDto
	 * @return
	 * @throws Exception
	 */
	public SyPointExchangeConfigDTO findEntity(SyPointExchangeConfigDTO syPointExchangeConfigDto) throws BaseException;
	/***
	 * 通过标识查询
	 * @param exchangeConfigId
	 * @return
	 * @throws BaseException
	 */
	public SyPointExchangeConfigDTO findEntity(Long exchangeConfigId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	public PageInfo<SyPointExchangeConfigDTO> findEntityList(Map map) throws BaseException;

}
