package com.airclub.model;

import javax.persistence.Transient;
import java.util.Date;
import java.util.List;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/20 11:05
 * @Description
 */

public class CrStaffDTO {

    /**
     * 员工标识
     */
    private Long staffId;

    /***
     * 学生在Excel中的位置
     */
    private String excelRowIndex;
    /**
     * 员工姓名
     */
    private String staffName;
    /**
     * 性别
     */
    private String staffSex;
    /**
     * 电话
     */
    private String staffTel;
    /**
     * 排序
     */
    private Float staffSort;
    /**
     * 状态0AA有效 0XX无效
     */
    private String staffState;
    /**
     * 所属租户
     */
    private Long tenantId;
    /**
     * 入职时间
     */
    private Date gmtCreated;
    /**
     * 更新时间
     */
    private Date gmtModified;

    /**
     * 更新次数
     */
    private Long version;
    /**
     * 出生年月
     */
    private String staffBirthday;
    /**
     * 民族
     */
    private String nationality;
    /**
     * 身高（cm）
     */
    private Long height;
    /**
     * 政治面貌
     */
    private String politicsStatus;
    /**
     * 英文能力
     * N：无
     * 4：英文四级
     * 5：专业四级
     * 6：英文六级
     * 9：专业八级
     */
    private String englishLevel;
    /**
     * 籍贯
     */
    private String nativePlace;
    /**
     * 地址
     */
    private String address;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 电子照片
     */
    private String electronicPhotos;
    /**
     * 绩点
     */
    private Long gradePoint;
    /**
     * 学历
     */
    @Transient
    private String education;
    /**
     * 专业
     */
    @Transient
    private String professionalName;
    /**
     * 学院（取租户名称）
     */
    private String tenantName;
    /**
     * 个人荣誉
     */
    private String personalHonor;
    /**
     * 学院评价
     */
    private String collegeEvaluation;
    /**
     * 拓展字段
     */
    private List<CrStaffExtDTO> crStaffExtDTOList;
    /**
     * 是否修改扩展字段
     */
    @Transient
    private String ext;

    @Transient
    private Long roleId;

    @Transient
    private String englishLevelName;

    @Transient
    private String className;

    @Transient
    private String collectionStaff;

    @Transient
    private String inviteStaff;

    /**
     *综合能力
     * @return
     */
    private Long comprehensiveAbility;
    /**
     * 班级编号
     */
    private Long classId;
    /**
     * 综合绩点
     */
    private Long comprehensivePoint;
    /**
     * 毕业院校
     */
    private String graduateInstitutions;

    /**
     * 积分总数
     */
    private Long pointTotalValue;

    public Long getPointTotalValue() {
        return pointTotalValue;
    }

    public void setPointTotalValue(Long pointTotalValue) {
        this.pointTotalValue = pointTotalValue;
    }

    public String getGraduateInstitutions() {
        return graduateInstitutions;
    }

    public void setGraduateInstitutions(String graduateInstitutions) {
        this.graduateInstitutions = graduateInstitutions;
    }

    public String getExcelRowIndex() {
        return excelRowIndex;
    }

    public void setExcelRowIndex(String excelRowIndex) {
        this.excelRowIndex = excelRowIndex;
    }

    public Long getClassId() {
        return classId;
    }

    public void setClassId(Long classId) {
        this.classId = classId;
    }

    public Long getComprehensivePoint() {
        return comprehensivePoint;
    }

    public void setComprehensivePoint(Long comprehensivePoint) {
        this.comprehensivePoint = comprehensivePoint;
    }

    public Long getComprehensiveAbility() {
        return comprehensiveAbility;
    }

    public void setComprehensiveAbility(Long comprehensiveAbility) {
        this.comprehensiveAbility = comprehensiveAbility;
    }


    public String getInviteStaff() {
        return inviteStaff;
    }

    public void setInviteStaff(String inviteStaff) {
        this.inviteStaff = inviteStaff;
    }

    public String getCollectionStaff() {
        return collectionStaff;
    }

    public void setCollectionStaff(String collectionStaff) {
        this.collectionStaff = collectionStaff;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Float getStaffSort() {
        return staffSort;
    }

    public void setStaffSort(Float staffSort) {
        this.staffSort = staffSort;
    }

    public String getEnglishLevelName() {
        return englishLevelName;
    }

    public void setEnglishLevelName(String englishLevelName) {
        this.englishLevelName = englishLevelName;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public String getExt() {
        return ext;
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public List<CrStaffExtDTO> getCrStaffExtDTOList() {
        return crStaffExtDTOList;
    }

    public void setCrStaffExtDTOList(List<CrStaffExtDTO> crStaffExtDTOList) {
        this.crStaffExtDTOList = crStaffExtDTOList;
    }

    public String getPersonalHonor() {
        return personalHonor;
    }

    public void setPersonalHonor(String personalHonor) {
        this.personalHonor = personalHonor;
    }

    public String getCollegeEvaluation() {
        return collegeEvaluation;
    }

    public void setCollegeEvaluation(String collegeEvaluation) {
        this.collegeEvaluation = collegeEvaluation;
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getStaffSex() {
        return staffSex;
    }

    public void setStaffSex(String staffSex) {
        this.staffSex = staffSex;
    }

    public String getStaffTel() {
        return staffTel;
    }

    public void setStaffTel(String staffTel) {
        this.staffTel = staffTel;
    }

    public String getStaffState() {
        return staffState;
    }

    public void setStaffState(String staffState) {
        this.staffState = staffState;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

    public Date getGmtCreated() {
        return gmtCreated;
    }

    public void setGmtCreated(Date gmtCreated) {
        this.gmtCreated = gmtCreated;
    }

    public Date getGmtModified() {
        return gmtModified;
    }

    public void setGmtModified(Date gmtModified) {
        this.gmtModified = gmtModified;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public String getStaffBirthday() {
        return staffBirthday;
    }

    public void setStaffBirthday(String staffBirthday) {
        this.staffBirthday = staffBirthday;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public Long getHeight() {
        return height;
    }

    public void setHeight(Long height) {
        this.height = height;
    }

    public String getPoliticsStatus() {
        return politicsStatus;
    }

    public void setPoliticsStatus(String politicsStatus) {
        this.politicsStatus = politicsStatus;
    }

    public String getEnglishLevel() {
        return englishLevel;
    }

    public void setEnglishLevel(String englishLevel) {
        this.englishLevel = englishLevel;
    }

    public String getNativePlace() {
        return nativePlace;
    }

    public void setNativePlace(String nativePlace) {
        this.nativePlace = nativePlace;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getElectronicPhotos() {
        return electronicPhotos;
    }

    public void setElectronicPhotos(String electronicPhotos) {
        this.electronicPhotos = electronicPhotos;
    }

    public Long getGradePoint() {
        return gradePoint;
    }

    public void setGradePoint(Long gradePoint) {
        this.gradePoint = gradePoint;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getProfessionalName() {
        return professionalName;
    }

    public void setProfessionalName(String professionalName) {
        this.professionalName = professionalName;
    }

    public String getTenantName() {
        return tenantName;
    }

    public void setTenantName(String tenantName) {
        this.tenantName = tenantName;
    }
}
