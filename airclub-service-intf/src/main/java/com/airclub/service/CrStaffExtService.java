package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.CrStaffExtDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/25 16:41
 * @Description
 */

public interface CrStaffExtService {

    /***
     * 增加实体
     * @param crStaffExtDTO
     * @return
     * @throws Exception
     */
    public CrStaffExtDTO addEntity(CrStaffExtDTO crStaffExtDTO) throws BaseException;

    /***
     * 删除实体
     * @param extId
     * @return
     * @throws Exception
     */
    public boolean deleteEntity(Long extId) throws BaseException;

    /***
     * 删除指定员工下的拓展信息
     * @param staffId
     * @return
     * @throws BaseException
     */
    public boolean deleteEntityByStaffId(Long staffId) throws BaseException;

    /***
     * 修改实体
     * @param crStaffExtDTO
     * @return
     * @throws Exception
     */
    public Integer updateEntity(CrStaffExtDTO crStaffExtDTO) throws BaseException;

    /***
     * 查询实体
     * @param  crStaffExtDTO
     * @return
     * @throws Exception
     */
    public CrStaffExtDTO findEntity(CrStaffExtDTO crStaffExtDTO) throws BaseException;

    /***
     * 查询所有数据，不分页
     * @param map
     * @return
     * @throws BaseException
     */
    List<CrStaffExtDTO> findList(Map map) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    public PageInfo<CrStaffExtDTO> findEntityList(Map map) throws BaseException;

}
