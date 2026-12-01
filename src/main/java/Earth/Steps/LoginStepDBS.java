package Earth.Steps;

import Earth.BaseDir.DriverManager;
import Earth.Pages.LoginPageDBS;
import Earth.Utils.EnvConfigDBS;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;

public class LoginStepDBS {
    private WebDriver driver;
    private LoginPageDBS loginPageDBS;

    public LoginStepDBS(WebDriver driver) {
        this.driver = DriverManager.getWebDriverOnly();
        this.loginPageDBS = new LoginPageDBS(driver);
    }

    @Given("执行登录")
    public void doLogin() { //configDBS.getUsername() 为了拿到用户名值
        EnvConfigDBS configDBS = EnvConfigDBS.getInstance();
        loginPageDBS.login_dbs(configDBS.getUsername(),configDBS.getPassword());
    }
}
