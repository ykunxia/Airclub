package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.AppVersionDTO;
import java.util.Map;

public interface AppVersionService {

	/***
	 * 增加实体
	 * @param appVersionDto
	 * @return
	 * @throws Exception
	 */
	public AppVersionDTO addEntity(AppVersionDTO appVersionDto) throws BaseException;

	/***
	 * 删除实体
	 * @param appId
	 * @return
	 * @throws Exception
	 */
	public boolean deleteEntity(Long appId) throws BaseException;

	/***
	 * 修改实体
	 * @param appVersionDto
	 * @return
	 * @throws Exception
	 */
	public Integer updateEntity(AppVersionDTO appVersionDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  appId
	 * @return
	 * @throws Exception
	 */
	public AppVersionDTO findEntity(Long appId) throws BaseException;

	/***
	 * 查询实体
	 * @return
	 * @throws Exception
	 */
	public AppVersionDTO getLatestVersion() throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	public PageInfo<AppVersionDTO> findEntityList(Map map) throws BaseException;

}
