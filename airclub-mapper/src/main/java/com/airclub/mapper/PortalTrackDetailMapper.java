package com.airclub.mapper;

import com.airclub.domain.PortalTrackDetailDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalTrackDetailMapper extends BaseMapper<PortalTrackDetailDO> {
	/***
	* 新增
	* @param portalTrackDetailDo
	* @return
	*/
	Integer add(PortalTrackDetailDO portalTrackDetailDo);

	/***
	* 判断是否有重复
	* @param portalTrackDetailDo
	* @return
	*/
	Integer checkRepeat(PortalTrackDetailDO portalTrackDetailDo);

	/***
	* 删除
	* @param trackId
	* @return
	*/
	Integer delEntity(@Param("trackId") Long trackId);

	/***
	* 更新
	* @param portalTrackDetailDo
	* @return
	*/
	Integer update(PortalTrackDetailDO portalTrackDetailDo);

	/***
	* 查询单条
	* @param portalTrackDetailDo
	* @return
	*/
	PortalTrackDetailDO findEntity(PortalTrackDetailDO portalTrackDetailDo);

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
	List<PortalTrackDetailDO> findPortalTrackDetailList (Map map);
}
