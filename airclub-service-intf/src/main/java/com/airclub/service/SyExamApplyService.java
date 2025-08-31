package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.SyExamApplyDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface SyExamApplyService {
    /**
     * 增加实体
     * @param syExamApplyDTO
     * @return
     * @throws BaseException
     */
    SyExamApplyDTO addEntity(SyExamApplyDTO syExamApplyDTO) throws BaseException;

    /***
     * 删除实体
     * @param applyId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long applyId) throws BaseException;

    /**
     * 修改实体
     * @param syExamApplyDTO
     * @return
     * @throws BaseException
     */
    Integer updateEntity(SyExamApplyDTO syExamApplyDTO) throws BaseException;

    /**
     * 查询实体
     * @param applyId
     * @return
     * @throws BaseException
     */
    SyExamApplyDTO findEntity(Long applyId) throws BaseException;

    List<SyExamApplyDTO> getEntityList(Map map) throws BaseException;

    /**
     * 查询实体list
     * @param map
     * @return
     * @throws BaseException
     */
    PageInfo<SyExamApplyDTO> findEntityList(Map map) throws BaseException;

}
