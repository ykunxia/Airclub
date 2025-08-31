package com.airclub.mapper;

import com.airclub.domain.SyHarvestDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface SyHarvestMapper extends BaseMapper<SyHarvestDO> {
	/***
	* 新增
	* @param syHarvestDo
	* @return
	*/
	Integer add(SyHarvestDO syHarvestDo);

	/***
	* 判断是否有重复
	* @param syHarvestDo
	* @return
	*/
	Integer checkRepeat(SyHarvestDO syHarvestDo);

	/***
	* 删除
	* @param harvestId
	* @return
	*/
	Integer delEntity(@Param("harvestId") Long harvestId);

	/***
	* 更新
	* @param syHarvestDo
	* @return
	*/
	Integer update(SyHarvestDO syHarvestDo);

	/***
	* 查询单条
	* @param syHarvestDo
	* @return
	*/
	SyHarvestDO findEntity(SyHarvestDO syHarvestDo);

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
	List<SyHarvestDO> findSyHarvestList (Map map);
}
