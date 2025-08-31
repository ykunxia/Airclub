package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalWelcomePageDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/3 22:07
 * @Description
 */

public interface PortalWelcomePageService {

    /***
     * 增加实体
     * @param portalWelcomePageDTO
     * @return
     * @throws Exception
     */
    public PortalWelcomePageDTO addEntity(PortalWelcomePageDTO portalWelcomePageDTO) throws BaseException;

    /***
     * 删除实体
     * @param pageId
     * @return
     * @throws Exception
     */
    public boolean deleteEntity(Long pageId) throws BaseException;

    /***
     * 修改实体
     * @param portalWelcomePageDTO
     * @return
     * @throws Exception
     */
    public Integer updateEntity(PortalWelcomePageDTO portalWelcomePageDTO) throws BaseException;

    /***
     * 查询实体
     * @param  pageId
     * @return
     * @throws Exception
     */
    public PortalWelcomePageDTO findEntity(PortalWelcomePageDTO portalWelcomePageDTO) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    public PageInfo<PortalWelcomePageDTO> findEntityList(Map map) throws BaseException;

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws BaseException
     */
    public List<PortalWelcomePageDTO> findList(Map map) throws BaseException;
}
