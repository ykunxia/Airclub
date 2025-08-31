package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.SyCourseVideoDTO;
import java.util.Map;

public interface SyCourseVideoService {

	/***
	 * 增加实体
	 * @param syCourseVideoDto
	 * @return
	 * @throws Exception
	 */
	SyCourseVideoDTO addEntity(SyCourseVideoDTO syCourseVideoDto) throws BaseException;

	/***
	 * 删除实体
	 * @param videoId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long videoId) throws BaseException;

	/***
	 * 修改实体
	 * @param syCourseVideoDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(SyCourseVideoDTO syCourseVideoDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  videoId
	 * @return
	 * @throws Exception
	 */
	SyCourseVideoDTO findEntity(Long videoId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<SyCourseVideoDTO> findEntityList(Map map) throws BaseException;

}
