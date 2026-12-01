package Earth.API.OKHttp;

import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

import java.io.IOException;
import java.util.Map;

public class RequestOKHttpUtil {
    public static final OkHttpClient client = new OkHttpClient();

    static final okhttp3.MediaType JSON_TYPE = okhttp3.MediaType.parse("application/json; charset=utf-8");
    //OKhttp必须要传要求的requestBody格式而不能是字符串，所以下面封装告诉后端发的是json格式，编码是utf-8,后端看到这个知道怎么解析数据


    public static String postJson(String url, String jsonBody, Map<String,String> headsMap){
        RequestBody body  = RequestBody.create(JSON_TYPE, jsonBody);
        //直接把map转化成headers,一次性放入
        Headers headers = Headers.of(headsMap);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .headers(headers)
                .build();
        try
            (okhttp3.Response response = client.newCall(request).execute()){
                return response.body() !=null ? response.body().string() : "";

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    public static ResponseResult postResponse(String url,String jsonBody,Map<String,String> headers){
        RequestBody body  = RequestBody.create(JSON_TYPE, jsonBody);
        Headers requestHeaders = Headers.of(headers);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .headers(requestHeaders)
                .build();
        try(okhttp3.Response response = client.newCall(request).execute()){
            String bodyStr = response.body().string();
            return new ResponseResult(bodyStr);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
