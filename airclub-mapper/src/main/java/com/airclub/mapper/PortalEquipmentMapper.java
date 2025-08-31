package com.airclub.mapper;

import com.airclub.domain.PortalEquipmentDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalEquipmentMapper extends BaseMapper<PortalEquipmentDO> {
	/***
	* 新增
	* @param portalEquipmentDo
	* @return
	*/
	Integer add(PortalEquipmentDO portalEquipmentDo);

	/***
	* 判断是否有重复
	* @param portalEquipmentDo
	* @return
	*/
	Integer checkRepeat(PortalEquipmentDO portalEquipmentDo);

	/***
	* 删除
	* @param equipmentId
	* @return
	*/
	Integer delEntity(@Param("equipmentId") Long equipmentId);

	/***
	* 更新
	* @param portalEquipmentDo
	* @return
	*/
	Integer update(PortalEquipmentDO portalEquipmentDo);

	/***
	* 查询单条
	* @param portalEquipmentDo
	* @return
	*/
	PortalEquipmentDO findEntity(PortalEquipmentDO portalEquipmentDo);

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
	List<PortalEquipmentDO> findPortalEquipmentList (Map map);
}
