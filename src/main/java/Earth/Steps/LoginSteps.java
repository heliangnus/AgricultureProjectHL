package Earth.Steps;

import Earth.BaseDir.DriverManager;
import Earth.Cucumber.EarthLoginCucumberPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

public class LoginSteps {
    private WebDriver driver = DriverManager.getWebDriverOnly();
    private WebDriverWait wait = new WebDriverWait(driver, 10);
    private EarthLoginCucumberPage earthLoginCucumberPage = new EarthLoginCucumberPage(driver);

    static By uNameBy = By.xpath("//*[@placeholder='请输入用户号']");
    static By pwdBy =   By.xpath("//*[@placeholder='密码']");
    By verifiedCode = By.xpath("//div[@class='checkbox']//input");
    By loginBtn = By.xpath("//span[contains(text(),'登录')]");



    //请输入用户ID
    static By unameErrorMsg = By.xpath("//*[@placeholder='请输入用户号']/parent::div/following-sibling::div");
    //密码不能少于6个字符
    static By pwdErrorMsg = By.xpath("//*[@placeholder='密码']/parent::div/following-sibling::div");
    //验证码不正确--验证码过期--密码错误---》登录验证无效
    static By verfiedCodeErrorMsg = By.xpath("//div[@class='el-message']/p");

    //重新操作
    By reClickBtn = By.xpath("//button/span[normalize-space()='重新操作']");

    //登录成功-显示用户名
    static By loginSucc_Name = By.xpath("//div[@class='right-menu']/p[@class='userName']");



    //多组用户登录场景
    static Map<String,By> errorMsgHash;
    static{
        errorMsgHash = new HashMap<String,By>();
        errorMsgHash.put("pwdInCorrectPwd",verfiedCodeErrorMsg);
        errorMsgHash.put("successLogin",loginSucc_Name);
        errorMsgHash.put("unameErrorMsg",unameErrorMsg);
        errorMsgHash.put("pwdErrorMsg",pwdErrorMsg);
        errorMsgHash.put("vCodeWrongErrorMsg",verfiedCodeErrorMsg);
        errorMsgHash.put("vCodeExpiredError",verfiedCodeErrorMsg);
    }


    public By getElementByInfo(String errStr){
        return errorMsgHash.get(errStr);
    }

    @Given("打开登录页面")
    public void 打开登录页面() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println("=====打开页面============");
        driver.get("http://localhost:8080/login");
        driver.manage().window().maximize();
    }

    @When("输入用户名 {string} 和密码 {string}")
    public void inputUnamePwd(String uname, String pwd) {
        wait.until(ExpectedConditions.presenceOfElementLocated(uNameBy)).sendKeys(uname);
        wait.until(ExpectedConditions.presenceOfElementLocated(pwdBy)).sendKeys(pwd);

    }

    @And("点击登录按钮")
    public void 点击登录按钮() throws InterruptedException {
        WebElement vefiedCodeEle = wait.until(ExpectedConditions.presenceOfElementLocated(verifiedCode));
        vefiedCodeEle.sendKeys("");
        Thread.sleep(12000);

        driver.findElement(loginBtn).click();
    }


    @Then("提示密码错误")
    public void 提示密码错误(){
        String msg = wait.until(ExpectedConditions.presenceOfElementLocated(verfiedCodeErrorMsg)).getText();
        Assert.assertEquals("登录验证无效!",msg);
    }

    @Then("提示正确登录成功")
    public void testLoginSuccess(){
        String msg = wait.until(ExpectedConditions.presenceOfElementLocated(loginSucc_Name)).getText();
        Assert.assertEquals("ceshi",msg,"登录成功的用户名称不一致!");
    }


    @Then("提示请输入用户ID")
    public void testLoginEmptyUname(){
        String msg = wait.until(ExpectedConditions.presenceOfElementLocated(unameErrorMsg)).getText();
        Assert.assertEquals("请输入用户ID",msg);
    }


    @Then("提示密码不能少于6个字符")
    public void testLoginEmptyPwd(){
        String msg = wait.until(ExpectedConditions.presenceOfElementLocated(pwdErrorMsg)).getText();
        Assert.assertEquals("密码不能少于6个字符",msg);
    }


    /**
     * 多组用户登录测试场景
     */

    @When("多组用户输入用户名 {string} 和密码 {string}")
    public void inputMultipleUnamePwd(String uname, String pwd) {
        earthLoginCucumberPage.inputUnamePwdPage(uname,pwd);
    }

    @Then("在元素 {string} 提示 {string}")
    public void errorMsgShow(String tipLocator,String expectMsg){
        By errorBy = getElementByInfo(tipLocator);
        String msg = earthLoginCucumberPage.getErrorMsg(errorBy);
        Assert.assertEquals(msg,expectMsg);
    }




}

