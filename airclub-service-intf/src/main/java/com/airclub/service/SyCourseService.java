package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.SyCourseDTO;

import java.util.List;
import java.util.Map;

public interface SyCourseService {

	/***
	 * 增加实体
	 * @param syCourseDto
	 * @return
	 * @throws Exception
	 */
	SyCourseDTO addEntity(SyCourseDTO syCourseDto) throws BaseException;

	/***
	 * 删除实体
	 * @param courseId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long courseId) throws BaseException;

	/***
	 * 修改实体
	 * @param syCourseDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(SyCourseDTO syCourseDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  courseId
	 * @return
	 * @throws Exception
	 */
	SyCourseDTO findEntity(Long courseId) throws BaseException;

	/***
	 * 不包括分页
	 * @return
	 * @throws BaseException
	 */
	List<SyCourseDTO> findList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<SyCourseDTO> findEntityList(Map map) throws BaseException;

	/***
	 * 查询职级集合
	 * @param paramsMap
	 * @return
	 * @throws BaseException
	 */
	List<Map<String, String>> courseLevelList(Map paramsMap) throws BaseException;


	/***
	 * 查询职级集合-Map<levelCode, levelName>
	 * @param paramsMap
	 * @return
	 * @throws BaseException
	 */
	Map<String, String> courseLevelMap(Map paramsMap) throws BaseException;

	/***
	 * 查询有效（有数据）的课程所在目录[2层结构]
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	List<Map<String, List<String>>> getEffCourseTreeCatalog(Map map) throws BaseException;
	/***
	 * 查询有效（有数据）的课程所在目录
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	List<Map<String, Object>> getEffCourseTreeCatalogFull(Map map) throws BaseException;

	/***
	 * 根据课程名称查询数据
	 * @param map
	 * @return
	 * @throws Exception
	 */
	SyCourseDTO getEntityByName(Map map) throws BaseException;

}
