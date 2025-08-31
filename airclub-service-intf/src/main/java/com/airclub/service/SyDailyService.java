package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.SyDailyDTO;

import java.util.List;
import java.util.Map;

public interface SyDailyService {

	/***
	 * 增加实体
	 * @param syDailyDto
	 * @return
	 * @throws Exception
	 */
	SyDailyDTO addEntity(SyDailyDTO syDailyDto) throws BaseException;

	/***
	 * 删除实体
	 * @param dailyId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long dailyId) throws BaseException;

	/***
	 * 修改实体
	 * @param syDailyDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(SyDailyDTO syDailyDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  dailyId
	 * @return
	 * @throws Exception
	 */
	SyDailyDTO findEntity(Long dailyId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<SyDailyDTO> findEntityList(Map map) throws BaseException;

	// /***
	//  * 查询关键字
	//  * @param field
	//  * @param keyword
	//  * @return
	//  * @throws BaseException
	//  */
	// List<SyDailyDTO> findEntityByKeyword(String field,String keyword) throws BaseException;

	/***
	 * 查询关键字
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	PageInfo<SyDailyDTO> findEntityByKeyword(Map map) throws BaseException;

	/**
	 * 日报打卡分享添加积分
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	SyDailyDTO addDailySharePoint(Map map) throws BaseException;
}

