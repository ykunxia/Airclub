package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.domain.SyExamApplyDO;
import com.airclub.mapper.SyExamApplyMapper;
import com.airclub.model.*;
import com.airclub.result.obj.PageInfo;
import com.airclub.service.PortalTenantConfigService;
import com.airclub.service.SequenceService;
import com.airclub.service.SyExamApplyService;
import com.airclub.service.SyExamConfigService;
import com.airclub.util.ACDateUtils;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("syExamApplyService")

public class SyExamApplyServiceImpl implements SyExamApplyService {
    private Logger logger = LoggerFactory.getLogger(SyExamApplyServiceImpl.class);

    @Autowired
    public SyExamApplyMapper syExamApplyMapper;

    @Autowired
    public SyExamApplyService syExamApplyService;

    @Autowired
    SequenceService sequenceService;

    @Autowired
    PortalTenantConfigService portalTenantConfigService;

    @Autowired
    SyExamConfigService syExamConfigService;

    @Override
    public SyExamApplyDTO addEntity(SyExamApplyDTO syExamApplyDTO) throws BaseException {
        logger.info("addEntity");
        SyExamApplyDO syExamApplyDO = new SyExamApplyDO();
        BeanUtils.copyProperties(syExamApplyDTO, syExamApplyDO);
//        Integer record = syExamApplyMapper.checkRepeat(syExamApplyDO);
//        if (record > 0) {
//            throw new BaseException("repeat.check.fail");
//        }

        SyExamConfigDTO syExamConfigDTO = new SyExamConfigDTO();
        Map map = new HashMap();
        map.put("tenantId",syExamApplyDTO.getTenantId());
        syExamConfigDTO = syExamConfigService.findEntity(syExamApplyDTO.getExamId());

        Map examMap = new HashMap();
        examMap.put("examId",syExamConfigDTO.getExamId());
        examMap.put("tenantId",syExamApplyDTO.getTenantId());
        List<SyExamApplyDTO> syExamApplyDTOList = syExamApplyService.getEntityList(examMap);
        if (syExamApplyDTOList.size() + 1 > syExamConfigDTO.getExamPeoplesLimit()) {
            throw new BaseException("select.exam.max", String.valueOf(0));
        }

        syExamApplyDO = new SyExamApplyDO();
        BeanUtils.copyProperties(syExamApplyDTO, syExamApplyDO);
        if (StringUtils.isNotEmpty(syExamApplyDTO.getBirthAte())) {
            syExamApplyDO.setBirthAte(ACDateUtils.getInstance().string2Date(syExamApplyDTO.getBirthAte(), ACDateUtils.PATTERN_DATE));
        }
        Long applyId = sequenceService.getSequenceId("SY_EXAM_APPLY.APPLY_ID_SEQ");
        syExamApplyDO.setApplyId(applyId);
        syExamApplyDO.setGmtCreated(ACDateUtils.getInstance().getCurrentDate());
        syExamApplyDO.setVersion(0L);
        syExamApplyDO.setExamId(syExamConfigDTO.getExamId());
        // syExamApplyDO.setInternalFlag("Y");
        syExamApplyDO.setApplyState("0AA");
        Integer record = syExamApplyMapper.add(syExamApplyDO);
        if (null == record || record <= 0) {
            return null;
        }


        BeanUtils.copyProperties(syExamApplyDO, syExamApplyDTO);
        return syExamApplyDTO;
    }

    @Override
    public boolean deleteEntity(Long applyId) throws BaseException {
        logger.info("deleteEntity");
        SyExamApplyDO syExamApplyDO = new SyExamApplyDO();
        syExamApplyDO.setApplyId(applyId);
        syExamApplyDO = syExamApplyMapper.findEntity(syExamApplyDO);
        if (null == syExamApplyDO) {
            throw new BaseException("not.found");
        }
        return syExamApplyMapper.delEntity(applyId) == 1 ? true : false;
    }

    @Override
    public Integer updateEntity(SyExamApplyDTO syExamApplyDTO) throws BaseException {
        logger.info("updateEntity");
        SyExamApplyDO syExamApplyDO = new SyExamApplyDO();
        if (null == findEntity(syExamApplyDTO.getApplyId())) {
            throw new BaseException("not.found");
        }
        BeanUtils.copyProperties(syExamApplyDTO, syExamApplyDO);
//        syExamApplyDO = new SyExamApplyDO();
        if (StringUtils.isNotEmpty(syExamApplyDTO.getBirthAte())) {
            syExamApplyDO.setBirthAte(ACDateUtils.getInstance().string2Date(syExamApplyDTO.getBirthAte(), ACDateUtils.PATTERN_DATE));
        }
//        if (StringUtils.isNotEmpty(syExamApplyDO.getContactNbr()) & StringUtils.isNotEmpty(syExamApplyDO.getExamCourse())) {
//            Map map = new HashMap();
//            map.put("tenantId", syExamApplyDO.getTenantId());
//            map.put("examContactNbr", syExamApplyDO.getContactNbr());
//            map.put("examCourse", syExamApplyDO.getExamCourse());
//            List<SyExamApplyDO> doList = syExamApplyMapper.findSyExamApplyList(map);
//            if (CollectionUtils.isNotEmpty(doList)) {
//                List filterList = doList.stream().filter(obj -> obj.getApplyId().longValue() != syExamApplyDO.getApplyId().longValue()).collect(Collectors.toList());
//                if (CollectionUtils.isNotEmpty(filterList)) {
//                    throw new BaseException("same.name.validate.fail", syExamApplyDO.getExamPersonName());
//                }
//            }
//        }
        return syExamApplyMapper.update(syExamApplyDO);
    }

    @Override
    public SyExamApplyDTO findEntity(Long applyId) throws BaseException {
        logger.info("findEntity");
        SyExamApplyDO syExamApplyDO = new SyExamApplyDO();
        syExamApplyDO.setApplyId(applyId);
        syExamApplyDO = syExamApplyMapper.findEntity(syExamApplyDO);
        if (null == syExamApplyDO) {
            return null;
        }
        SyExamApplyDTO syExamApplyDTO = new SyExamApplyDTO();
        BeanUtils.copyProperties(syExamApplyDO, syExamApplyDTO);
        syExamApplyDTO.setBirthAte(ACDateUtils.getInstance().date2String(syExamApplyDO.getBirthAte(), ACDateUtils.PATTERN_DATE));
        syExamApplyDTO.setExamDate(ACDateUtils.getInstance().date2String(syExamApplyDO.getExamDate(), ACDateUtils.PATTERN_DATE));
        return syExamApplyDTO;
    }

    @Override
    public List<SyExamApplyDTO> getEntityList(Map map) throws BaseException {
        List<SyExamApplyDTO> dtoList = new ArrayList<>();
        List<SyExamApplyDO> doList = syExamApplyMapper.findSyExamApplyList(map);

        Map tenantMap = new HashMap();
        tenantMap.put("tenantId", map.get("tenantId"));
        //获取不包含此配置的其他配置
//        tenantMap.put("excludeParamCode",MapUtils.getString(map,"excludeParamCode"));
        List<PortalTenantConfigDTO> portalTenantConfigDTOList = portalTenantConfigService.getEntityList(tenantMap);

        if (CollectionUtils.isNotEmpty(doList)) {
            SyExamApplyDTO syExamApplyDTO;
                for (SyExamApplyDO syExamApplyDO : doList) {
                    syExamApplyDTO = new SyExamApplyDTO();
                    BeanUtils.copyProperties(syExamApplyDO, syExamApplyDTO);
                    syExamApplyDTO.setBirthAte(ACDateUtils.getInstance().date2String(syExamApplyDO.getBirthAte(), ACDateUtils.PATTERN_DATE));
                    syExamApplyDTO.setExamDate(ACDateUtils.getInstance().date2String(syExamApplyDO.getExamDate(), ACDateUtils.PATTERN_DATE));

                List<Map> compressFileList = new ArrayList<>();
                for (PortalTenantConfigDTO portalTenantConfigDTO : portalTenantConfigDTOList) {
                    Map compressFileMap = new HashMap();
                    if(("ADMISSION_TICKET_NOTICE").equals(MapUtils.getString(map,"excludeParamCode"))) {
                        if (("ALI_PAY_QR_CODE").equals(portalTenantConfigDTO.getParamCode()) || ("WECHAT_PAY_QR_CODE").equals(portalTenantConfigDTO.getParamCode())) {
                            compressFileMap.put("paramValue", portalTenantConfigDTO.getParamValue());
                            compressFileMap.put("paramCode", portalTenantConfigDTO.getParamCode());
                            compressFileList.add(compressFileMap);
                        }
                    }
                    if (("APPLY_CHARGE_PERSON_WECHAT_QR_CODE").equals(portalTenantConfigDTO.getParamCode())) {
                        syExamApplyDTO.setApplyChargePersonWechat(portalTenantConfigDTO.getParamValue());
                    }

//                    if (("CODE_PAY_QR_CODE").equals(portalTenantConfigDTO.getParamCode())) {
//                        compressFileMap.put("paramDescribe", "收款二维码");
//                    }
//                    if (("ADMISSION_TICKET_NOTICE").equals(portalTenantConfigDTO.getParamCode())) {
//                        compressFileMap.put("paramDescribe", "准考证需知");
//                    }
//                    if (("ALI_PAY_QR_CODE").equals(portalTenantConfigDTO.getParamCode())) {
//                        compressFileMap.put("paramDescribe", "支付宝收款二维码");
//                    }
//                    if (("WECHAT_PAY_QR_CODE").equals(portalTenantConfigDTO.getParamCode())) {
//                        compressFileMap.put("paramDescribe", "微信收款二维码");
//                    }
//                    if (("CHARGE_DESCRIPTION").equals(portalTenantConfigDTO.getParamCode())) {
//                        compressFileMap.put("paramDescribe", "收费描述");
//                    }
//                    if (("APPLY_CHARGE_PERSON_WECHAT_QR_CODE").equals(portalTenantConfigDTO.getParamCode())) {
//                        compressFileMap.put("paramDescribe", "报名负责人微信二维码");
//                    }
//                    if (("CONTACT_WEB_URL").equals(portalTenantConfigDTO.getParamCode())) {
//                        compressFileMap.put("paramDescribe", "联系我们WEB访问网址");
//                    }

                }
                syExamApplyDTO.setCompressFileList(compressFileList);
                dtoList.add(syExamApplyDTO);
            }

    }

        return dtoList;
    }

    @Override
    public PageInfo<SyExamApplyDTO> findEntityList(Map map) throws BaseException {
        logger.info("findEntityList");
        List<SyExamApplyDTO> dtoList = getEntityList(map);
        Integer totalRecord = syExamApplyMapper.findCount(map);
        Integer pageSize = MapUtils.getIntValue(map, "pageSize");
        Integer currentPage = MapUtils.getIntValue(map, "currentPage");
        PageInfo<SyExamApplyDTO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(dtoList);
        return pageInfo;
    }
}
