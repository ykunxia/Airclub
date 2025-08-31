package com.airclub.mapper;

import com.airclub.domain.SyPromotionPlanDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface SyPromotionPlanMapper extends BaseMapper<SyPromotionPlanDO> {
	/***
	* 新增
	* @param syPromotionPlanDo
	* @return
	*/
	Integer add(SyPromotionPlanDO syPromotionPlanDo);

	/***
	* 判断是否有重复
	* @param syPromotionPlanDo
	* @return
	*/
	Integer checkRepeat(SyPromotionPlanDO syPromotionPlanDo);

	/***
	* 删除
	* @param planId
	* @return
	*/
	Integer delEntity(@Param("planId") Long planId);

	/***
	* 更新
	* @param syPromotionPlanDo
	* @return
	*/
	Integer update(SyPromotionPlanDO syPromotionPlanDo);

	/***
	* 查询单条
	* @param syPromotionPlanDo
	* @return
	*/
	SyPromotionPlanDO findEntity(SyPromotionPlanDO syPromotionPlanDo);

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
	List<SyPromotionPlanDO> findSyPromotionPlanList (Map map);
}
