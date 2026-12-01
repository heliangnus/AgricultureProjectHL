package Earth.API;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InterFaceEarthAPI {
    String taskId;
    String procId;
    String idCase;
    String assigneeId;
    String captchaId;
    String captachaCode;

    String uid;


    //获取验证码
    public Response verfiCode(){
        String verifiedURL ="http://xc-earth.earth.test.abc:89/login/captcha/generate?captchaId=111";
        Response response = RestAssured.given().header("Content-Type","application/json")
                .when().get(verifiedURL).then().extract().response();
        System.out.println(response.getBody().asString());
        return response;
    }

    //用户登录操作获取jwt
    public Response loginEarth(String uid,String captachaId,String captchaCode){
        String loginUrl = "http://xc-earth.earth.test.abc:89/login/local";
        String json = "{data:userID+%s)";
        String json_str = String.format(json,uid);
        HashMap<String,Object> headers_req = new HashMap<>();
        headers_req.put("Content-Type","application/json");
        headers_req.put("uid",uid);
        Response response = RestAssured.given().headers(headers_req).body(json_str).post(loginUrl)
                .then().extract().response();
        response.getHeaders();
        //获取所有的请求头
        Map<String,String> allReqHeaders;
        String owt = response.getHeader("Content-Type");
        String jwt_ = response.getHeader("jwt");
        String uid_ = response.getHeader("uid");
        List<Header> responseHeaders = response.getHeaders().asList();
        for(Header h : responseHeaders){
            String name = h.getName();
            String value = h.getValue();
        }

        //获取指定名称的所有值
        List<String> cookies = response.getHeaders().getValues("Set-Cookie");
        String firstCookie = cookies.get(0);
        for(String cookie : cookies){
            System.out.println(cookie);
        }


        String cookie_need = firstCookie.split(";")[0].split("=")[1];
        String cookie_put = firstCookie.split(";")[0];
        System.out.println(cookie_need+"--"+cookie_put);


        return response;



    }


    public Response reStartCase(){
        String url = "http://xc-earth.earth.test.abc:89/restart";
        String sql = "{  \"data\" :{\n" +
                "            \"idError\" :\"%s\",\n" +
                "            \"taskId\" : \"0\"\n" +
                "       }\n" +
                "    }";

        String uid = "111111111";
        String jwt = "";
        String sql_restart = String.format(sql,GlobalDefined.globalErrorInfo.getId_error());
        for(Map.Entry<String,String> entry : GlobalDefined.tokenMap.entrySet()){
            if(entry.getKey().equals(uid)){
                String uu = entry.getKey();
                jwt = entry.getValue();
                System.out.println("============uu: "+uu+"===jwt: "+jwt);
            }
        }
        HashMap<String,Object> headers_req = new HashMap<>();
        headers_req.put("Content-Type","application/json");
        headers_req.put("uid",uid);
        headers_req.put("jwt",jwt);
        Response response = RestAssured.given().headers(headers_req).body(sql_restart).post(url)
                .then().extract().response();
        return response;

    }


public Response handleCase(String taskId){
        HashMap<String,Object> sm1 = new HashMap<>();
        HashMap<String,Object> sm2 = new HashMap<>();

        sm2.put("idError",GlobalDefined.globalErrorInfo.getId_error());
        sm2.put("numJrnoNo",GlobalDefined.globalErrorInfo.getNum_jrn_no());
        sm2.put("dataAcc",GlobalDefined.globalErrorInfo.getDate_acc());
        sm2.put("appCode",GlobalDefined.globalErrorInfo.getApp_code());
        sm2.put("taskId",taskId);
        sm2.put("taskName","受理");
        ArrayList<Object> list = new ArrayList<>();
        list.add(sm2);
        sm1.put("data",list);
        String uid = "111111111";
        String jwt = "";
        for(Map.Entry<String,String> entry : GlobalDefined.tokenMap.entrySet()){
            if(entry.getKey().equals(uid)){
                String uu = entry.getKey();
                jwt = entry.getValue();
                System.out.println("============uu: "+uu+"===jwt: "+jwt);
            }
        }
        HashMap<String,Object> headers_req = new HashMap<>();
        headers_req.put("jwt",jwt);
        headers_req.put("uid",uid);


        Response response = RestAssured.given().header("Content-Type","application/json")
                .headers(headers_req).body(sm1).when().post("http://localhost:89/accept")
                .then().log().all().extract().response();

        String response_STR = response.getBody().asString();

        return response;
}

    public Response adjustCaseStrategy() {
        HashMap<String,Object> sm1 = new HashMap<>();
        HashMap<String,Object> sm2 = new HashMap<>();

        sm2.put("idError",GlobalDefined.globalErrorInfo.getId_error());
        sm2.put("numJrnoNo",GlobalDefined.globalErrorInfo.getNum_jrn_no());
        sm2.put("dataAcc",GlobalDefined.globalErrorInfo.getDate_acc());
        sm2.put("appCode",GlobalDefined.globalErrorInfo.getApp_code());
        sm2.put("taskId",taskId);
        sm2.put("taskName","编写方案");

        String uid = "111111111";
        String jwt = "";
        for(Map.Entry<String,String> entry : GlobalDefined.tokenMap.entrySet()){
            if(entry.getKey().equals(uid)){
                String uu = entry.getKey();
                jwt = entry.getValue();
                System.out.println("============uu: "+uu+"===jwt: "+jwt);
            }
        }
        HashMap<String,Object> headers_req = new HashMap<>();
        headers_req.put("jwt",jwt);
        headers_req.put("uid",uid);

        Response response = RestAssured.given().header("Content-Type","application/json")
                .headers(headers_req).body(sm1).when().post("http://localhost:89/save")
                .then().log().all().extract().response();

        String response_STR = response.getBody().asString();

        return response;
    }

    public Response submitStrategy(String procId, String taskId) {
        String json_str = "related request";
        String sql_make = String.format(json_str,GlobalDefined.globalErrorInfo.getId_error(),
                GlobalDefined.globalErrorInfo.getProc_id(),GlobalDefined.globalErrorInfo.getApp_code());

        String uid = "111111111";
        String jwt = "";
        for(Map.Entry<String,String> entry : GlobalDefined.tokenMap.entrySet()){
            if(entry.getKey().equals(uid)){
                String uu = entry.getKey();
                jwt = entry.getValue();
                System.out.println("============uu: "+uu+"===jwt: "+jwt);
            }
        }
        HashMap<String,Object> headers_req = new HashMap<>();
        headers_req.put("jwt",jwt);
        headers_req.put("uid",uid);

        Response response = RestAssured.given().header("Content-Type","application/json")
                .headers(headers_req).body(sql_make).log().all()
                .when().post("http://localhost:89/save")
                .then().log().all().extract().response();

        String response_STR = response.getBody().asString();

        return response;

    }

    public Response Audit_First(String taskId, String procId) {
        HashMap<String,Object> sm1 = new HashMap<>();
        HashMap<String,Object> sm2 = new HashMap<>();
        sm2.put("taskType","audit");
        sm2.put("idError",GlobalDefined.globalErrorInfo.getId_error());
        HashMap<String,Object> sm3 = new HashMap<>();
        sm3.put("idError",GlobalDefined.globalErrorInfo.getId_error());
        sm3.put("numJrnNo",GlobalDefined.globalErrorInfo.getNum_jrn_no());
        sm3.put("dataAcc",GlobalDefined.globalErrorInfo.getDate_acc());
        sm3.put("appCode",GlobalDefined.globalErrorInfo.getApp_code());
        sm3.put("taskName","运管部扎口初审");
        sm3.put("taskKey","oper_check");
        sm3.put("taskId",taskId);
        sm3.put("procId",procId);
        sm2.put("taskData",sm3);
        sm1.put("data",sm2);

        String uid = "111111111";
        String jwt = "";
        for(Map.Entry<String,String> entry : GlobalDefined.tokenMap.entrySet()){
            if(entry.getKey().equals(uid)){
                String uu = entry.getKey();
                jwt = entry.getValue();
                System.out.println("============uu: "+uu+"===jwt: "+jwt);
            }
        }
        HashMap<String,Object> headers_req = new HashMap<>();
        headers_req.put("jwt",jwt);
        headers_req.put("uid",uid);

        Response response = RestAssured.given().header("Content-Type","application/json")
                .headers(headers_req).body(headers_req).log().all()
                .when().post("http://localhost:89/commit")
                .then().log().all().extract().response();

        String response_STR = response.getBody().asString();

        return response;

    }

    public Response preWriteScript(String taskId, String procId, String idCase) {
        HashMap<String,Object> sm1 = new HashMap<>();
        HashMap<String,Object> sm2 = new HashMap<>();
        sm2.put("idError",GlobalDefined.globalErrorInfo.getId_error());
        sm2.put("idCase",idCase);
        sm2.put("taskId",taskId);
        sm2.put("procId",procId);
        sm2.put("appCodeSrc","SDC201212_0141");
        sm2.put("taskKey","Activity_client");
        sm1.put("data",sm2);

        String uid = "111111111";
        String jwt = "";
        for(Map.Entry<String,String> entry : GlobalDefined.tokenMap.entrySet()){
            if(entry.getKey().equals(uid)){
                String uu = entry.getKey();
                jwt = entry.getValue();
                System.out.println("============uu: "+uu+"===jwt: "+jwt);
            }
        }
        HashMap<String,Object> headers_req = new HashMap<>();
        headers_req.put("jwt",jwt);
        headers_req.put("uid",uid);

        Response response = RestAssured.given().header("Content-Type","application/json")
                .headers(headers_req).body(headers_req).log().all()
                .when().post("http://localhost:89/acceptTask")
                .then().log().all().extract().response();
        return response;
    }


    public Response writeScript(String idCase) {
        String json_exe = "相关的报文";
        String json_exe_exe = "\"idCase\":\""+idCase+"\"," +
                "\"taskId\": \""+taskId+"\","+
                "\"procId\":\""+procId+"\",";


        String uid = "111111111";
        String jwt = "";
        for(Map.Entry<String,String> entry : GlobalDefined.tokenMap.entrySet()){
            if(entry.getKey().equals(uid)){
                String uu = entry.getKey();
                jwt = entry.getValue();
                System.out.println("============uu: "+uu+"===jwt: "+jwt);
            }
        }
        HashMap<String,Object> headers_req = new HashMap<>();
        headers_req.put("jwt",jwt);
        headers_req.put("uid",uid);

        Response response = RestAssured.given().header("Content-Type","application/json")
                .headers(headers_req).body(json_exe).log().all()
                .when().post("http://localhost:89/saveAdjSql")
                .then().log().all().extract().response();
        return response;

    }



}