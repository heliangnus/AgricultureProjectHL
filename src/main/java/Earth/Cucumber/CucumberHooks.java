package Earth.Cucumber;

import Earth.BaseDir.DriverManager;
import Earth.Utils.AllureScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class CucumberHooks {
    @Before
    public void before(Scenario scenario) {
        System.out.println("Before Scenario: " + scenario.getName());
        System.out.println("==============初始化WebDriver========Before==@BeforeMethod===========");
        DriverManager.getWebDriver();

    }


    @After
    public void after(Scenario scenario) {
        System.out.println("After Scenario: " + scenario.getName());
        System.out.println("=========释放WebDriver========After @AfterMethod===========");
        if(scenario.isFailed()) {
            AllureScreen.captureScreenShot(DriverManager.getWebDriverOnly());
        }
        DriverManager.releaseDriver();
    }
}
