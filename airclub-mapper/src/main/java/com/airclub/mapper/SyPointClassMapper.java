package com.airclub.mapper;

import com.airclub.domain.SyPointClassDO;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface SyPointClassMapper extends BaseMapper<SyPointClassDO> {
    List<SyPointClassDO> findSyPointClassList(Map map);
}
