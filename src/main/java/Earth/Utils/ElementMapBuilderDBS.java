package Earth.Utils;

import org.openqa.selenium.By;

import java.util.HashMap;
import java.util.Map;

public class ElementMapBuilderDBS {
    private final Map<String, Map<String, By>> regionElementMap = new HashMap<>();
    private Map<String,By> currentRegionMap;
    //切换到下一个region
    public ElementMapBuilderDBS region(String regionName){
        currentRegionMap = new HashMap<>();
        regionElementMap.put(regionName, currentRegionMap);
        return this;
    }
    //添加当前region下的元素
    public ElementMapBuilderDBS add(String elementName, By by){
        if(currentRegionMap == null){
            throw new RuntimeException("请先调用.region再add元素");
        }
        currentRegionMap.put(elementName, by);
        return this;
    }

    //构造完成，返回给page基类使用
    public Map<String,Map<String,By>> build(){
        return regionElementMap;
    }

}
