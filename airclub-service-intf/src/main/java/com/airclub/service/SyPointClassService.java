package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.SyPointClassDTO;

import java.util.List;
import java.util.Map;

public interface SyPointClassService {
    List<SyPointClassDTO> findEntityList(Map map) throws BaseException;

    SyPointClassDTO findEntityByName(Map map) throws BaseException;
}
