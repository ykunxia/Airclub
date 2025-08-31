package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.SyPointConfigDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface SyPointConfigService {
    /***
     * 增加实体
     * @param syPointConfigDto
     * @return
     * @throws Exception
     */
    public SyPointConfigDTO addEntity(SyPointConfigDTO syPointConfigDto) throws BaseException;

    /***
     * 删除实体
     * @param pointConfigId
     * @return
     * @throws Exception
     */
    public boolean deleteEntity(Long pointConfigId) throws BaseException;

    /***
     * 修改实体
     * @param syPointConfigDto
     * @return
     * @throws Exception
     */
    public Integer updateEntity(SyPointConfigDTO syPointConfigDto) throws BaseException;

    /***
     * 查询实体
     * @param  syPointConfigDto
     * @return
     * @throws Exception
     */
    public SyPointConfigDTO findEntity(SyPointConfigDTO syPointConfigDto) throws BaseException;
    /***
     * 通过标识查询
     * @param pointConfigId
     * @return
     * @throws BaseException
     */
    public SyPointConfigDTO findEntity(Long pointConfigId) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    public PageInfo<SyPointConfigDTO> findEntityList(Map map) throws BaseException;

    /***
     * 查询实体List(不分页)
     * @param map
     * @return
     * @throws Exception
     */
    public List<SyPointConfigDTO> getEntityList(Map map) throws BaseException;

}
