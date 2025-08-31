package com.airclub.mapper;

import com.airclub.domain.PortalUserDO;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface PortalUserMapper extends BaseMapper<PortalUserDO> {

    /***
     * 批量新增
     * @param portalUserDOList
     * @return
     */
    Integer batchAdd(List<PortalUserDO> portalUserDOList);

    /***
     * 更新
     * @param portalUserDO
     * @return
     */
    Integer update(PortalUserDO portalUserDO);

    /***
     * 只更新登录信息
     * @param portalUserDO
     * @return
     */
    Integer loginInfoUpdate(PortalUserDO portalUserDO);

    /***
     * 查询单条信息
     * @param params
     * @return
     */
    Map getObj(Map params);

    /***
     * 根据条件查询
     * @return
     */
    PortalUserDO userLogin(PortalUserDO portalUserDO);

    /***
     * 查询总条数
     * @param map
     * @return
     */
    Integer existUserCode(Map map);

    /***
     * 查询总条数
     * @param map
     * @return
     */
    Integer findCount(Map map);

	/***
	 * 查询列表
	 * @param map
	 * @return
	 */
	List<PortalUserDO> findPortalUserList(Map map);

    /**
     * 查询电话列表对应的数据
     * @param map
     * @return
     */
    List<PortalUserDO> findPortalUserListByTelList(Map map);
}
