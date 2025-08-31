package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.PageInfo;

import java.util.List;
import java.util.Map;

public interface PortalUserService {

    /***
     * 新增用户
     * @param portalUserDTO
     * @return
     */
    Long addPortalUser(PortalUserDTO portalUserDTO) throws BaseException;

    /***
     * 批量导入
     * @param portalUserDTOList
     * @return
     * @throws BaseException
     */
    int batchAdd(List<PortalUserDTO> portalUserDTOList) throws BaseException;

    /***
     * 通过主键查询
     * @param userId
     * @return
     */
    PortalUserDTO findPortalUserById(Long userId);

    /***
     * 根据输入参数查询单个实例
     * @param portalUserDTO
     * @return
     */
    PortalUserDTO findPortalUser(PortalUserDTO portalUserDTO);

    /***
     * 禁用用户
     * @param userId
     * @return
     */
    Integer disablePortalUser(Long userId);

    /***
     * 启用用户
     * @param userId
     * @return
     */
    Integer enablePortalUser(Long userId);

    /***
     * 删除Portal用户
     * @param userId
     * @return
     */
    Integer deletePortalUser(Long userId);

    /***
     * 更新Portal用户
     * @param portalUserDTO
     * @return
     */
    Integer updatePortalUser(PortalUserDTO portalUserDTO) throws BaseException;


    /***
     * 更新Portal用户
     * @param portalUserDTO
     * @return
     */
    Integer updateLoginInfo(PortalUserDTO portalUserDTO);

    /***
     * 查询实体List
     * @param map
     * @return
     * @throws Exception
     */
    List<PortalUserDTO> qryEntityList(Map map) throws BaseException;

    /***
     * 返回带分页信息的列表
     * @param map
     * @return
     * @throws BaseException
     */
    PageInfo<PortalUserDTO> findEntityList(Map map) throws BaseException;

}
