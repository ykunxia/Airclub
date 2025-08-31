package com.airclub.mapper.test;

import com.airclub.util.ExtConvertUtils;
import com.alibaba.fastjson.JSON;
import com.airclub.result.obj.PageInfo;
import com.airclub.domain.TestUserDO;
import com.airclub.mapper.TestUserMapper;
import com.airclub.mapper.main.Application;
import com.airclub.model.TestUserQueryDO;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = Application.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TestUserMapperTestPG {
    static Logger logger = LoggerFactory.getLogger(TestUserMapperTestPG.class);

    /***
     * 日期形式字符串数据解析
     */
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Autowired
    TestUserMapper testUserMapper;

    @Before
    public void bebore(){
        logger.info("===============before===========");
    }
    @After
    public void after(){
        logger.info("===============after===========");
    }

    @BeforeClass
    public static void beforeClass(){
        logger.info("===============beforeClass===========");
    }

    @AfterClass
    public static void afterClass(){
        logger.info("===============afterClass===========");
    }

    @Ignore
    public void ignore(){
        logger.info("===============ignore===========");
    }

    /***
     * 根据主键查询，返回单条数据对象
     */
    @Test
    public void getObjTest(){
        TestUserQueryDO testUserQueryDO = new TestUserQueryDO();
        testUserQueryDO.setUserId(1L);
        TestUserDO testUserDO = testUserMapper.getObj(testUserQueryDO);
        logger.info("=====testUserDO:{}", JSON.toJSONString(testUserDO));
    }

    /***
     * 新增数据
     */
    @Test
    public void insertTest(){
        TestUserDO testUserDO = new TestUserDO();
        testUserDO.setUserName("iwhalecloud");
        testUserDO.setVersion(121L);
        Long rows = testUserMapper.add(testUserDO);
        if(rows != null){
            if(rows > 0){
                logger.info("==insert==1=userId:{}, rows:{}", testUserDO.getUserId(), rows);
            }else{
                logger.info("==insert==2=影响行数为:{}", rows);
            }
        }else {
            logger.info("==insert==fail=>testUserDO:{}", JSON.toJSONString(testUserDO));
        }
    }

    /***
     * 删除数据
     */
    @Test
    public void deleteTest(){
        TestUserDO testUserDO = new TestUserDO();
        testUserDO.setUserId(45L);
        testUserDO.setUserName("liminzhi90");
        Long rows = testUserMapper.delete(testUserDO);
        if(rows != null){
            if(rows > 0){
                logger.info("==delete==1=userId:{}, rows:{}", testUserDO.getUserId(), rows);
            }else{
                logger.info("==delete==2=影响行数为:{}", rows);
            }
        }else {
            logger.info("==delete===fail=>testUserDO:{}", JSON.toJSONString(testUserDO));
        }
    }

    /***
     * 更新数据
     */
    @Test
    public void updateTest(){
        TestUserDO testUserDO = new TestUserDO();
        testUserDO.setUserId(6L);
        testUserDO.setUserName("liminzhi90-21");
        Long rows = testUserMapper.update(testUserDO);
        if(rows != null){
            if(rows > 0){
                logger.info("==update==1=userId:{}, rows:{}", testUserDO.getUserId(), rows);
            }else{
                logger.info("==update==2=影响行数为:{}", rows);
            }
        }else {
            logger.info("==update===fail=>testUserDO:{}", JSON.toJSONString(testUserDO));
        }
    }

    @Test
    public void getListTest() throws ParseException {
        //查询条件
        TestUserQueryDO testUserQueryDO = new TestUserQueryDO();

        Date queryStartTime;
        Date queryEndTimeStr;
        queryStartTime = sdf.parse("2019-08-01 12:43:36");
        queryEndTimeStr = sdf.parse("2019-08-03 10:22:56");

        //根据时间段查询
        testUserQueryDO.setQueryStartTime(queryStartTime);
        testUserQueryDO.setQueryEndTime(queryEndTimeStr);

        Map map = ExtConvertUtils.transDto2Map(testUserQueryDO);

        List<TestUserDO> userDOList = testUserMapper.getTestUserList(map);
        logger.info("=====userDOList.size:{}", userDOList.size());
        logger.info("=====userDOList:{}", JSON.toJSONString(userDOList));
    }

    /***
     * 根据用户标识查询
     * @throws ParseException
     */
    @Test
    public void getListByUserIdTest() {
        //查询条件
        TestUserQueryDO testUserQueryDO = new TestUserQueryDO();
        testUserQueryDO.setUserId(1L);
        Map map = ExtConvertUtils.transDto2Map(testUserQueryDO);
        List<TestUserDO> userDOList = testUserMapper.getTestUserList(map);
        assertEquals(1, userDOList.size());
    }

    /***
     * 根据用户名查询，指定查询的表
     * @throws ParseException
     */
    @Test
    public void getListByUserNameAndTableTest() {

        int pageSize = 1;
        int currentPage = 1;
        TestUserQueryDO testUserQueryDO = new TestUserQueryDO();
//        testUserQueryDO.setUserName("liminzhi");
        testUserQueryDO.setTableName("test_user");
        testUserQueryDO.setCurrentPage(currentPage);
        testUserQueryDO.setPageSize(pageSize);
        Map map = ExtConvertUtils.transDto2Map(testUserQueryDO);
        logger.info("=====map:{}", map);
        List<TestUserDO> userDOList = testUserMapper.getTestUserList(map);
        logger.info("=====userDOList.size:{}", userDOList.size());
        logger.info("=====userDOList:{}", JSON.toJSONString(userDOList));
        int totalRecord = testUserMapper.getTestUserCount(map);
        PageInfo<TestUserDO> pageInfo = PageInfo.newPageInfo(pageSize, currentPage, totalRecord);
        pageInfo.setDataList(userDOList);

        System.out.println();
        logger.info("=====pageInfo:{}", JSON.toJSONString(pageInfo));
        System.out.println();
//        assertThat(userDOList.size(), is(3));
    }
    /***
     * 根据时间区间查询
     * @throws ParseException
     */
    @Test
    public void getListByTimeIntervalTest() throws ParseException {
        //查询条件
        TestUserQueryDO testUserQueryDO = new TestUserQueryDO();

        Date queryStartTime;
        Date queryEndTimeStr;
        queryStartTime = sdf.parse("2019-08-01 12:43:36");
        queryEndTimeStr = sdf.parse("2019-08-04 10:25:56");

        //根据时间段查询
        testUserQueryDO.setQueryStartTime(queryStartTime);
        testUserQueryDO.setQueryEndTime(queryEndTimeStr);
        Map map = ExtConvertUtils.transDto2Map(testUserQueryDO);
        List<TestUserDO> userDOList = testUserMapper.getTestUserList(map);
        logger.info("=====userDOList.size:{}", userDOList.size());
        logger.info("=====userDOList:{}", JSON.toJSONString(userDOList));
        assertThat(userDOList.size(), is(2));
    }


}
