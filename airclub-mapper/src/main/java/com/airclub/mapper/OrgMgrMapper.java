package com.airclub.mapper;

import com.airclub.domain.OrgMgrDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface OrgMgrMapper extends BaseMapper<OrgMgrDO> {
    /***
     * 新增
     * @param orgMgrDO
     * @return
     */
    Integer add(OrgMgrDO orgMgrDO);

    /***
     * 判断是否有重复
     * @param orgMgrDO
     * @return
     */
    Integer checkRepeat(OrgMgrDO orgMgrDO);

    /***
     * 删除
     * @param orgId
     * @return
     */
    Integer delEntity(@Param("orgId") Long orgId);

    /***
     * 更新
     * @param orgMgrDO
     * @return
     */
     Integer update(OrgMgrDO orgMgrDO);

    /***
     * 查询单条
     * @param orgMgrDO
     * @return
     */
    OrgMgrDO findEntity(OrgMgrDO orgMgrDO);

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
    List<OrgMgrDO> findOrgMgrList(Map map);
}
