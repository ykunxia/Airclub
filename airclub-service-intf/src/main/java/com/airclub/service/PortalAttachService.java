package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.ConfigItemParamDTO;
import com.airclub.model.PortalAttachDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/30 19:02
 * @Description
 */


public interface PortalAttachService {

    /***
     * 增加实体
     * @param portalAttachDTO
     * @return
     * @throws Exception
     */
    PortalAttachDTO addEntity(PortalAttachDTO portalAttachDTO) throws BaseException;

    /***
     * 删除实体
     * @param attachId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long attachId) throws BaseException;

    /***
     * 修改实体
     * @param portalAttachDTO
     * @return
     * @throws Exception
     */
    Integer updateEntity(PortalAttachDTO portalAttachDTO) throws BaseException;

    /***
     * 查询实体
     * @param  attachId
     * @return
     * @throws Exception
     */
    PortalAttachDTO findEntity(Long attachId) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    PageInfo<PortalAttachDTO> findEntityList(Map map) throws BaseException;

    List<PortalAttachDTO> getEntityList(Map map) throws BaseException;
}
