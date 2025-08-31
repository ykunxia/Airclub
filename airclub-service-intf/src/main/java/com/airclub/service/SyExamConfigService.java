package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalRoleDTO;
import com.airclub.model.SyExamConfigDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface SyExamConfigService {
    /**
     * 增加实体
     * @param syExamConfigDTO
     * @return
     * @throws BaseException
     */
    SyExamConfigDTO addEntity(SyExamConfigDTO syExamConfigDTO) throws BaseException;

    /***
     * 删除实体
     * @param examId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long examId) throws BaseException;

    /**
     * 修改实体
     * @param syExamConfigDTO
     * @return
     * @throws BaseException
     */
    Integer updateEntity(SyExamConfigDTO syExamConfigDTO) throws BaseException;

    /**
     * 查询实体
     * @param examId
     * @return
     * @throws BaseException
     */
    SyExamConfigDTO findEntity(Long examId) throws BaseException;

    List<SyExamConfigDTO> getEntityList(Map map) throws BaseException;

    /**
     * 查询实体list
     * @param map
     * @return
     * @throws BaseException
     */
    PageInfo<SyExamConfigDTO> findEntityList(Map map) throws BaseException;

    /***
     * 通过Name查找
     * @param paramMap
     * @return
     * @throws BaseException
     */
    SyExamConfigDTO findEntityByName(Map paramMap) throws BaseException;

    List<SyExamConfigDTO> getDateList(Map map) throws BaseException;

}
