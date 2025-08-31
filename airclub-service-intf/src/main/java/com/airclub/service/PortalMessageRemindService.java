package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalMessageRemindDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * @Author LiuXinrong
 * @Date 2022/3/19 18:28
 * @Version 1.0
 */
public interface PortalMessageRemindService {
    /**
     * 增加实体
     * @param portalMessageRemindDTO
     * @return
     * @throws BaseException
     */
    PortalMessageRemindDTO addEntity(PortalMessageRemindDTO portalMessageRemindDTO) throws BaseException;

    /***
     * 删除实体
     * @param messageId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long messageId) throws BaseException;

    /**
     * 修改实体
     * @param portalMessageRemindDTO
     * @return
     * @throws BaseException
     */
    Integer updateEntity(PortalMessageRemindDTO portalMessageRemindDTO) throws BaseException;

    /**
     * 查询实体
     * @param staffId
     * @return
     * @throws BaseException
     */
    PortalMessageRemindDTO findEntity(Long staffId) throws BaseException;
    /***
     * 查询实体
     * @param  portalMessageRemindDTO
     * @return
     * @throws Exception
     */
    public PortalMessageRemindDTO findEntity(PortalMessageRemindDTO portalMessageRemindDTO) throws BaseException;

    /**
     * 查询实体list
     * @param map
     * @return
     * @throws BaseException
     */
    PageInfo<PortalMessageRemindDTO> findEntityList(Map map) throws BaseException;

    /**
     * 查询实体list
     * @param map
     * @return
     * @throws BaseException
     */
    List<PortalMessageRemindDTO> getEntityList(Map map) throws BaseException;

    /***
     * 通过Name查找
     * @param paramMap
     * @return
     * @throws BaseException
     */
//    public PortalMessageRemindDTO findEntityByName(Map paramMap) throws BaseException;


}
