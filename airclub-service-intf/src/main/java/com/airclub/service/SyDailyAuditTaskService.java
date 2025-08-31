package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.SyDailyAuditTaskDTO;

import java.util.List;
import java.util.Map;

public interface SyDailyAuditTaskService {

	/***
	 * 增加实体
	 * @param syDailyAuditTaskDto
	 * @return
	 * @throws Exception
	 */
	SyDailyAuditTaskDTO addEntity(SyDailyAuditTaskDTO syDailyAuditTaskDto) throws BaseException;

	/***
	 * 删除实体
	 * @param taskId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long taskId) throws BaseException;

	/***
	 * 修改实体
	 * @param syDailyAuditTaskDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(SyDailyAuditTaskDTO syDailyAuditTaskDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  taskId
	 * @return
	 * @throws Exception
	 */
	SyDailyAuditTaskDTO findEntity(Long taskId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<SyDailyAuditTaskDTO> findEntityList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	List<SyDailyAuditTaskDTO> getList(Map map) throws BaseException;

}
