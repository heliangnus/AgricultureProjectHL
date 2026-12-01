package Earth.BaseDir;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//页面元素重试定义在basepage页面，可以重试多次，日志输出异常方便查看
public class BasePage {

    private WebDriver driver;
    private WebDriverWait wait;
    protected Logger logger = LoggerFactory.getLogger(this.getClass());
    private static final int RETRY_TIMES = 3;
    private static final int WAIT_SECONDS = 10;
    private static final int RETRY_INTERVAL = 1000;

    protected BasePage(WebDriver driver) {
        System.out.println("driver======"+driver);
        this.driver = driver;
        wait = new WebDriverWait(driver, 10);
        System.out.println("初始化driver驱动且保持唯一，可以打开浏览器进行测试了"+driver);
        PageFactory.initElements(driver, this);
        //1. 继承BasePage上传driver. 2. 不继承BasePage,直接用pageFactory来初始化查找元素
        //3.也可以把driver通过构造函数初始化，使用原生函数
    }

    /**
     * 封装更多的基础页面操作方法，但因为要熟悉流程写法，所以都放到各自页面去了
     */
    //待重试点击
    public void clickEleTry(WebElement element) {
        int attempt = 0;
        while (attempt <= RETRY_TIMES) {
            try{
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                logger.warn("点击成功");
            }catch (Exception e) {
                attempt++;
                if(attempt>RETRY_TIMES){
                    takeScreenshot("click_fail");
                    throw new RuntimeException("点击重试"+RETRY_TIMES+"次失败",e);
                }
                sleep(RETRY_INTERVAL);
            }
        }
    }

    public void takeScreenshot(String type){
        try{
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String screeDir = System.getProperty("user.dir")+"/test-output/screenshots/";
            String path = screeDir + type + "_" + time + ".png";
            File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), Paths.get(path));//把src流保存在本地目录中
            logger.info("异常截图已经保持>>>>>>"+path);
        }catch (Exception e) {
            logger.error(e.getMessage());
        }
    }

    public void sleep(int ms){
        try{
            Thread.sleep(ms);
        }catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    //对Testng框架来说，只要@Test测试用例抛出了任何throwable(包括Exception和Error)，不管什么类型，都会被判定为Failed失败，
    //进入onTestFailure回调. skipped场景；1.@Test依赖的前置方法/依赖用例执行失败了.2.该用例被throw new skeippedException,testng
    //捕获到判定用例执行结果为skipped,触发onTestSkipped方法
    public void clickEleTryGoodException(WebElement element) {
        int attempt = 0;
        while (attempt <= RETRY_TIMES) {
            try{
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                logger.warn("点击成功");
                return;
            }catch(StaleElementReferenceException | ElementClickInterceptedException | TimeoutException e) {
                attempt++;
                logger.warn("点击失败，第{}次重试，原因，{}",attempt,e.getMessage());
                if(attempt>RETRY_TIMES){
                    takeScreenshot("click_fail");
                    throw e;
                }
                sleep(RETRY_INTERVAL);
            }
        }
    }

    public void operatorCatchAssertError(String text){
        try{//Assert断言失败属于Error,不是Exception.
            WebElement ele = driver.findElement(By.xpath(text));
            String txt = ele.getText();
            Assert.assertEquals(txt ,text); //这种断言错误无法被catch到异常里面，所以升级到Error级别进行捕获throwable

        }catch(Throwable e){
            takeScreenshot("operatorCatchAssertError"+System.currentTimeMillis());
            e.printStackTrace();
            //抛出错误,让testNg标记为失败，只有这样才能让监听器去执行对应的onTestFailure方法，否则异常被吞了，testNg不会去处理
            throw new RuntimeException("测试执行失败: "+e);
        }
    }

    //获取文本-重试
    public String getText(WebElement element){
        int attempt = 0;
        while (attempt <= RETRY_TIMES) {
            try{
                WebElement ele = wait.until(ExpectedConditions.visibilityOf(element));
                return ele.getText().trim();
            }catch (RuntimeException e) {
                attempt++;
                if(attempt>RETRY_TIMES){
                    takeScreenshot("getText_fail");
                    throw new RuntimeException("获取文本失败",e);

                }
                sleep(RETRY_INTERVAL);
            }
        }
        return  "";
    }


}
