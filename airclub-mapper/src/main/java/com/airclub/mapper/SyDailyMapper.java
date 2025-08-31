package com.airclub.mapper;

import com.airclub.domain.SyDailyDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface SyDailyMapper extends BaseMapper<SyDailyDO> {

	/***
	* 新增
	* @param syDailyDo
	* @return
	*/
	Integer add(SyDailyDO syDailyDo);

	/***
	* 判断是否有重复
	* @param syDailyDo
	* @return
	*/
	Integer checkRepeat(SyDailyDO syDailyDo);

	/***
	* 删除
	* @param dailyId
	* @return
	*/
	Integer delEntity(@Param("dailyId") Long dailyId);

	/***
	* 更新
	* @param syDailyDo
	* @return
	*/
	Integer update(SyDailyDO syDailyDo);

	/***
	* 查询单条
	* @param syDailyDo
	* @return
	*/
	SyDailyDO findEntity(SyDailyDO syDailyDo);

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
	List<SyDailyDO> findSyDailyList (Map map);

	// /***
	//  * 查询关键字
	//  * @param field
	//  * @param keyword
	//  * @return
	//  */
	// List<SyDailyDO> findSyDailyListByKeyword(@Param("field") String field,@Param("keyword") String keyword);
	List<SyDailyDO> findSyDailyListByKeyword(Map map);
}

