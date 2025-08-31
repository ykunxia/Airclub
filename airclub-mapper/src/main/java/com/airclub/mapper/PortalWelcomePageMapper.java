package com.airclub.mapper;

import com.airclub.domain.PortalWelcomePageDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/3 22:08
 * @Description
 */

public interface PortalWelcomePageMapper extends BaseMapper<PortalWelcomePageDO> {

    /***
     * 新增
     * @param portalWelcomePageDO
     * @return
     */
    Integer add(PortalWelcomePageDO portalWelcomePageDO);

    /***
     * 判断是否有重复
     * @param portalWelcomePageDO
     * @return
     */
    Integer checkRepeat(PortalWelcomePageDO portalWelcomePageDO);

    /***
     * 删除
     * @param pageId
     * @return
     */
    Integer delEntity(@Param("pageId") Long pageId);

    /***
     * 删除
     * @param portalWelcomePageDO
     * @return
     */
    Integer delEntityUserId(PortalWelcomePageDO portalWelcomePageDO);

    /***
     * 更新
     * @param portalWelcomePageDO
     * @return
     */
    Integer update(PortalWelcomePageDO portalWelcomePageDO);

    /***
     * 查询单条
     * @param portalWelcomePageDO
     * @return
     */
    PortalWelcomePageDO findEntity(PortalWelcomePageDO portalWelcomePageDO);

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
    List<PortalWelcomePageDO> findPortalWelcomePageList(Map map);


}
