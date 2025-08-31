package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalShareRecordDTO;
import com.airclub.model.PortalTenantDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * @author dingxu
 * @description
 * @date 2021/12/31 19:18
 */
public interface PortalShareRecordService {
    /***
     * 增加实体
     * @param portalShareRecordDTO
     * @return
     * @throws Exception
     */
    PortalShareRecordDTO addEntity(PortalShareRecordDTO portalShareRecordDTO) throws BaseException;

    /***
     * 删除实体
     * @param record
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long record) throws BaseException;

    /***
     * 修改实体
     * @param portalShareRecordDTO
     * @return
     * @throws Exception
     */
    Integer updateEntity(PortalShareRecordDTO portalShareRecordDTO) throws BaseException;

    /***
     * 查询实体
     * @param  portalShareRecordDTO
     * @return
     * @throws Exception
     */
    PortalShareRecordDTO findEntity(PortalShareRecordDTO portalShareRecordDTO) throws BaseException;

    PortalShareRecordDTO findEntity(Long record) throws BaseException;

    List<PortalShareRecordDTO> getEntityList(Map map) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    PageInfo<PortalShareRecordDTO> findEntityList(Map map) throws BaseException;
}
