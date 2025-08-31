package com.airclub.service;

import com.airclub.core.ret.BaseException;

import com.airclub.model.PortalAdvertisingDTO;
import com.airclub.result.obj.PageInfo;

import java.util.Map;

public interface PortalAdvertisingService {
    /***
     * 增加实体
     * @param portalAdvertisingDTO
     * @return
     * @throws Exception
     */
    PortalAdvertisingDTO addEntity(PortalAdvertisingDTO portalAdvertisingDTO) throws BaseException;

    /***
     * 删除实体
     * @param advertisingId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long advertisingId) throws BaseException;

    /***
     * 修改实体
     * @param portalAdvertisingDTO
     * @return
     * @throws Exception
     */
    Integer updateEntity(PortalAdvertisingDTO portalAdvertisingDTO) throws BaseException;

    /***
     * 查询实体
     * @param  advertisingId
     * @return
     * @throws Exception
     */
    PortalAdvertisingDTO findEntity(Long advertisingId) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    public PageInfo<PortalAdvertisingDTO> findEntityList(Map map) throws BaseException;

}
