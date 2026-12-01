package Earth.Utils;

import com.alibaba.fastjson.JSON;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public class TTFMangerFastJson {

    public static Map<String,Object>  jsonGlobalMap;



    //fastjson的做法,static静态加载
    static{
        InputStream is = TTFMangerFastJson.class.getClassLoader().getResourceAsStream("global.json");
        try {
            jsonGlobalMap = JSON.parseObject(is,Map.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static Map<String,Object> getNode(String key){
        return (Map<String,Object>)jsonGlobalMap.get(key);
    }


    public static void getNodeOut(){
        Map<String,Object> preData = TTFMangerFastJson.getNode("preData");
        String merchantNo = preData.get("merchantNo").toString();
        String beforeCreateNo = preData.get("beforeCreateNo").toString();
    }






}
