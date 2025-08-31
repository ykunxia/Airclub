package com.airclub.mapper;

import com.airclub.domain.PortalTargetSettingDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalTargetSettingMapper extends BaseMapper<PortalTargetSettingDO> {
	/***
	* 新增
	* @param portalTargetSettingDo
	* @return
	*/
	Integer add(PortalTargetSettingDO portalTargetSettingDo);

	/***
	* 判断是否有重复
	* @param portalTargetSettingDo
	* @return
	*/
	Integer checkRepeat(PortalTargetSettingDO portalTargetSettingDo);

	/***
	* 删除
	* @param targetId
	* @return
	*/
	Integer delEntity(@Param("targetId") Long targetId);

	/***
	* 更新
	* @param portalTargetSettingDo
	* @return
	*/
	Integer update(PortalTargetSettingDO portalTargetSettingDo);

	/***
	* 查询单条
	* @param portalTargetSettingDo
	* @return
	*/
	PortalTargetSettingDO findEntity(PortalTargetSettingDO portalTargetSettingDo);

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
	List<PortalTargetSettingDO> findPortalTargetSettingList (Map map);
}
