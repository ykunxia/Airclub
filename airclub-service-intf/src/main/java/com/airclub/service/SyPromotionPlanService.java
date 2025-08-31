package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.SyPromotionPlanDTO;
import java.util.Map;

public interface SyPromotionPlanService {

	/***
	 * 增加实体
	 * @param syPromotionPlanDto
	 * @return
	 * @throws Exception
	 */
	SyPromotionPlanDTO addEntity(SyPromotionPlanDTO syPromotionPlanDto) throws BaseException;

	/***
	 * 删除实体
	 * @param planId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long planId) throws BaseException;

	/***
	 * 修改实体
	 * @param syPromotionPlanDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(SyPromotionPlanDTO syPromotionPlanDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  planId
	 * @return
	 * @throws Exception
	 */
	SyPromotionPlanDTO findEntity(Long planId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<SyPromotionPlanDTO> findEntityList(Map map) throws BaseException;

}
