package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.PortalMessageBoardDO;
import com.airclub.mapper.PortalMessageBoardMapper;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.PortalMessageBoardService;
import com.airclub.service.PortalMessageRemindService;
import com.airclub.service.SequenceService;
import com.airclub.service.SyDailyService;
import com.airclub.util.ACDateUtils;
import com.airclub.util.ConstantUtils;
import com.airclub.util.ObjectConversion;
import com.alibaba.fastjson.JSON;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Author LiuXinrong
 * @Date 2022/3/20 18:00
 * @Version 1.0
 */

@Service("portalMessageBoardService")
public class PortalMessageBoardServiceImpl implements PortalMessageBoardService {
    private Logger logger = LoggerFactory.getLogger(PortalMessageBoardServiceImpl.class);

    @Autowired
    private PortalMessageBoardMapper portalMessageBoardMapper;

    @Autowired
    SequenceService sequenceService;

    @Autowired
    private PortalMessageRemindService portalMessageRemindService;
    @Autowired
    PortalMessageBoardService portalMessageBoardService;

    @Autowired
    private SyDailyService syDailyService;

    @Override
    public PortalMessageBoardDTO addEntity(PortalMessageBoardDTO portalMessageBoardDTO) throws BaseException {
        logger.info("===addEntity:{}", JSON.toJSONString(portalMessageBoardDTO));
        PortalMessageBoardDO portalMessageBoardDO = new PortalMessageBoardDO();
        BeanUtils.copyProperties(portalMessageBoardDTO, portalMessageBoardDO);
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
        PortalUserDTO loginUserDTO;
        if (null != object && object instanceof PortalUserDTO) {
            loginUserDTO = (PortalUserDTO) object;
            portalMessageBoardDO.setUserId(loginUserDTO.getUserId());
        }
        else {
            throw new BaseException("login.info.get.fail");
        }
        if (null != portalMessageBoardDO.getParentMessageId()) {
            PortalMessageBoardDTO parentObj = findEntity(portalMessageBoardDO.getParentMessageId());
            if (null != parentObj) {
                portalMessageBoardDO.setMessageFkId(parentObj.getMessageFkId());
            }
        }
        portalMessageBoardDO.setGmtCreated(ACDateUtils.getInstance().getFrontSecond(ConstantUtils.REPEAT_RECORD_TIME_INTERVAL));
        Integer record = portalMessageBoardMapper.checkRepeat(portalMessageBoardDO);
        portalMessageBoardDO.setGmtModified(null);
        if (record > 0) {
            throw new BaseException("repeat.check.fail");
        }
        Long messageId = sequenceService.getSequenceId("PORTAL_MESSAGE_BOARD.MESSAGE_ID_SEQ");
        portalMessageBoardDO.setMessageId(messageId);
        portalMessageBoardDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        portalMessageBoardDO.setMessageState("0AA");
        portalMessageBoardDO.setVersion(0L);
        record = portalMessageBoardMapper.add(portalMessageBoardDO);
        if (null == record || record <= 0) {
            return null;
        }
        BeanUtils.copyProperties(portalMessageBoardDO, portalMessageBoardDTO);
        //添加日报留言提醒
        if (("D").equals(portalMessageBoardDTO.getMessageFkType())) {
            PortalMessageRemindDTO portalMessageRemindDTO = new PortalMessageRemindDTO();
            portalMessageRemindDTO.setMessageFkType("D");
            portalMessageRemindDTO.setMessageFkId(portalMessageBoardDTO.getMessageId());
            portalMessageRemindDTO.setMessageFlag("0");
            SyDailyDTO syDailyDTO = syDailyService.findEntity(portalMessageBoardDTO.getMessageFkId());
            if (null == syDailyDTO) {
                throw new BaseException("find.daily.fail");
            }
            portalMessageRemindDTO.setMessageToUserId(syDailyDTO.getUserId());
            portalMessageRemindDTO.setTenantId(portalMessageBoardDTO.getTenantId());
            portalMessageRemindDTO = portalMessageRemindService.addEntity(portalMessageRemindDTO);
            if (null == portalMessageRemindDTO) {
                throw new BaseException("add.message.remind.fail");
            }
        }
        return portalMessageBoardDTO;
    }

    @Override
    public boolean deleteEntity(Long messageId) throws BaseException {
        logger.info("===deleteEntity:{}", JSON.toJSONString(messageId));
        // 有子评论的不让删除
//		Map qryMap = new HashMap();
//		qryMap.put("parentDiscussId", discussId);
//		List<SyHarvestDiscussDTO> syHarvestDiscussDTOList = findList(qryMap);
//		if (CollectionUtils.isNotEmpty(syHarvestDiscussDTOList)) {
//			throw new BaseException("delete.fail.link.data");
//		}
        PortalMessageBoardDO portalMessageBoardDO = new PortalMessageBoardDO();
        portalMessageBoardDO.setMessageId(messageId);
        portalMessageBoardDO = portalMessageBoardMapper.findEntity(portalMessageBoardDO);
        if (null == portalMessageBoardDO) {
            throw new BaseException("not.found");
        }
        return portalMessageBoardMapper.delEntity(messageId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(PortalMessageBoardDTO portalMessageBoardDTO) throws BaseException {
        logger.info("===updateEntity:{}", JSON.toJSONString(portalMessageBoardDTO));
        PortalMessageBoardDO portalMessageBoardDO = new PortalMessageBoardDO();
        BeanUtils.copyProperties(portalMessageBoardDTO, portalMessageBoardDO);
        return portalMessageBoardMapper.update(portalMessageBoardDO);
    }

    @Override
    public PortalMessageBoardDTO findEntity(Long messageId) throws BaseException {
        logger.info("findEntity");
        PortalMessageBoardDO portalMessageBoardDO = new PortalMessageBoardDO();
        portalMessageBoardDO.setMessageId(messageId);
        portalMessageBoardDO = portalMessageBoardMapper.findEntity(portalMessageBoardDO);
        if (null == portalMessageBoardDO) {
            return null;
        }
        PortalMessageBoardDTO portalMessageBoardDTO = new PortalMessageBoardDTO();
        BeanUtils.copyProperties(portalMessageBoardDO, portalMessageBoardDTO);
        return portalMessageBoardDTO;
    }

    @Override
    public List<PortalMessageBoardDTO> findList(Map map) throws BaseException {
        List<PortalMessageBoardDTO> dtoList = new ArrayList<>();
        List<PortalMessageBoardDO> doList = portalMessageBoardMapper.findMessageBoardList(map);
        if (CollectionUtils.isNotEmpty(doList)) {
            dtoList = ObjectConversion.copy(doList, PortalMessageBoardDTO.class);
        }
        return dtoList;
    }

    @Override
    public PageInfo<PortalMessageBoardDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<PortalMessageBoardDTO> dtoList = findList(map);
        List<Long> parentMessageIdList = dtoList.stream().map(item -> item.getMessageId()).distinct().collect(Collectors.toList());
        Map parentMessageIdMap = new HashMap();
        parentMessageIdMap.put("parentMessageIdList", parentMessageIdList);
        List<PortalMessageBoardDTO> messageSonList = findList(parentMessageIdMap);
        if (CollectionUtils.isNotEmpty(dtoList)) {
            for (PortalMessageBoardDTO dto : dtoList) {
                List<PortalMessageBoardDTO> messageEntityMessageList = new ArrayList<>();
                messageEntityMessageList = messageSonList.stream().filter(obj -> obj.getParentMessageId().equals(dto.getMessageId()) && ("D").equals(obj.getMessageFkType())).collect(Collectors.toList());
                dto.setMessageNum(Long.valueOf(messageEntityMessageList.size()));
            }
        }

        Integer totalRecord = portalMessageBoardMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<PortalMessageBoardDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }
}
