package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalThumbUpRecordDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * @author dingxu
 * @description
 * @date 2022/1/20 17:58
 */
public interface PortalThumbUpRecordService {

    /***
     * 增加实体
     * @param portalThumbUpRecordDTO
     * @return
     * @throws Exception
     */
    PortalThumbUpRecordDTO addEntity(PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException;

    /***
     * 删除实体
     * @param recordId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long recordId) throws BaseException;

    /***
     * 删除实体
     * @param map
     * @return
     * @throws Exception
     */
    boolean deleteEntityByVisitor(Map map) throws BaseException;


    /***
     * 修改实体
     * @param portalThumbUpRecordDTO
     * @return
     * @throws Exception
     */
    Integer updateEntity(PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException;

    /***
     * 查询实体
     * @param  portalThumbUpRecordDTO
     * @return
     * @throws Exception
     */
    PortalThumbUpRecordDTO findEntity(PortalThumbUpRecordDTO portalThumbUpRecordDTO) throws BaseException;

    PortalThumbUpRecordDTO findEntity(Long recordId) throws BaseException;

    List<PortalThumbUpRecordDTO> getEntityList(Map map) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    PageInfo<PortalThumbUpRecordDTO> findEntityList(Map map) throws BaseException;
}
