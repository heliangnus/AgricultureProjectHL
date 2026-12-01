package Earth.BaseDir;

/**
 * 用例级别的文件多次尝试执行，背后机制就是让用例多跑几次，如果失败的话
 * Basepage 重试-细粒度操作重试，它是某一步操作的重试。TestRetry重试=整个流程从头跑，直接从头执行一遍完整流程. 通过双重重试，通过率从75到90
 * 元素重试，打日志，截图，全局异常捕获处理，截图，日志输出到统一文件等操作
 * 1. BasePage负责元素级重试，并记录局部日志
 * 2.TestExceptionListener 全局统一捕获异常. 任何用例失败都会进入这里，实现统一日志格式，同一异常堆栈，统一失败截图，不用再业务代码写大量的try-catch,代码更整洁
 * 3.RetryListener+TestRetry 负责用例级重试，流程崩了就重头跑一遍，提供自动化稳定性
 * 4.BaseTest统一管理webDriver,全局监听器可以统一捕获driver做截图.
 */

import Earth.Utils.AllureScreen;
import Earth.Utils.FrameUtils;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.util.concurrent.TimeUnit;

/**
 * 这里有关联操作的需要引入@BeforeClass.
 * 整个测试类只开一次浏览器在BeforeClass里面，全程不关闭。每个@Test之间，不quit driver. 只重新切换登录用户。最后跑完所有的@Test,才在@AfterClass里面关闭浏览器
 * ===================思路很重要===========================================
 */

//加载上Allure报告截图的监听器和全局异常截图监听器
  //  @Listeners({AllureListener.class,TestExceptionListener.class,TestSkipListener.class})
public class BaseTest {
    protected WebDriver driver = null;
    Logger logger = LoggerFactory.getLogger(BaseTest.class);

    protected BaseTest(){

    }

    @BeforeMethod //每个@Test都会执行一次
    public void openEarthSite(){
        System.out.println("get only driver already=============================");
        driver = DriverManager.getWebDriver();
        driver.get("https://earth.demo.com/");
        driver.manage().window().maximize();
        System.out.println("driver maximized："+driver.getTitle());
        driver.manage().timeouts().implicitlyWait(5000, TimeUnit.MICROSECONDS);

        //Allure报告每次执行之前删除该文件夹
        File results = new File("allure-results");
        if(results.exists()){
            deleteDir(results);
        }
    }


    public static boolean deleteDir(File dir){
        File[] files = dir.listFiles();
        if(files != null){
            for(File file : files){
                if(file.isDirectory()){
                    deleteDir(file);
                }else{
                    file.delete();
                }
            }
        }
        return dir.delete();
    }


    public WebDriver getDriver(){
        return DriverManager.getWebDriverOnly();
    }


    /**
     * 测试类完全不用try-catch,任务失败-找不到元素，断言失败，崩溃时自动截图
     */
    @AfterMethod
    public void tearDown(ITestResult result) throws InterruptedException {
        //测试失败
        System.out.println("status====="+result.getStatus());
        if(result.getStatus() == ITestResult.FAILURE){
            //自动截图，用方法名做标志
            logger.warn("system failure: "+ITestResult.FAILURE);
            logger.warn("@AfterMethod方法的常规通用异常开始截图--------");
            FrameUtils.takeScreenShot(driver,result.getMethod().getMethodName());
            //Allure从这里开始截图
            logger.warn("@AfterMethod方法的Allure开始截图..............");
            logger.warn("如果想通过全局监听器TestExceptionListerner起作用，得在BaseTest类头前加上@Listerner注解或在testng.xml中配置才行.....");
            //@Test是用例级别的，所以可以直接右键执行针对@Listener类有效
            logger.warn("testng.xml配置的类监听器ITestListener右键@Test可以生效，其他的监听器只能在testng.xml中配置上测试类才能生效，因为他们是测试套件的监听器，右键@Test不会生效...");
            AllureScreen.captureScreenShot(driver);

        }
        logger.warn("场景执行完成，保持浏览器登录下一个用户........");

        Thread.sleep(10000);
        if (driver != null) {
            DriverManager.releaseDriver(); //这个很重要，因为@dependsOnMethods里面会让多个@Test共享一个线程，ThreadLocal不刷新，driver被quit后变死，不报错..
        }
    }


    @AfterSuite
    public void quitDriver() throws InterruptedException {
        Thread.sleep(10000);
        if (driver != null) {
            DriverManager.releaseDriver();
            //这个很重要，因为@DependsOnMethods里面会让多个@Test共享一个线程，ThreadLocal不刷新，driver被quit变死，不报错.
        }
    }

}

/**
 * 总结： BasePage管动作失败(重试-截图-抛异常)
 * BaseTest管最终结果(只要失败，收尾再截图一张)
 * LoginTest啥都不用写，直接享受一切
 * 这就是不同模块，多个test类，全部自动截图，无需重复写代码.
 * 我的框架采用了双层异常捕获机制，在Basepage的通用操作方法中嵌入重试与截图逻辑，确保在元素操作失败的第一现场定格画面，便于精准调式。同时在BaseTest的@AfterMethod中配置
 * 全局监听器，作为兜底策略确保任何捕获的断言失败或系统异常也能留下证据。这种架构保证了调式效率，又实现了全用例的异常覆盖.
 */
/**
 * 三种截图方式的比较
 * 1.@AfterMethod全局兜底截图，最外层，保险，原理还是监听器机制。不管你的代码怎么挂的，断言失败，元素找不到，空指针异常，只要测试结果是failure,跑完之后必定执行这个方法
 * 优点： 一劳永逸，所有继承BaseTest的测试类全部拥有截图能力
 * 缺点：截图是在测试方法跑完之后截的，如果有页面已经跳转了，截图可能是空白的
 * 2.Basepage重试方法的内截图(中间层，精准).位置 ： BasePage.java里面的click()或sendKeys()方法
 * 原理： 在操作元素的瞬间捕获异常，元素找不到-》重试-》最终失败-》立刻截图
 * 重点：三次都失败，重试次数用完，此时页面还停留在报错那一刻，此时截图最清晰，方便排查是没有加载起来还是定位错了.
 * 适用： 所有pageObject页面类，只要调用basePage.click(),失败就截图
 * 3.Test类内部try-catch()截图，最内存，自定义
 * 具体的LoginTest.java里面针对某个特殊用例，手动捕获异常处理
 * 优点：灵活
 * 缺点：代码冗余，每个类都要写，不推荐
 *
 *
 *
 *
 *
 */