package com.airclub.mapper;

import com.airclub.domain.PortalServiceRecordDO;
import tk.mybatis.mapper.common.BaseMapper;
public interface PortalServiceRecordMapper extends BaseMapper<PortalServiceRecordDO> {
	/***
	* 新增
	* @param portalServiceRecordDo
	* @return
	*/
	Integer add(PortalServiceRecordDO portalServiceRecordDo);

}
