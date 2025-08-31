package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.ConfigItemParamDTO;
import java.util.Map;

public interface ConfigItemParamService {

	/***
	 * 增加实体
	 * @param configItemParamDto
	 * @return
	 * @throws Exception
	 */
	ConfigItemParamDTO addEntity(ConfigItemParamDTO configItemParamDto) throws BaseException;

	/***
	 * 删除实体
	 * @param paramCode
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(String paramCode) throws BaseException;

	/***
	 * 修改实体
	 * @param configItemParamDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(ConfigItemParamDTO configItemParamDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  paramCode
	 * @return
	 * @throws Exception
	 */
	ConfigItemParamDTO findEntity(String paramCode) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<ConfigItemParamDTO> findEntityList(Map map) throws BaseException;

}
