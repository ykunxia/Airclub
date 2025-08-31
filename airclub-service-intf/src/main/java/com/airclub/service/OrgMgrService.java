package com.airclub.service;


import com.airclub.core.ret.BaseException;
import com.airclub.model.CrCollegeClassGradesDTO;
import com.airclub.model.OrgMgrDTO;
import com.airclub.result.obj.PageInfo;

import java.util.Map;

/**
 * @author yangtaoyan
 * @description
 * @date 2021/7/30 11:45
 */
public interface OrgMgrService {
    /***
     * 增加实体
     * @param orgMgrDTO
     * @return
     * @throws Exception
     */
    OrgMgrDTO addEntity(OrgMgrDTO orgMgrDTO) throws BaseException;

    /***
     * 删除实体
     * @param orgId
     * @return
     * @throws Exception
     */
    boolean deleteEntity(Long orgId) throws BaseException;

    /***
     * 修改实体
     * @param orgMgrDTO
     * @return
     * @throws Exception
     */
    Integer updateEntity(OrgMgrDTO orgMgrDTO) throws BaseException;

    /***
     * 查询实体
     * @param  orgId
     * @return
     * @throws Exception
     */
    OrgMgrDTO findEntity(Long orgId) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
     PageInfo<OrgMgrDTO> findEntityList(Map map) throws BaseException;

    OrgMgrDTO findEntityByName(Map paramMap) throws BaseException;

}
