package Earth.API.OKHttp;

import Earth.API.GlobalDefined;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class OkHttpLoginTest {
    public static final OkHttpClient client = new OkHttpClient();
    @Test
    public void okHttpFirstMsh(){
        HashMap<String,Object> sm1 = new HashMap<>();
        HashMap<String,Object> sm2 = new HashMap<>();

        sm2.put("idError", GlobalDefined.globalErrorInfo.getId_error());
        sm2.put("numJrnoNo",GlobalDefined.globalErrorInfo.getNum_jrn_no());
        sm2.put("dataAcc",GlobalDefined.globalErrorInfo.getDate_acc());
        sm2.put("appCode",GlobalDefined.globalErrorInfo.getApp_code());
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
        String jsono1="报文格式";
        String url ="http://locahost:8080/login";
        final okhttp3.MediaType JSON_TYPE = okhttp3.MediaType.parse("application/json; charset=utf-8");
        //RequestOKHttpUtil.postJson(url,JSON_TYPE,headers_req);
        RequestBody body = RequestBody.create(JSON_TYPE, jsono1);
        //2.构造Builder
        Request.Builder builder = new Request.Builder()
                .url(url)
                .post(body);

        //加载请求头
        if(headers_req!=null&&!headers_req.isEmpty()){
            for(Map.Entry<String,Object> entry : headers_req.entrySet()){
                builder.addHeader(entry.getKey(),entry.getValue().toString());
            }
        }
        //3.发送+接收
        try(okhttp3.Response response = client.newCall(builder.build()).execute()){
            System.out.println("状态码: "+response.code());
            System.out.println("返回："+response.body().string());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
