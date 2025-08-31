package com.airclub.mapper;

import com.airclub.domain.SyScoreDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface SyScoreMapper extends BaseMapper<SyScoreDO> {
	/***
	* 新增
	* @param syScoreDo
	* @return
	*/
	Integer add(SyScoreDO syScoreDo);

	/***
	* 判断是否有重复
	* @param syScoreDo
	* @return
	*/
	Integer checkRepeat(SyScoreDO syScoreDo);

	/***
	* 删除
	* @param scoreId
	* @return
	*/
	Integer delEntity(@Param("scoreId") Long scoreId);

	/***
	* 更新
	* @param syScoreDo
	* @return
	*/
	Integer update(SyScoreDO syScoreDo);

	/***
	* 查询单条
	* @param syScoreDo
	* @return
	*/
	SyScoreDO findEntity(SyScoreDO syScoreDo);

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
	List<SyScoreDO> findSyScoreList (Map map);
}
