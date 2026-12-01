package Earth.Pages;

import Earth.BaseDir.BasePageDBS;
import Earth.Utils.ElementMapBuilderDBS;
import io.appium.java_client.internal.ElementMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class HomePageDBS extends BasePageDBS {
    public HomePageDBS(WebDriver driver){
        super(driver);
    }

    protected Map<String, Map<String, By>> initElementMap(){
        return new ElementMapBuilderDBS().region("HK")
                .add("menuTab",By.xpath("//div]@hk-menu-tab"))
                .add("profileIcon",By.xpath("//a[@id='hk-profile']"))
                .add("logoutBtn",By.xpath("//div[@id='hk-logout']"))
                .region("SG")
                .add("menuTab",By.xpath("//div]@id='sg-menu-tab"))
                .add("profileIcon",By.xpath("//a[@id='sg-profile']"))
                .add("logoutBtn",By.xpath("//div[@id='sg-logout']"))
                .build();

    }

    //首页业务方法
    public void openProfile(){
        click("profileIcon");
    }

    public void logout(){
        click("logoutBtn");
    }
}
