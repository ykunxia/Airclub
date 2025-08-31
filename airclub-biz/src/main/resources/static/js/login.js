var data_url = "http://localhost:8085/biz";
function login() {
    console.log("请求准备发送");
    var jsonData = {
        "userCode":$("input[name='userCode']").val(),
        "userPwd":$("input[name='userPwd']").val()
    }

    console.log("jsonData-GET", jsonData);
    $.ajax({
        type : "GET",
        url : data_url + "/user/login",
        data: jsonData,
        success: function (data, status) {
            //请求成功后的回调函数有两个参数
            console.log("success", "data:",data, "status", status);
            var result = eval(data);
            if (result.code == 200) {
                alert("登录成功");
            }
            else {
                alert("登录失败：" + result.code)
            }
        },
        error: function (data, status) {
            console.log("error", "data:",data, "status", status);
            alert("error")
        }
    });


    console.log("jsonData-POST", JSON.stringify(jsonData));
    $.ajax({
        contentType: 'application/json',
        type:'POST',
        url : data_url + "/user/login",
        cache:false,
        dataType:'json',
        data : JSON.stringify(jsonData),
        success : function(data, status) {
            console.log("data", data, "status", status)
            var result = eval(data);
            if (result.code == 200) {
                alert("登录成功");
            }
            else {
                alert("登录失败：" + result.code)
            }
        },
        error : function(fail_return) {
            console.log("fail_return", fail_return)
            alert("error")
        }
    });

}
