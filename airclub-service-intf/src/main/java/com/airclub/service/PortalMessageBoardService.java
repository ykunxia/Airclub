package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalMessageBoardDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * @Author LiuXinrong
 * @Date 2022/3/20 18:00
 * @Version 1.0
 */
public interface PortalMessageBoardService {

    /***
     * 增加实体
     * @param portalMessageBoardDTO
     * @return
     * @throws Exception
     */
    PortalMessageBoardDTO addEntity(PortalMessageBoardDTO portalMessageBoardDTO) throws BaseException;

    /***
     * 删除实体
     * @param messageId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long messageId) throws BaseException;

    /***
     * 修改实体
     * @param portalMessageBoardDTO
     * @return
     * @throws Exception
     */
    Integer updateEntity(PortalMessageBoardDTO portalMessageBoardDTO) throws BaseException;

    /***
     * 查询实体
     * @param  messageId
     * @return
     * @throws Exception
     */
    PortalMessageBoardDTO findEntity(Long messageId) throws BaseException;

    /***
     * 查询List
     * @param map
     * @return
     * @throws BaseException
     */
    List<PortalMessageBoardDTO> findList(Map map) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    PageInfo<PortalMessageBoardDTO> findEntityList(Map map) throws BaseException;

}
