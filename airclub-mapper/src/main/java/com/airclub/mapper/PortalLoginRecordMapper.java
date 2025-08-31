package com.airclub.mapper;

import com.airclub.domain.PortalLoginRecordDO;;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

public interface PortalLoginRecordMapper extends BaseMapper<PortalLoginRecordDO> {
    List<PortalLoginRecordDO> getLastLoginRecordByDeviceId(PortalLoginRecordDO portalLoginRecordDO);
}
