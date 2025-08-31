package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalInfoCollectionDTO;
import com.airclub.model.PortalStaffDTO;
import com.airclub.model.SyPointConfigDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface PortalInfoCollectionService {
    /**
     * 增加实体
     * @param portalInfoCollectionDTO
     * @return
     * @throws BaseException
     */
    PortalInfoCollectionDTO addEntity(PortalInfoCollectionDTO portalInfoCollectionDTO) throws BaseException;

    /***
     * 删除实体
     * @param infoId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long infoId) throws BaseException;

    /**
     * 修改实体
     * @param portalInfoCollectionDTO
     * @return
     * @throws BaseException
     */
    Integer updateEntity(PortalInfoCollectionDTO portalInfoCollectionDTO) throws BaseException;


    /**
     * 查询实体
     * @param infoId
     * @return
     * @throws BaseException
     */
    PortalInfoCollectionDTO findEntity(Long infoId) throws BaseException;

    /**
     * 查询实体list
     * @param map
     * @return
     * @throws BaseException
     */
    PageInfo<PortalInfoCollectionDTO> findEntityList(Map map) throws BaseException;
    /***
     * 查询实体List(不分页)
     * @param map
     * @return
     * @throws Exception
     */
    public List<PortalInfoCollectionDTO> getEntityList(Map map) throws BaseException;

}
