package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.SyCourseSchedulingDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface SyCourseSchedulingService {

    /***
     * 增加实体
     * @param syCourseSchedulingDto
     * @return
     * @throws Exception
     */
    SyCourseSchedulingDTO addEntity(SyCourseSchedulingDTO syCourseSchedulingDto) throws BaseException;

    /***
     * 删除实体
     * @param schedulingId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long schedulingId) throws BaseException;

    /***
     * 修改实体
     * @param syCourseSchedulingDto
     * @return
     * @throws Exception
     */
    Integer updateEntity(SyCourseSchedulingDTO syCourseSchedulingDto) throws BaseException;

    /***
     * 查询实体
     * @param  schedulingId
     * @return
     * @throws Exception
     */
    SyCourseSchedulingDTO findEntity(Long schedulingId) throws BaseException;

    /***
     * 不包括分页
     * @return
     * @throws BaseException
     */
    List<SyCourseSchedulingDTO> findList(Map map) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    PageInfo<SyCourseSchedulingDTO> findEntityList(Map map) throws BaseException;

    /***
     * 查询所有排课的日期
     * @return
     * @throws BaseException
     */
    List<String> findDateList(Map map) throws BaseException;


}
