package com.airclub.service;

import com.airclub.model.*;

import java.util.List;
import java.util.Map;

public interface GeneratePDFService {

    /***
     * 我的日报导出
     * @param syDailyDTOList
     * @return
     */
    String generalDaily(List<SyDailyDTO> syDailyDTOList, String qryStartTime);

    /***
     * 日报查询导出
     * @param syDailyDTOList
     * @return
     */
    String generalDailyQuery(List<SyDailyDTO> syDailyDTOList, String qryStartTime);

    /***
     * 我的收获导出
     * @param syHarvestDTOList
     * @return
     */
    String generalHarvest(List<SyHarvestDTO> syHarvestDTOList, String qryStartTime);

    /***
     * 收获查询导出
     * @param syHarvestDTOList
     * @return
     */
    String generalHarvestQuery(List<SyHarvestDTO> syHarvestDTOList, String qryStartTime);

    /***
     * 收获圈导出
     * @param syHarvestDTOList
     * @return
     */
    String generalHarvestCircle(List<SyHarvestDTO> syHarvestDTOList, String qryStartTime);

    /***
     * 提升计划导出
     * @param syPromotionPlanDTOList
     * @return
     */
    String generalPromotionPlan(List<SyPromotionPlanDTO> syPromotionPlanDTOList, String qryStartTime);

    /***
     * 提升计划查询导出
     * @param syPromotionPlanDTOList
     * @return
     */
    String generalPromotionPlanQuery(List<SyPromotionPlanDTO> syPromotionPlanDTOList, String qryStartTime);

    /***
     * 个人简历
     * @param crStaffDTO
     * @return
     */
    String generalStudentMyInterView(CrStaffDTO crStaffDTO);

    /***
     * 准考证
     * @param syExamApplyDTO
     * @return
     */
    String generalExamTicket(SyExamApplyDTO syExamApplyDTO);

    /***
     * 网络报名
     * @param portalInfoCollectionDTOList
     * @return
     */
    String generalStudentInfo(List<PortalInfoCollectionDTO> portalInfoCollectionDTOList, Long tenantId);

}
