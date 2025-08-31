### 环境变量
```
-Dspring.profiles.active=test
-Dserver.port=2341
-Detc_home=/Users/liminzhi/IdeaProjects/template-project/etc
-Dlogging.config=/Users/liminzhi/IdeaProjects/template-project/etc/logback.xml
```

## 项目结构
```
template-project
---etc 配置文件&日志
---airclub-biz 业务层
---airclub-core 框架层
---airclub-mapper 持久层（数据库操作层）
---airclub-service-intf 接口层
---airclub-util 工具类层
```

### 测试

```
最基础接口测试：-GET请求
http://127.0.0.1:8085/biz/demo/hello?param=23
http://template-project.airclub.xin/biz/demo/hello?param=23
--------------------------------------------------------
向Redis里写数据接口测试：-POST请求
http://127.0.0.1:8085/biz/demo/setRedis?key=email&keyValue=li.minzhi90@iwhalecloud.com
--------------------------------------------------------
从Redis里读数据接口测试-GET请求
http://127.0.0.1:8085/biz/demo/getRedis?key=email
--------------------------------------------------------
从Postgresql数据库中读数据测试-GET请求
http://127.0.0.1:8085/biz/demo/getUser?userId=1
--------------------------------------------------------
查询用户详情-GET请求
http://127.0.0.1:8085/biz/demo/getUser?userId=3
--------------------------------------------------------
查询用户列表-POST请求
POST:http://127.0.0.1:8085/biz/demo/getUserList
Postman
Body->raw->JSON(application/json)
{"pageSize":10,"currentPage":1,"userName":"liminzhi"}
--------------------------------------------------------
上传图片（等比例压缩）-POST请求
http://127.0.0.1:8085/biz/image/uploadServlet
Postman
Headers->key:Content-Type,value:application/x-www-form-urlencoded
Body->form data->key:file,value:选择文件
--------------------------------------------------------
接口国际化-GET请求
http://127.0.0.1:8085/biz/demo/getI18N?code=weclome
http://127.0.0.1:8085/biz/demo/getI18N?code=weclome&lang=zh_CN
http://127.0.0.1:8085/biz/demo/getI18N?code=weclome&lang=en_US
http://127.0.0.1:8085/biz/demo/getI18N?code=paramMessage
http://template-project.airclub.xin/biz/demo/getI18N?code=weclome&lang=zh_CN
--------------------------------------------------------
获取随机数据列表
http://127.0.0.1:8085/biz/demo/getRandomList?code=weclome
http://template-project.airclub.xin/biz/demo/getRandomList?code=weclome
------------------------------------------------------
自定义转换器接收数据-GEt请求
http://127.0.0.1:8085/biz/demo/receiveTestUser?testUserDTO=2-张三-18-j0wlc@sohu.com
------------------------------------------------------
参数后台验证-POST请求
http://127.0.0.1:8085/biz/demo/validate
Postman
Body->raw->JSON(application/json)
{"date":"2019-12-10","id":23,"doubleValue":21213.2,"integer":23,"range":2323232,"email":"akdfladj","size":236565}
---------------------------------------------------------
用户注册-GET请求
http://127.0.0.1:8085/biz/register?userCode=lmz5&userPwd=bbb&userName=ccc&userNbr=13211112222&userEmail=aaa@121.com
用户登录-GET请求
http://127.0.0.1:8085/biz/login?userCode=lmz&userPwd=bbb
http://template-project.airclub.xin/biz/login?userCode=lmz&userPwd=bbb
用户登出-GET请求
http://127.0.0.1:8085/biz/logout
http://template-project.airclub.xin/biz/logout

```
