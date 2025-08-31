package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.CrStaffDTO;
import com.airclub.model.PortalEnterpriseDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface PortalEnterpriseService {
    /**
     * 增加实体
     * @param portalEnterpriseDTO
     * @return
     * @throws Exception
     */
    PortalEnterpriseDTO addEntity(PortalEnterpriseDTO portalEnterpriseDTO) throws BaseException;

    /***
     * 批量导入
     * @param portalEnterpriseDTOList
     * @return
     * @throws BaseException
     */
    int batchAdd(List<PortalEnterpriseDTO> portalEnterpriseDTOList) throws BaseException;

    /***
     * 删除实体
     * @param enterpriseId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long enterpriseId) throws BaseException;

    /**
     * 修改实体
     * @param portalEnterpriseDTO
     * @return
     * @throws Exception
     */
    Integer updateEntity(PortalEnterpriseDTO portalEnterpriseDTO) throws BaseException;


    /**
     * 查询实体
     * @param enterpriseId
     * @return
     * @throws Exception
     */
    PortalEnterpriseDTO findEntity(Long enterpriseId) throws BaseException;

    List<PortalEnterpriseDTO> getEntityList(Map map) throws BaseException;

    PortalEnterpriseDTO findEntityByName(Map map) throws BaseException;

    /**
     * 查询实体list
     * @param map
     * @return
     * @throws Exception
     */
    PageInfo<PortalEnterpriseDTO> findEntityList(Map map) throws BaseException;

    List<PortalEnterpriseDTO> excelTransformList(String excelFilePath,Long roleId, Long tenantId) throws BaseException;


}
