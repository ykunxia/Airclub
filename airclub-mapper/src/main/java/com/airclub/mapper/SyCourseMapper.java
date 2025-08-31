package com.airclub.mapper;

import com.airclub.domain.SyCourseDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface SyCourseMapper extends BaseMapper<SyCourseDO> {
	/***
	* 新增
	* @param syCourseDo
	* @return
	*/
	Integer add(SyCourseDO syCourseDo);

	/***
	* 判断是否有重复
	* @param syCourseDo
	* @return
	*/
	Integer checkRepeat(SyCourseDO syCourseDo);

	/***
	* 删除
	* @param courseId
	* @return
	*/
	Integer delEntity(@Param("courseId") Long courseId);

	/***
	* 更新
	* @param syCourseDo
	* @return
	*/
	Integer update(SyCourseDO syCourseDo);

	/***
	* 查询单条
	* @param syCourseDo
	* @return
	*/
	SyCourseDO findEntity(SyCourseDO syCourseDo);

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
	List<SyCourseDO> findSyCourseList (Map map);
}
