package com.airclub.mapper;

import com.airclub.domain.SyDailyAuditTaskDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface SyDailyAuditTaskMapper extends BaseMapper<SyDailyAuditTaskDO> {
	/***
	* 新增
	* @param syDailyAuditTaskDo
	* @return
	*/
	Integer add(SyDailyAuditTaskDO syDailyAuditTaskDo);

	/***
	* 判断是否有重复
	* @param syDailyAuditTaskDo
	* @return
	*/
	Integer checkRepeat(SyDailyAuditTaskDO syDailyAuditTaskDo);

	/***
	* 删除
	* @param taskId
	* @return
	*/
	Integer delEntity(@Param("taskId") Long taskId);

	/***
	* 更新
	* @param syDailyAuditTaskDo
	* @return
	*/
	Integer update(SyDailyAuditTaskDO syDailyAuditTaskDo);

	/***
	* 查询单条
	* @param syDailyAuditTaskDo
	* @return
	*/
	SyDailyAuditTaskDO findEntity(SyDailyAuditTaskDO syDailyAuditTaskDo);

	/***
	* 查询总条数
	* @param map
	* @return
	*/
	Integer findCount(Map map);

	/***
	* 查询列表
	* @param map
	* @return
	*/
	List<SyDailyAuditTaskDO> findSyDailyAuditTaskList (Map map);
}
