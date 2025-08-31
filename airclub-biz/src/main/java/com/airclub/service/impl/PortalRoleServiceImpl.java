package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalTenantDTO;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.domain.PortalMenuDO;
import com.airclub.domain.PortalRoleDO;
import com.airclub.domain.PortalRoleMenuDO;
import com.airclub.mapper.PortalRoleMapper;
import com.airclub.mapper.PortalRoleMenuMapper;
import com.airclub.model.PortalMenuDTO;
import com.airclub.model.PortalRoleDTO;
import com.airclub.model.PortalRoleMenuDTO;
import com.airclub.service.CommonService;
import com.airclub.service.PortalMenuService;
import com.airclub.service.PortalRoleService;
import com.airclub.service.PortalTenantService;
import com.airclub.service.PortalUserService;
import com.airclub.service.SequenceService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.spring.SpringContext;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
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
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Component
public class PortalRoleServiceImpl implements PortalRoleService {
    Logger logger = LoggerFactory.getLogger(PortalRoleServiceImpl.class);

    @Autowired
    PortalRoleMapper portalRoleMapper;

    @Autowired
    PortalRoleMenuMapper portalRoleMenuMapper;

    @Autowired
    PortalMenuService portalMenuService;

    @Autowired
    PortalTenantService portalTenantService;

    @Autowired
    PortalUserService portalUserService;

    @Autowired
    CommonService commonService;

    @Autowired
    SequenceService sequenceService;

    @Override
    public PortalRoleDTO saveRole(PortalRoleDTO portalRoleDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalRoleDTO));
        if (null == portalRoleDTO) {
            return null;
        }

        PortalRoleDO portalRoleDO = new PortalRoleDO();
        BeanUtils.copyProperties(portalRoleDTO, portalRoleDO);
        int record = portalRoleMapper.checkRepeat(portalRoleDO);
        if (record > 0) {
            throw new BaseException("repeat_check");
        }

        Long roleId = sequenceService.getSequenceId("PORTAL_ROLE.ROLE_ID_SEQ");
        portalRoleDO.setRoleId(roleId);
        if (StringUtils.isEmpty(portalRoleDO.getRoleCode())) {
            String roleCode = UUID.randomUUID().toString();
            roleCode = roleCode.replace("-", "");
            roleCode = roleCode.length() > 30 ? roleCode.substring(0, 30) : roleCode;
            portalRoleDO.setRoleCode(roleCode);
        }
        if (null == portalRoleDO.getRoleSort()) {
            portalRoleDO.setRoleSort(10);
        }
        if (null == portalRoleDO.getRoleLevel()) {
            portalRoleDO.setRoleLevel(1);
        }
        portalRoleDO.setGmtCreated(new Date());
        portalRoleDO.setRoleState("0AA");
        portalRoleDO.setVersion(0L);
        portalRoleDO.setIsRoot("N");
        if (portalRoleMapper.insert(portalRoleDO) > 0) {
            BeanUtils.copyProperties(portalRoleDO, portalRoleDTO);
            return portalRoleDTO;
        }
        return null;
    }

    @Override
    public int deleteRole(Long roleId) throws BaseException {
        logger.info("deleteEntity:{}", JSON.toJSONString(roleId));
        if (null == roleId) {
            return 0;
        }
        PortalRoleDO portalRoleDO = portalRoleMapper.selectByPrimaryKey(roleId);
        if (null == portalRoleDO || "0XX".equalsIgnoreCase(portalRoleDO.getRoleState())) {
            throw new BaseException("not.found");
        }
        portalRoleDO.setRoleState("0XX");
        return portalRoleMapper.updateByPrimaryKey(portalRoleDO);
    }

    @Override
    public int modifyRole(PortalRoleDTO portalRoleDTO) throws BaseException {
        if (null == portalRoleDTO || null == portalRoleDTO.getRoleId()) {
            return 0;
        }
        PortalRoleDO portalRoleDO = new PortalRoleDO();
        BeanUtils.copyProperties(portalRoleDTO, portalRoleDO);
        PortalRoleDO _portalRoleDO = portalRoleMapper.selectByPrimaryKey(portalRoleDTO.getRoleId());
        if (null == portalRoleDO) {
            return 0;
        }
        if (!_portalRoleDO.getRoleName().equals(portalRoleDTO.getRoleName())) {
            PortalRoleDO checkRepeatDO = new PortalRoleDO();
            BeanUtils.copyProperties(portalRoleDO, checkRepeatDO);
            checkRepeatDO.setRoleId(null);
            int record = portalRoleMapper.checkRepeat(checkRepeatDO);
            if (record > 0) {
                throw new BaseException("repeat_check");
            }
        }
        portalRoleDO.setGmtModified(new Date());
        portalRoleDO.setVersion(_portalRoleDO.getVersion() + 1);
        return portalRoleMapper.update(portalRoleDO);
    }

    @Override
    public PortalRoleDTO getRoleObj(Long roleId, String menuClass) throws BaseException {
        if (null == roleId) {
            return null;
        }
        PortalRoleDO portalRoleDO = portalRoleMapper.selectByPrimaryKey(roleId);
        if (null == portalRoleDO || !"0AA".equalsIgnoreCase(portalRoleDO.getRoleState())) {
            throw new BaseException("no.roles.are.available");
        }
        PortalRoleDTO portalRoleDTO = new PortalRoleDTO();
        Long start;
        Long end;
        start = System.currentTimeMillis();
        BeanUtils.copyProperties(portalRoleDO, portalRoleDTO);
        end = System.currentTimeMillis();
        logger.info("====BeanUtils.copyProperties:{}", (end - start));

        PortalTenantDTO portalTenantDTO = portalTenantService.findEntity(portalRoleDTO.getTenantId());
        List<String> menuTypeList = new ArrayList<>();
        if (Objects.nonNull(portalTenantDTO.getMenuTypes())) {
            menuTypeList.addAll(Arrays.asList(portalTenantDTO.getMenuTypes().split(",")));
        }
        // 公共菜单
        menuTypeList.add("C");



//        start = System.currentTimeMillis();
//        portalRoleDTO = ObjectConversion.copy(portalRoleDO, PortalRoleDTO.class);
//        end = System.currentTimeMillis();
//        logger.info("====ObjectConversion.copy:{}", (end - start));
//
//        start = System.currentTimeMillis();
//        ObjectConversion.beanCopierCopy(portalRoleDO, portalRoleDTO);
//        end = System.currentTimeMillis();
//        logger.info("====ObjectConversion.beanCopierCopy:{}", (end - start));

        /**
         * 查询菜单的DO
         */
        List<PortalMenuDTO> rootMenuDTOList = new ArrayList<>();

        Map portalMenuDOQuery = new HashMap();
        portalMenuDOQuery.put("roleId", roleId);
        if (StringUtils.isNotBlank(menuClass)) {
            portalMenuDOQuery.put("menuClass", menuClass);
        }
        // 查询指定菜单类型的菜单（关联租户）
        portalMenuDOQuery.put("menuTypeList", menuTypeList);
//        portalMenuDOQuery.put("menuParentId", 0L);
        List<PortalMenuDO> leafMenuDOList = portalRoleMenuMapper.getPortalMenuListByRoleId(portalMenuDOQuery);
        if (CollectionUtils.isEmpty(leafMenuDOList) && "B".equalsIgnoreCase(menuClass)
                && commonService.getAuthUserId().equals(portalTenantDTO.getUserId())) {
            // 租户管理员，没有菜单权限，赋值同个管理菜单权限：首页、角色、用户
            portalMenuDOQuery.put("tenantId", portalRoleDTO.getTenantId());
            portalMenuDOQuery.put("searchKeyWord", "角色");
            List<PortalMenuDTO> tenantAdminMenuList = portalMenuService.getMenuList(portalMenuDOQuery);
            portalMenuDOQuery.put("searchKeyWord", "首页");
            tenantAdminMenuList.addAll(portalMenuService.getMenuList(portalMenuDOQuery));
            portalMenuDOQuery.put("searchKeyWord", "用户");
            tenantAdminMenuList.addAll(portalMenuService.getMenuList(portalMenuDOQuery));
            leafMenuDOList = ObjectConversion.copy(tenantAdminMenuList, PortalMenuDO.class);
        }
        if (CollectionUtils.isEmpty(leafMenuDOList)) {
            return portalRoleDTO;
        }
        List<PortalMenuDTO> leafMenuDTOList = ObjectConversion.copy(leafMenuDOList, PortalMenuDTO.class);
        Map<Long, PortalMenuDTO> rootMenuDTOListMap = new HashMap<>();
        // 递归生成菜单树状结构
        recursiveMenuDTOList(leafMenuDTOList, rootMenuDTOListMap, portalRoleDO.getTenantId());
        rootMenuDTOList.addAll(rootMenuDTOListMap.values());
        Collections.sort(rootMenuDTOList, new Comparator<PortalMenuDTO>() {
            // 升序
            @Override
            public int compare(PortalMenuDTO o1, PortalMenuDTO o2) {
                if (null == o1.getMenuSort() || null == o2.getMenuSort()) {
                    return 0;
                }
                // 正序
                return o1.getMenuSort().compareTo(o2.getMenuSort());
            }
        });

        portalRoleDTO.setMenuDTOList(rootMenuDTOList);


//        if (null != rootMenuDOList && !rootMenuDOList.isEmpty()) {
//            List<PortalMenuDTO> rootMenuDTOList = ObjectConversion.copy(rootMenuDOList, PortalMenuDTO.class);
//            getMenuListByParentMenuIdRecursive(rootMenuDTOList, roleId, Boolean.TRUE);
//            portalRoleDTO.setMenuDTOList(rootMenuDTOList);
//        }
//        else {
//            portalRoleDTO.setMenuDTOList(new ArrayList<>());
//        }
        return portalRoleDTO;
    }

    private void recursiveMenuDTOList(List<PortalMenuDTO> leafMenuDTOList, Map<Long, PortalMenuDTO> rootMenuDTOListMap, Long tenantId) throws BaseException {
        List<PortalMenuDTO> filterRootMenuDTOListTemp;
        filterRootMenuDTOListTemp = leafMenuDTOList.stream().filter(menuDTO-> menuDTO.getMenuParentId().equals(0L)).collect(toList());
        if (CollectionUtils.isNotEmpty(filterRootMenuDTOListTemp)) {
            for (PortalMenuDTO portalMenuDTO : filterRootMenuDTOListTemp) {
                rootMenuDTOListMap.put(portalMenuDTO.getMenuId(), portalMenuDTO);
            }
        }
        leafMenuDTOList.removeAll(filterRootMenuDTOListTemp);
        if (CollectionUtils.isEmpty(leafMenuDTOList)) {
            return;
        }
        Map<Long, List<PortalMenuDTO>> leafMenuDTOGroup = leafMenuDTOList.stream().collect(Collectors.groupingBy(t -> t.getMenuParentId()));
        Map qryMenuParamMap = new HashMap();
        qryMenuParamMap.put("isRecursive", false);
        qryMenuParamMap.put("tenantId", tenantId);
        qryMenuParamMap.put("menuIdList", leafMenuDTOGroup.keySet());
        List<PortalMenuDTO> leafParentOneMenuDTOList = portalMenuService.getMenuList(qryMenuParamMap);
        for (PortalMenuDTO portalMenuDTO : leafParentOneMenuDTOList) {
            portalMenuDTO.setMenuDTOList(leafMenuDTOGroup.get(portalMenuDTO.getMenuId()));
        }
        filterRootMenuDTOListTemp = leafParentOneMenuDTOList.stream().filter(menuDTO-> menuDTO.getMenuParentId().equals(0L)).collect(toList());
        if (CollectionUtils.isNotEmpty(filterRootMenuDTOListTemp)) {
            for (PortalMenuDTO portalMenuDTO : filterRootMenuDTOListTemp) {
                rootMenuDTOListMap.put(portalMenuDTO.getMenuId(), portalMenuDTO);
            }
        }
        leafParentOneMenuDTOList.removeAll(filterRootMenuDTOListTemp);
        if (CollectionUtils.isNotEmpty(leafParentOneMenuDTOList)) {
            // 递归塞值
            recursiveMenuDTOList(leafParentOneMenuDTOList, rootMenuDTOListMap, tenantId);
        }
    }

    @Override
    public List<Long> getRoleMenuIdList(Long roleId, String menuClass) {
        List<Long> menuIdList = new ArrayList<>();
        /**
         * 查询菜单的DO
         */
        Map portalMenuDOQuery = new HashMap();
        portalMenuDOQuery.put("roleId", roleId);
        portalMenuDOQuery.put("menuClass", menuClass);
        List<PortalMenuDO> rootMenuDOList = portalRoleMenuMapper.getPortalMenuListByRoleId(portalMenuDOQuery);
        if (CollectionUtils.isNotEmpty(rootMenuDOList)) {
            menuIdList = rootMenuDOList.stream().map(PortalMenuDO::getMenuId).collect(toList());

            portalMenuDOQuery = new HashMap();
            portalMenuDOQuery.put("menuParentIdList", menuIdList);
            portalMenuDOQuery.put("menuClass", menuClass);
            List<Long> haveSonMenuForMenuIdList = portalRoleMenuMapper.getHaveSonMenuForMenuId(portalMenuDOQuery);
            // 去重
            haveSonMenuForMenuIdList = haveSonMenuForMenuIdList.stream().distinct().collect(Collectors.toList());
            menuIdList.removeAll(haveSonMenuForMenuIdList);
        }

        return menuIdList;
    }

    @Override
    public PortalRoleDTO getMenuListByMenuParentId(Long roleId, Long menuParentId, String menuClass) {
        PortalRoleDO portalRoleDO = portalRoleMapper.selectByPrimaryKey(roleId);
        PortalRoleDTO portalRoleDTO = new PortalRoleDTO();
        BeanUtils.copyProperties(portalRoleDO, portalRoleDTO);
        /**
         * 查询菜单的DO
         */
        Map portalMenuDOQuery = new HashMap();
        portalMenuDOQuery.put("roleId", roleId);
        portalMenuDOQuery.put("menuParentId", menuParentId);
        portalMenuDOQuery.put("menuClass", menuClass);
        List<PortalMenuDO> menuDOList = portalRoleMenuMapper.getPortalMenuListByRoleId(portalMenuDOQuery);
        if (CollectionUtils.isNotEmpty(menuDOList)) {
            List<PortalMenuDTO> rootMenuDTOList = ObjectConversion.copy(menuDOList, PortalMenuDTO.class);
            getMenuListByParentMenuIdRecursive(rootMenuDTOList, roleId, Boolean.FALSE);
            portalRoleDTO.setMenuDTOList(rootMenuDTOList);
        }
        else {
            portalRoleDTO.setMenuDTOList(new ArrayList<>());
        }

        return portalRoleDTO;
    }

    /***
     * 只查一层菜单，不递归
     * @param menuDTOList
     * @param roleId 角色Id
     * @return
     */
    public List<PortalMenuDTO> getMenuListByParentMenuIdRecursive(List<PortalMenuDTO> menuDTOList, Long roleId) {
        return getMenuListByParentMenuIdRecursive(menuDTOList, roleId, Boolean.FALSE);
    }

    /***
     * 递归获取子菜单
     * @param menuDTOList
     * @param roleId
     * @param isRecursive
     * @return
     */
    public List<PortalMenuDTO> getMenuListByParentMenuIdRecursive(List<PortalMenuDTO> menuDTOList, Long roleId, Boolean isRecursive) {
        for (PortalMenuDTO menuDTO : menuDTOList) {
            Map qryMenuMap = new HashMap();
            qryMenuMap.put("roleId", roleId);
            qryMenuMap.put("menuParentId", menuDTO.getMenuId());
            List<PortalMenuDO> portalMenuDOList = portalRoleMenuMapper.getPortalMenuListByRoleId(qryMenuMap);
            if (CollectionUtils.isNotEmpty(portalMenuDOList)) {
                List<PortalMenuDTO> portalMenuDTOList = ObjectConversion.copy(portalMenuDOList, PortalMenuDTO.class);
                if (Boolean.TRUE.equals(isRecursive.booleanValue())) {
                    getMenuListByParentMenuIdRecursive(portalMenuDTOList, roleId);
                }
                menuDTO.setMenuDTOList(portalMenuDTOList);
            }
            else {
                menuDTO.setMenuDTOList(new ArrayList<>());
            }
        }
        return menuDTOList;
    }

    @Override
    public PageInfo<PortalRoleDTO> getList(Map roleQueryMap) throws BaseException  {
        // 排除掉的角色
        List<Long> excludeRoleIdList;
        if (roleQueryMap.get("excludeRoleIdList") != null) {
            excludeRoleIdList = (List<Long>) roleQueryMap.get("excludeRoleIdList");
        }
        else {
            excludeRoleIdList = new ArrayList<>();
        }
        // 当前租户的超级管理员
        Long tenantId = MapUtils.getLong(roleQueryMap, "tenantId");
        PortalTenantDTO portalTenantDTO = portalTenantService.findEntity(tenantId);
        Long tenantSuperAdminUserId = portalTenantDTO != null ? portalTenantDTO.getUserId() : null;
        if (null != tenantSuperAdminUserId) {
            PortalUserDTO portalUserDTO = portalUserService.findPortalUserById(tenantSuperAdminUserId);
            if (null != portalUserDTO && portalUserDTO.getRoleId() != null) {
                if (!excludeRoleIdList.contains(portalUserDTO.getRoleId().intValue())) {
                    excludeRoleIdList.add(portalUserDTO.getRoleId());
                    roleQueryMap.put("excludeRoleIdList", excludeRoleIdList);
                }
            }
        }
        List<PortalRoleDTO> portalRoleDTOList = getRoleList(roleQueryMap);
        Integer totalRecord = portalRoleMapper.getPortalRoleCount(roleQueryMap);
        Integer pageSize = MapUtils.getIntValue(roleQueryMap, "pageSize");
        Integer currentPage = MapUtils.getIntValue(roleQueryMap, "currentPage");
        PageInfo<PortalRoleDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(portalRoleDTOList);
        return pageInfo;
    }

    @Override
    public List<PortalRoleDTO> getRoleList(Map roleQueryMap) {
        List<PortalRoleDO> listDO = portalRoleMapper.getPortalRoleList(roleQueryMap);
        List<PortalRoleDTO> portalRoleDTOList = ObjectConversion.copy(listDO, PortalRoleDTO.class);
        return portalRoleDTOList;
    }

    @Override
    public int addRoleMenu(PortalRoleMenuDTO portalRoleMenuDTO) {
        logger.info("===addEntity:{}", JSON.toJSONString(portalRoleMenuDTO));
        if (null != portalRoleMenuDTO.getMenuId()) {
            PortalRoleMenuDO portalRoleMenuDO = new PortalRoleMenuDO();
            BeanUtils.copyProperties(portalRoleMenuDTO, portalRoleMenuDO);
            portalRoleMenuDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
            portalRoleMenuDO.setVersion(0L);
            portalRoleMenuDO.setState("0AA");
            portalRoleMenuDO.setRoleMenuId(sequenceService.getSequenceId("PORTAL_ROLE_MENU.ROLE_MENU_ID_SEQ"));
            return portalRoleMenuMapper.add(portalRoleMenuDO);
        }
        List<Long> menuIdList = portalRoleMenuDTO.getMenuIdList();
        // 去重
        List<Long> menuIdListDistinct = menuIdList.stream().distinct().collect(toList());

        // 算出需要添加的菜单
        List<Long> addMenuList;
        // 算出需要删除的菜单
        List<Long> reduceMenuList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(portalRoleMenuDTO.getOldMenuIdList())) {
            List<Long> oldMenuIdList = portalRoleMenuDTO.getOldMenuIdList();
            List<Long> oldMenuIdListDistinct = oldMenuIdList.stream().distinct().collect(toList());
            // 取差集
            addMenuList = menuIdListDistinct.stream().filter(item -> (!oldMenuIdListDistinct.contains(item) && item.longValue() != 0l)).collect(toList());
            reduceMenuList = oldMenuIdListDistinct.stream().filter(item -> (!menuIdListDistinct.contains(item) && item.longValue() != 0l)).collect(toList());
        }
        else {
            addMenuList = menuIdListDistinct.stream().filter(item -> item.longValue() != 0l).collect(toList());
        }

        int record;
        PortalRoleMenuDO portalRoleMenuDO;
        if (CollectionUtils.isNotEmpty(addMenuList)) {
            List<PortalRoleMenuDO> portalRoleMenuDOList = new ArrayList<>();
            Long roleMenuId;
            for (Long menuId : addMenuList) {
                portalRoleMenuDO = new PortalRoleMenuDO();
                portalRoleMenuDO.setRoleId(portalRoleMenuDTO.getRoleId());
                portalRoleMenuDO.setMenuId(menuId);
                if (portalRoleMenuMapper.checkRepeat(portalRoleMenuDO) > 0) {
                    logger.info("===========角色添加了重复的菜单:{}", JSON.toJSONString(portalRoleMenuDO));
                    continue;
                }
                roleMenuId = sequenceService.getSequenceId("PORTAL_ROLE_MENU.ROLE_MENU_ID_SEQ");
                portalRoleMenuDO.setRoleMenuId(roleMenuId);
                portalRoleMenuDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
                portalRoleMenuDO.setVersion(0L);
                portalRoleMenuDO.setState("0AA");
                portalRoleMenuDOList.add(portalRoleMenuDO);
            }
            if (CollectionUtils.isNotEmpty(portalRoleMenuDOList)) {
                record = portalRoleMenuMapper.batchAddMenuForRole(portalRoleMenuDOList);
                return record;
            }
        }
        if (CollectionUtils.isNotEmpty(reduceMenuList)) {
            for (Long menuId : reduceMenuList) {
                portalRoleMenuDO = new PortalRoleMenuDO();
                portalRoleMenuDO.setRoleId(portalRoleMenuDTO.getRoleId());
                portalRoleMenuDO.setMenuId(menuId);
                portalRoleMenuDO.setGmtModified(ACDateUtils.getInstance().getCurrentDate());
                record = portalRoleMenuMapper.deleteRoleMenu(portalRoleMenuDO);
                logger.info("========菜单移除结果：{}", record);
            }
        }

        return 0;
    }

    @Override
    public int deleteRoleMenu(PortalRoleMenuDTO portalRoleMenuDTO) {
        logger.info("deleteEntity:{}", JSON.toJSONString(portalRoleMenuDTO));
        PortalRoleMenuDO portalRoleMenuDO = new PortalRoleMenuDO();
        portalRoleMenuDO.setRoleId(portalRoleMenuDTO.getRoleId());
        portalRoleMenuDO.setMenuId(portalRoleMenuDTO.getMenuId());
        portalRoleMenuDO.setGmtModified(ACDateUtils.getInstance().getCurrentDate());
        return portalRoleMenuMapper.deleteRoleMenu(portalRoleMenuDO);
    }

    @Override
    public PortalRoleDTO findEntityByName(Map paramMap) throws BaseException {
        List<PortalRoleDO> list = portalRoleMapper.getPortalRoleList(paramMap);
        if (CollectionUtils.isEmpty(list)) {
            throw new BaseException("select.roleName.not_exist", MapUtils.getString(paramMap, "roleName"));
        }
        if (list.size() > 1) {
            ThreadI18NMessage threadI18NMessage;
            String i18nMessage;
            threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
            i18nMessage = threadI18NMessage.getMessage("select.role.no_the_only");
            logger.error("=======ERROR=={}, {}", i18nMessage, paramMap);
            throw new BaseException("select.role.no_the_only", MapUtils.getString(paramMap, "roleName"));
        }
        PortalRoleDTO portalRoleDTO = new PortalRoleDTO();
        BeanUtils.copyProperties(list.get(0), portalRoleDTO);
        return portalRoleDTO;
    }
}
