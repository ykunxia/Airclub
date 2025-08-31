package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalMenuDO;
import com.airclub.mapper.PortalMenuMapper;
import com.airclub.mapper.PortalRoleMenuMapper;
import com.airclub.model.PortalMenuDTO;
import com.airclub.model.PortalTenantDTO;
import com.airclub.service.PortalMenuService;
import com.airclub.service.PortalTenantService;
import com.airclub.service.SequenceService;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class PortalMenuServiceImpl implements PortalMenuService {
    private Logger logger = LoggerFactory.getLogger(PortalMenuServiceImpl.class);
    @Autowired
    PortalMenuMapper portalMenuMapper;

    @Autowired
    PortalRoleMenuMapper portalRoleMenuMapper;

    @Autowired
    SequenceService sequenceService;

    @Autowired
    PortalTenantService portalTenantService;

    /**
     * 查询菜单的DO
     */
    Map portalMenuDOQuery;
    /***
     * 菜单列表
     */
    List<PortalMenuDO> menuDOList;

    List<PortalMenuDTO> menuDTOList;

    @Override
    public boolean checkRepeat(PortalMenuDTO portalMenuDTO) {
        PortalMenuDO portalMenuDO = new PortalMenuDO();
        BeanUtils.copyProperties(portalMenuDTO, portalMenuDO);
        int count = portalMenuMapper.checkRepeat(portalMenuDO);
        return count > 0 ? true : false;
    }

    @Override
    public synchronized PortalMenuDTO addMenu(PortalMenuDTO portalMenuDTO) {
        logger.info("===addEntity:{}", JSON.toJSONString(portalMenuDTO));
        PortalMenuDO portalMenuDO = new PortalMenuDO();
        BeanUtils.copyProperties(portalMenuDTO, portalMenuDO);
        Long menuId = sequenceService.getSequenceId("PORTAL_MENU.MENU_ID_SEQ");
        portalMenuDO.setMenuId(menuId);
        portalMenuDO.setGmtCreated(new Date());
        portalMenuDO.setMenuState("0AA");
        portalMenuDO.setVersion(0L);
        if (portalMenuMapper.insert(portalMenuDO) > 0) {
            BeanUtils.copyProperties(portalMenuDO, portalMenuDTO);
            return portalMenuDTO;
        }
        return null;
    }

    @Override
    public int deleteMenu(Long menuId) {
        logger.info("deleteEntity:{}", JSON.toJSONString(menuId));
//        boolean blExists = portalMenuMapper.existsWithPrimaryKey(menuId);
        PortalMenuDO portalMenuDO = portalMenuMapper.selectByPrimaryKey(menuId);
        if (null != portalMenuDO) {
//            return portalMenuMapper.deleteByPrimaryKey(menuId);
            portalMenuDO.setMenuState("0XX");
            return portalMenuMapper.updateByPrimaryKey(portalMenuDO);
        }
        return 0;
    }

    @Override
    public int batchDeleteMenu(Long[] menuIds) {
        List<Long> menuIdList =  Arrays.asList(menuIds);
        return portalMenuMapper.batchDeleteMenu(menuIdList);
    }

    @Override
    public int modifyMenu(PortalMenuDTO portalMenuDTO) {
        if (null == portalMenuDTO || null == portalMenuDTO.getMenuId()) {
            return 0;
        }
        PortalMenuDO portalMenuDO = portalMenuMapper.selectByPrimaryKey(portalMenuDTO.getMenuId());
        if (null == portalMenuDO) {
            return 0;
        }
        portalMenuDO = new PortalMenuDO();
        BeanUtils.copyProperties(portalMenuDTO, portalMenuDO);
        portalMenuDO.setGmtModified(new Date());
        return portalMenuMapper.updateMenu(portalMenuDO);
    }

    @Override
    public PortalMenuDTO getMenuObj(Long menuId) {
        if (null == menuId) {
            return null;
        }
        PortalMenuDO portalMenuDO = portalMenuMapper.selectByPrimaryKey(menuId);
        if (null == portalMenuDO) {
            return null;
        }
        PortalMenuDTO portalMenuDTO = new PortalMenuDTO();
        BeanUtils.copyProperties(portalMenuDO, portalMenuDTO);
        portalMenuDOQuery = new HashMap();
        portalMenuDOQuery.put("menuParentId", menuId);
        menuDOList = portalMenuMapper.getPortalMenuList(portalMenuDOQuery);
        menuDTOList = ObjectConversion.copy(menuDOList, PortalMenuDTO.class);
//        // 不限制菜单类型，查询所有
//        getMenuListByParentMenuIdRecursive(menuDTOList, null);
        portalMenuDTO.setMenuDTOList(menuDTOList);
        int menuGrade = 1;
        // 是第一层
        if (null == portalMenuDTO.getMenuParentId() || portalMenuDTO.getMenuParentId() == 0) {
            portalMenuDTO.setMenuGrade(menuGrade);
            return portalMenuDTO;
        }
        menuGrade ++;
        PortalMenuDO up1PortalMenuDO = portalMenuMapper.selectByPrimaryKey(portalMenuDTO.getMenuParentId());
        // 是第二层
        if (null == up1PortalMenuDO.getMenuParentId() || up1PortalMenuDO.getMenuParentId() == 0) {
            portalMenuDTO.setMenuGrade(menuGrade);
            portalMenuDTO.setMenuGrade1MenuId(up1PortalMenuDO.getMenuId());
            return portalMenuDTO;
        }

        menuGrade ++;
        PortalMenuDO up2PortalMenuDO = portalMenuMapper.selectByPrimaryKey(up1PortalMenuDO.getMenuParentId());
        // 是第三层
        if (null == up2PortalMenuDO.getMenuParentId() || up2PortalMenuDO.getMenuParentId() == 0) {
            portalMenuDTO.setMenuGrade(menuGrade);
            portalMenuDTO.setMenuGrade2MenuId(up1PortalMenuDO.getMenuId());
            portalMenuDTO.setMenuGrade1MenuId(up2PortalMenuDO.getMenuId());
            return portalMenuDTO;
        }
        return portalMenuDTO;
    }

    public List<PortalMenuDTO> getMenuListByParentMenuIdRecursive(List<PortalMenuDTO> menuDTOList, List<String> menuTypeList) {
        Integer menuGrade;
        for (PortalMenuDTO portalMenuDTO : menuDTOList) {
            portalMenuDOQuery = new HashMap();
            portalMenuDOQuery.put("menuParentId", portalMenuDTO.getMenuId());
            portalMenuDOQuery.put("menuTypeList", menuTypeList);
            // 一个循环层级是一样的，只要取一次
            menuGrade = portalMenuDTO.getMenuGrade();
            if (null != menuGrade) {
                menuGrade ++;
            }
            menuDOList = portalMenuMapper.getPortalMenuList(portalMenuDOQuery);
            if (null != menuDOList && !menuDOList.isEmpty()) {
                portalMenuDOQuery.put("menuParentId", portalMenuDTO.getMenuId());
                menuDTOList = ObjectConversion.copy(menuDOList, PortalMenuDTO.class);
                Integer finalMenuGrade = menuGrade;
                if (null != finalMenuGrade) {
                    menuDTOList.stream().forEach(menuObj-> menuObj.setMenuGrade(finalMenuGrade));
                }
                getMenuListByParentMenuIdRecursive(menuDTOList, menuTypeList);
                portalMenuDTO.setMenuDTOList(menuDTOList);
            }
            else {
                portalMenuDTO.setMenuDTOList(new ArrayList<>());
            }
        }
        return menuDTOList;
    }

    // 角色菜单选择排除在外的菜单
    String[] notShowMenu = {"新增温度", "温度管理", "烧制记录查询", "新增卸窑记录", "卸窑记录", "砖料入库", "砖料出库", "添加租户", "租户管理", "温度管理", "出库管理(详)"};
    List notShowMenuNameList = Arrays.asList(notShowMenu);

    @Override
    public List<PortalMenuDTO> getMenuList(Map menuQueryMap) throws BaseException {
        PortalTenantDTO portalTenantDTO = portalTenantService.findEntity(MapUtils.getLong(menuQueryMap, "tenantId"));
        List<String> menuTypeList = new ArrayList<>();
        if (null != portalTenantDTO.getMenuTypes()) {
            menuTypeList.addAll(Arrays.asList(portalTenantDTO.getMenuTypes().split(",")));
            // 公共类型的菜单
            if (!menuTypeList.contains("C")) {
                menuTypeList.add("C");
            }
            menuQueryMap.put("menuTypeList", menuTypeList);
        }

        Long menuParentId = MapUtils.getLong(menuQueryMap, "menuParentId", null);
//        menuQueryMap.put("menuParentId", menuParentId);
//        menuQueryMap.put("pageSize", 1000L);
        menuDOList = portalMenuMapper.getPortalMenuList(menuQueryMap);
        menuDTOList = ObjectConversion.copy(menuDOList, PortalMenuDTO.class);
        if (null != menuParentId && menuParentId.equals(0L)) {
            menuDTOList = menuDTOList.stream().map(menuObj->{
                menuObj.setMenuGrade(1);
                return menuObj;
            }).collect(Collectors.toList());
        }
        // 排除不要显示的
        menuDTOList = menuDTOList.stream().filter(item -> !notShowMenuNameList.contains(item.getMenuName())).collect(Collectors.toList());

        // 过滤出对应租户的菜单
        if (CollectionUtils.isNotEmpty(menuTypeList)) {
            List<String> finalMenuTypeList = menuTypeList;
            menuDTOList = menuDTOList.stream().filter(item -> finalMenuTypeList.contains(item.getMenuType()) || ("C").equals(item.getMenuType())).collect(Collectors.toList());
        }

        Boolean isRecursive = MapUtils.getBoolean(menuQueryMap, "isRecursive", Boolean.FALSE);
        if (Boolean.TRUE.equals(isRecursive.booleanValue())) {
            // 默认递归
            getMenuListByParentMenuIdRecursive(menuDTOList, menuTypeList);
        }
        return menuDTOList;
    }

    @Override
    public List<PortalMenuDTO> getPortalMenuListByTop2MenuId(Map menuQueryMap) throws BaseException {
        PortalTenantDTO portalTenantDTO = portalTenantService.findEntity(MapUtils.getLong(menuQueryMap, "tenantId"));
        List<String> menuTypeList = new ArrayList<>();
        if (null != portalTenantDTO.getMenuTypes()) {
            menuTypeList = Arrays.asList(portalTenantDTO.getMenuTypes().split(","));
        }

        // 查询纯菜单
        Long menuParentId = MapUtils.getLong(menuQueryMap, "menuParentId", 0L);
        menuQueryMap.put("menuParentId", menuParentId);
        menuDOList = portalMenuMapper.getPortalMenuListByTop2MenuId(menuQueryMap);
        menuDTOList = ObjectConversion.copy(menuDOList, PortalMenuDTO.class);

        // 排除不要显示的
        menuDTOList = menuDTOList.stream().filter(item -> !notShowMenuNameList.contains(item.getMenuName())).collect(Collectors.toList());

        // 过滤出对应租户的菜单
        if (CollectionUtils.isNotEmpty(menuTypeList)) {
            List<String> finalMenuTypeList = menuTypeList;
            menuDTOList = menuDTOList.stream().filter(item -> finalMenuTypeList.contains(item.getMenuType()) || ("C").equals(item.getMenuType())).collect(Collectors.toList());
        }

        // 排序
        if (CollectionUtils.isNotEmpty(menuDTOList)) {
            Collections.sort(menuDTOList, new Comparator<PortalMenuDTO>() {
                @Override
                public int compare(PortalMenuDTO o1, PortalMenuDTO o2) {
                    if (null == o1.getParentMenuSort() || null == o2.getParentMenuSort()) {
                        return 0;
                    }
                    // 正序
                    long i = o1.getParentMenuSort().compareTo(o2.getParentMenuSort());
                    if (i == 0) {
                        i = o1.getMenuSort().compareTo(o2.getMenuSort());
                    }
                    return (int) i;
                }
            });
        }
        if (null != menuQueryMap.get("roleId")) {
            Map portalMenuDOQuery = new HashMap();
            portalMenuDOQuery.put("roleId", menuQueryMap.get("roleId"));
            List<PortalMenuDO> rootMenuDOList = portalRoleMenuMapper.getPortalMenuListByRoleId(portalMenuDOQuery);
            if (CollectionUtils.isNotEmpty(rootMenuDOList)) {
                List<Long> menuIdList = rootMenuDOList.stream().map(PortalMenuDO::getMenuId).collect(Collectors.toList());
                menuDTOList.stream().map(menuObj -> {
                    if (menuIdList.contains(menuObj.getMenuId())) {
                        menuObj.setSelected("Y");
                    }
                    else {
                        menuObj.setSelected("N");
                    }
                    return menuObj;
                }).collect(Collectors.toList());
            }
        }


        return menuDTOList;
    }
}
