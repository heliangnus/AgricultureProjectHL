package Earth.Steps;

import Earth.BaseDir.DriverManager;
import Earth.Pages.HomePageDBS;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

public class HomePageStepDBS {
    private final HomePageDBS homePageDBS;
    public HomePageStepDBS() {
        WebDriver driver = DriverManager.getWebDriverOnly();
        homePageDBS = new HomePageDBS(driver);
    }

    @Then("打开个人中心")
    public void openProfile(){
        homePageDBS.openProfile();
    }

    @Then("执行退出登录")
    public void doLogout(){
        homePageDBS.logout();
    }

}
