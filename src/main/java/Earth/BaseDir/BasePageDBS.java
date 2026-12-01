package Earth.BaseDir;

import Earth.Utils.EnvConfigDBS;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Map;

public class BasePageDBS {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String region;

    protected Map<String, Map<String, By>> regionElementMap;
    public BasePageDBS(WebDriver driver){
        this.driver = driver;
        this.region = EnvConfigDBS.getInstance().getRegion();
        System.out.println("Basepage构造，准备调用子类initElementMap");
        this.regionElementMap = initElemetMap();
        System.out.println("拿到页面元素MAP: "+regionElementMap);
    }

    //由子类实现：初始化各个region对应的元素-父类接口，子类实现
    private Map<String, Map<String, By>> initElemetMap() {
        throw new RuntimeException("子类必须实现initElementMap");
    }

    //根据元素key获取当前region 对应的定位器
    protected By getLocator(String elementKey) {
        Map<String,By> elementMap = regionElementMap.get(region);
        if(elementMap == null){
            throw new RuntimeException("当前region[ "+region+" ]没有配置元素列表");
        }
        By by = elementMap.get(elementKey);
        if(by == null){
            throw new RuntimeException("region[ "+region+" ]找不到元素key: "+elementKey);
        }
        return by;
    }

    //公共的封装方法
    public WebElement getElment(String elementKey){
        return driver.findElement(getLocator(elementKey));
    }

    public void click(String elementKey){
        getElment(elementKey).click();
    }
    public void input(String elementKey,String text){
        getElment(elementKey).sendKeys(text);
    }

    public String getText(String elementKey){
        return getElment(elementKey).getText();
    }


}
