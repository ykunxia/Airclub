package com.airclub.mapper;

import com.airclub.domain.PortalSmsRecordDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalSmsRecordMapper extends BaseMapper<PortalSmsRecordDO> {
	/***
	* 新增
	* @param portalSmsRecordDo
	* @return
	*/
	Integer add(PortalSmsRecordDO portalSmsRecordDo);

	/***
	* 判断是否有重复
	* @param portalSmsRecordDo
	* @return
	*/
	Integer checkRepeat(PortalSmsRecordDO portalSmsRecordDo);

	/***
	* 删除
	* @param recordId
	* @return
	*/
	Integer delEntity(@Param("recordId") Long recordId);

	/***
	* 更新
	* @param portalSmsRecordDo
	* @return
	*/
	Integer update(PortalSmsRecordDO portalSmsRecordDo);

	/***
	* 查询单条
	* @param portalSmsRecordDo
	* @return
	*/
	PortalSmsRecordDO findEntity(PortalSmsRecordDO portalSmsRecordDo);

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
	List<PortalSmsRecordDO> findPortalSmsRecordList (Map map);
}
