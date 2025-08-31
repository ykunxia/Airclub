package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalStaffDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface PortalStaffService {
    /**
     * 增加实体
     * @param portalStaffDTO
     * @return
     * @throws BaseException
     */
    PortalStaffDTO addEntity(PortalStaffDTO portalStaffDTO) throws BaseException;

    /***
     * 删除实体
     * @param staffId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long staffId) throws BaseException;

    /**
     * 修改实体
     * @param portalStaffDTO
     * @return
     * @throws BaseException
     */
    Integer updateEntity(PortalStaffDTO portalStaffDTO) throws BaseException;


    /**
     * 查询实体
     * @param staffId
     * @return
     * @throws BaseException
     */
    PortalStaffDTO findEntity(Long staffId) throws BaseException;

    /**
     * 查询实体list
     * @param map
     * @return
     * @throws BaseException
     */
    PageInfo<PortalStaffDTO> findEntityList(Map map) throws BaseException;

    /**
     * 查询实体list
     * @param map
     * @return
     * @throws BaseException
     */
    List<PortalStaffDTO> getEntityList(Map map) throws BaseException;

    /***
     * 通过Name查找
     * @param paramMap
     * @return
     * @throws BaseException
     */
    public PortalStaffDTO findEntityByName(Map paramMap) throws BaseException;


}
