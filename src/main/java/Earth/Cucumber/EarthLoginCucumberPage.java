package Earth.Cucumber;

import Earth.BaseDir.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EarthLoginCucumberPage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    static By uNameBy  = By.xpath("//*[@palceholder='请输入用户号']");
    static By pwdBy = By.xpath("//*[@palceholder='密码']");

    public EarthLoginCucumberPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10);
    }


    public void inputUnamePwdPage(String uName,String pwd){
        wait.until(ExpectedConditions.presenceOfElementLocated(uNameBy)).sendKeys(uName);
        wait.until(ExpectedConditions.presenceOfElementLocated(pwdBy)).sendKeys(pwd);
    }

    public String getErrorMsg(By errorBy){
        String msg = wait.until(ExpectedConditions.presenceOfElementLocated(errorBy)).getText();
        return msg;
    }
}
