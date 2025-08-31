package com.airclub.mapper;

import com.airclub.domain.SyHarvestDiscussDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface SyHarvestDiscussMapper extends BaseMapper<SyHarvestDiscussDO> {
	/***
	* 新增
	* @param syHarvestDiscussDo
	* @return
	*/
	Integer add(SyHarvestDiscussDO syHarvestDiscussDo);

	/***
	* 判断是否有重复
	* @param syHarvestDiscussDo
	* @return
	*/
	Integer checkRepeat(SyHarvestDiscussDO syHarvestDiscussDo);

	/***
	* 删除
	* @param discussId
	* @return
	*/
	Integer delEntity(@Param("discussId") Long discussId);

	/***
	* 更新
	* @param syHarvestDiscussDo
	* @return
	*/
	Integer update(SyHarvestDiscussDO syHarvestDiscussDo);

	/***
	* 查询单条
	* @param syHarvestDiscussDo
	* @return
	*/
	SyHarvestDiscussDO findEntity(SyHarvestDiscussDO syHarvestDiscussDo);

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
	List<SyHarvestDiscussDO> findSyHarvestDiscussList (Map map);
}
