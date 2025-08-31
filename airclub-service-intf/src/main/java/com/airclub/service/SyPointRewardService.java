package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.SyPointRewardDTO;
import com.airclub.result.obj.PageInfo;

import java.util.Map;

public interface SyPointRewardService {

	/***
	 * 增加实体
	 * @param syPointRewardDto
	 * @return
	 * @throws Exception
	 */
	public SyPointRewardDTO addEntity(SyPointRewardDTO syPointRewardDto) throws BaseException;

	/***
	 * 删除实体
	 * @param rewardId
	 * @return
	 * @throws Exception
	 */
	public boolean deleteEntity(Long rewardId) throws BaseException;

	/***
	 * 修改实体
	 * @param syPointRewardDto
	 * @return
	 * @throws Exception
	 */
	public Integer updateEntity(SyPointRewardDTO syPointRewardDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  syPointRewardDto
	 * @return
	 * @throws Exception
	 */
	public SyPointRewardDTO findEntity(SyPointRewardDTO syPointRewardDto) throws BaseException;
	/***
	 * 通过标识查询
	 * @param rewardId
	 * @return
	 * @throws BaseException
	 */
	public SyPointRewardDTO findEntity(Long rewardId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	public PageInfo<SyPointRewardDTO> findEntityList(Map map) throws BaseException;

}
