package Earth.Utils;

import com.jayway.jsonpath.JsonPath;
import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class TTFDataManager {
    public static Map<String,String> TTF = new HashMap<String,String>();
    public static String Error_ID = "C202603291889472342424324234";

    public static String jsonText;

    public static Map<String,String> jsonGlobalMap;


    //静态代码初始化，初始化所有用例数据=----JSONPath的做法
    static{
        jsonText = "{"+"name\"}";//这里是具体是JSON字符串，不细写了
        TTF.put("name",jsonText);
        InputStream is = TTFDataManager.class.getClassLoader().getResourceAsStream("ttf.json");

        //com.jayway.jsonpaht.Jsonpath的做法
        try {
            jsonText = IOUtils.toString(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static<T> T get(String path){
        return JsonPath.read(jsonText,path);
    }

    public static void getJsonOut(){
        String merchantNo = TTFDataManager.get("$.preData.merchantNo");
        String orderNo = TTFDataManager.get("$.preData.orderNo");
        int expectCode = TTFDataManager.get("$.preData.expectCode");
        System.out.println("merchantNo:"+merchantNo);
    }

}
