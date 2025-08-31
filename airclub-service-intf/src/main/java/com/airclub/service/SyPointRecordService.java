package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.SyPointRecordDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface SyPointRecordService {

    /***
     * 增加实体
     * @param syPointRecordDto
     * @return
     * @throws Exception
     */
    SyPointRecordDTO addEntity(SyPointRecordDTO syPointRecordDto) throws BaseException;

    /***
     * 删除实体
     * @param recordId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long recordId) throws BaseException;

    /***
     * 修改实体
     * @param syPointRecordDto
     * @return
     * @throws Exception
     */
	Integer updateEntity(SyPointRecordDTO syPointRecordDto) throws BaseException;

    /***
     * 查询实体
     * @param  recordId
     * @return
     * @throws Exception
     */
    SyPointRecordDTO findEntity(Long recordId) throws BaseException;

    /***
     * 查询实体
     * @param  syPointRecordDto
     * @return
     * @throws Exception
     */
    public SyPointRecordDTO findEntity(SyPointRecordDTO syPointRecordDto) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    PageInfo<SyPointRecordDTO> findEntityList(Map map) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    List<SyPointRecordDTO> getEntityList(Map map) throws BaseException;



}
