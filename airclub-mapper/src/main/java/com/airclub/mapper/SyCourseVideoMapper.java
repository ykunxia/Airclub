package com.airclub.mapper;

import com.airclub.domain.SyCourseVideoDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface SyCourseVideoMapper extends BaseMapper<SyCourseVideoDO> {
	/***
	* 新增
	* @param syCourseVideoDo
	* @return
	*/
	Integer add(SyCourseVideoDO syCourseVideoDo);

	/***
	* 判断是否有重复
	* @param syCourseVideoDo
	* @return
	*/
	Integer checkRepeat(SyCourseVideoDO syCourseVideoDo);

	/***
	* 删除
	* @param videoId
	* @return
	*/
	Integer delEntity(@Param("videoId") Long videoId);

	/***
	* 更新
	* @param syCourseVideoDo
	* @return
	*/
	Integer update(SyCourseVideoDO syCourseVideoDo);

	/***
	* 查询单条
	* @param syCourseVideoDo
	* @return
	*/
	SyCourseVideoDO findEntity(SyCourseVideoDO syCourseVideoDo);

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
	List<SyCourseVideoDO> findSyCourseVideoList (Map map);
}
