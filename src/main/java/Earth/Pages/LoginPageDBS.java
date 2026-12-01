package Earth.Pages;

import Earth.BaseDir.BasePage;
import Earth.BaseDir.BasePageDBS;
import Earth.Utils.ElementMapBuilderDBS;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

public class LoginPageDBS extends BasePageDBS {
    public LoginPageDBS(WebDriver driver) {
        super(driver);
        //父类接口，子类对象，页面对象初始化父类的时候会调用自已的initElementMap
    }

    protected Map<String, Map<String, By>> initElemetMap(){
        Map<String, Map<String, By>> allRegionElements = new HashMap<String, Map<String, By>>();
        //==========HK元素集合===================
        Map<String,By> hkElements = new HashMap<>();
        hkElements.put("usernameInput", By.id("hk_username"));
        hkElements.put("passwordInput", By.id("hk_password"));
        hkElements.put("loginBtn", By.id("hk_login"));
        allRegionElements.put("hk", hkElements);
        //==========SG元素集合=====================
        Map<String,By> sgElementsMap = new HashMap<>();
        sgElementsMap.put("usernameInput", By.id("sg_username"));
        sgElementsMap.put("passwordInput", By.id("sg_password"));
        sgElementsMap.put("loginBtn", By.id("sg_login"));
        allRegionElements.put("sg", sgElementsMap);
        return allRegionElements;

    }

    protected Map<String, Map<String, By>> initRegionElementMap(){
        return new ElementMapBuilderDBS()
                .region("HK")
                .add("usernameInput",By.id("hk_username"))
                .add("passwordInput",By.id("hk_password"))
                .add("loginBtn",By.id("hk_login"))
                .region("SG")
                .add("usernameInput",By.id("sg_username"))
                .add("passwordInput",By.id("sg_password"))
                .add("loginBtn",By.id("sg_login")).build();

    }

    public void login_dbs(String user,String pwd){
        input("usernameInput",user);
        input("passwordInput",pwd);
        click("hk_login");

    }

    /**
     * mvn clean test --% -Dtest=com.runner.CucumberRunner -Dregion=HK -Dcucumber.filter.tags="@smoke"
     * 涉及到region还是通过-Dtest参数传递和System.getProperties()方式获取好些，可以拿到该区域一套对应的参数
     * 然后再根据@smoke or @regression 来运行特定的场景
     * -step,page类都是不区分region,初始化自已的页面元素即可.
     * -basePage通过region来指向真正的页面元素.
     *
     * mvn clean test '-DsuiteXmlFile=src/test/resources/smoke.xml'
     * CICD中会建立多个testng.xml来分别运行，一般不会传-Dtest方式运行了.
     * 固件： 冒烟，全量回归，HK,SG 独立套件方式. suite-hk.xml, suite-sg.xml, regression.xml, smoke.xml
     * mvn clean test -Dregion=HK -DsuiteXmlFile=src/test/hk-regression.xml
     *
     * 1. Jenkins中新建任务pipline
     * 2.拉取代码GIT，或者环境变量-docker配置运行环境的各种变量
     * 3.mvn clean test运行脚本
     * 4.产生allure报告,让该报告集成在jenkins中
     * 5.设置定时任务触发执行，如每天凌晨跑一次
     * 6.配置邮件或钉钉接收测试报告
     *
     * 可以在Docker上面配置各种环境变量和参数，在该环境上面运行测试脚本生成测试报告挂载在服务器的某个目录，然后让jenkins去该挂载服务
     * 器目录读取allure报告，然后发送到邮件或钉钉接收即可.
     */
}
