package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.CrStaffDTO;
import com.airclub.model.EnglishLevelDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/20 11:15
 * @Description
 */

public interface CrStaffService {

    /**
     * 增加实体
     * @param crStaffDTO
     * @return
     * @throws BaseException
     */
    CrStaffDTO addEntity(CrStaffDTO crStaffDTO) throws BaseException;

    /**
     * 增加实体
     * @param crStaffDTO
     * @return
     * @throws BaseException
     */
    CrStaffDTO addEntityNotUser(CrStaffDTO crStaffDTO) throws BaseException;


    /***
     * 批量导入
     * @param crStaffDTOList
     * @return
     * @throws BaseException
     */
    int batchAdd(List<CrStaffDTO> crStaffDTOList) throws BaseException;

    /***
     * 删除实体
     * @param staffId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long staffId) throws BaseException;

    /**
     * 修改实体
     * @param crStaffDTO
     * @return
     * @throws BaseException
     */
    Integer updateEntity(CrStaffDTO crStaffDTO) throws BaseException;

    /**
     * 查询实体
     * @param staffId
     * @return
     * @throws BaseException
     */
    CrStaffDTO findEntity(Long staffId) throws BaseException;

    List<EnglishLevelDTO> findEnglishLevelList(Map map) throws BaseException;

    EnglishLevelDTO findEnglishLevelByName(Map map) throws BaseException;

    /***
     * 查询所有数据，不分页
     * @param map
     * @return
     * @throws BaseException
     */
    List<CrStaffDTO> findList(Map map) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    public PageInfo<CrStaffDTO> findEntityList(Map map) throws BaseException;

    /***
     * 查询所有学生数据，不分页
     * @param map
     * @return
     * @throws BaseException
     */
    List<CrStaffDTO> findStudentList(Map map) throws BaseException;

    /***
     * 查询学生实体List
     * @param map
     * @return
     * @throws Exception
     */
    public PageInfo<CrStaffDTO> findStudentEntityList(Map map) throws BaseException;

//    List<CrStaffDTO> excelTransformList(String excelFilePath, Long classId, Long tenantId) throws BaseException;

}
