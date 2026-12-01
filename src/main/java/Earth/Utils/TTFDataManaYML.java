package Earth.Utils;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;

/**
 * Yaml yaml = new Yaml();
 * HashMap<String,Object> smap = yaml.load(is);
 * HashMap<String,Object> gmap = smap.get("inputData");
 * String token = gmap.get("token");
 *
 *
 *
 * 2. FastJson:
 * HashMap<String,Object> smap = Json.parseObjecdt(is,Map.class);
 * gmap = smap.get("preData");
 * String name = gmap.get("name");
 *
 *
 * 3.JsonPath
 * String jsonStr = IOutils.toString(is,UTF-8);
 * public static T<T> get(String path){
 *       return JsonPath.read(jsonStr,path);
 *
 * }
 *
 * //使用：
 * String name = TFM.get("$preData.name");
 *
 *
 *
 *
 */
public class TTFDataManaYML {
    public static Map<String,Object> ymlGlobalMap;

    static{
        InputStream is = TTFDataManaYML.class.getClassLoader().getResourceAsStream("ymlGlobalMap.yml");
        if(is != null){
            throw new RuntimeException("找不打yml配置文件");
        }


        //yml做法-解析yml为Map org.yaml.snakeyaml.Yaml;
        Yaml yaml = new Yaml();
        //解析YML自动转为嵌套的map
        ymlGlobalMap = yaml.load(is);
    }

    //取二级节点-定义
    public static Map<String,Object> getYmlGlobalMap(String key){
        return (Map<String,Object>)ymlGlobalMap.get(key);
    }

    public static void getMapOut(){
        Map<String,Object> smap = getYmlGlobalMap("preData");
        String beforeCreateOrderNo = smap.get("beforeCreateOrderNo").toString();
        long merchNo = (long) smap.get("merchantNo");
        System.out.println("beforedsdf"+beforeCreateOrderNo);
    }


}
