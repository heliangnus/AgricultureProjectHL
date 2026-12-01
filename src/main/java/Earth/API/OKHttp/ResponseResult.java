package Earth.API.OKHttp;

import com.jayway.jsonpath.JsonPath;
import org.testng.Assert;

public class ResponseResult {
    private final String body;

    public ResponseResult(String body) {
        this.body = body; //每次访问返回的时候已经初始化了body对象.
    }


    //JsonPath取值
    public <T> T path(String jsonPath){
        return JsonPath.read(this.body, "$."+jsonPath);
    }

    public ResponseResult assertThat(String path,Object exptected){
        Object actual = path(path);
        Assert.assertEquals(exptected,actual,path+"不相等");
        return this;
    }


    public ResponseResult asstNotNull(String path){
        Object actual = path(path);
        Assert.assertNotNull(actual,"not null");
        return this;
    }

    public ResponseResult contains(String path,String keyword){
        String actual = path(path);
        Assert.assertTrue(actual.contains(keyword),"断言失败"+path+"不包含"+keyword);
        return this;
    }


    public String getBody() {
        return body;
    }


}
