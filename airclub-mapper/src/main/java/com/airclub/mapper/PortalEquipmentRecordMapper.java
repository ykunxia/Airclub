package com.airclub.mapper;

import com.airclub.domain.PortalEquipmentRecordDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalEquipmentRecordMapper extends BaseMapper<PortalEquipmentRecordDO> {
	/***
	* 新增
	* @param portalEquipmentRecordDo
	* @return
	*/
	Integer add(PortalEquipmentRecordDO portalEquipmentRecordDo);

	/***
	* 判断是否有重复
	* @param portalEquipmentRecordDo
	* @return
	*/
	Integer checkRepeat(PortalEquipmentRecordDO portalEquipmentRecordDo);

	/***
	* 删除
	* @param recordId
	* @return
	*/
	Integer delEntity(@Param("recordId") Long recordId);

	/***
	* 更新
	* @param portalEquipmentRecordDo
	* @return
	*/
	Integer update(PortalEquipmentRecordDO portalEquipmentRecordDo);

	/***
	* 查询单条
	* @param portalEquipmentRecordDo
	* @return
	*/
	PortalEquipmentRecordDO findEntity(PortalEquipmentRecordDO portalEquipmentRecordDo);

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
	List<PortalEquipmentRecordDO> findPortalEquipmentRecordList (Map map);
}
