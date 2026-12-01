package Earth.Listener;

/**
 * 失败截图. 异常截图. 依赖Driver---->注册BaseTest基类, 继承它的具体测试实例都获得同样的监听
 * 需要绑定测试用例实例，拿driver,捕获单条用例失败截图/异常的直接注册在BaseTest基类上面，不要注册在testng.xml当中.
 * 报告，套件，全局配置----》XML监听器，不依赖单个用例实例，做全局统一能力的.
 *
 */

import Earth.BaseDir.DriverManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.IAnnotationTransformer;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/**
 * 1.全局自动绑定Stale充实器
 * 2.失败自动截图嵌入Allure
 * 3.全生命周期日志埋点
 *
 *
 */
public class AllureListener implements ITestListener, IAnnotationTransformer {
    /*
    private static final Logger logger = LoggerFactory.getLogger(AllureListener.class);

    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        logger.info("AllureListener transform-StaleRetryAnalyzer重试监听器触发.............");
        annotation.setRetryAnalyzer(StaleRetryAnalyzer.class);

    }

    //@Attachment(value="Allure失败截图....",type="image/png")
 //   public byte[] saveScreenShot(WebDriver driver){
   //     return null;
      //  return((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
    }



    //监听到用例执行失败之后自动触发执行，观察者模式....
    public void onTestFailure(ITestResult result) {
        logger.warn("===================监听器ALLURE开始触发====================");
        logger.warn("用例【{}】执行失败",result.getMethod().getMethodName(),result.getThrowable());
        WebDriver driver = DriverManager.getWebDriverOnly();
        if(driver!=null && !driver.toString().contains("null")){//只有driver还存活才截图...
            System.out.println("==========监听器ALLURE报告开始截图--------------");
            saveScreenShot(driver);
        }
    }


   // @Attachment(value="{0}",type="type/plain")
    public static String logStep(String message) {
        return message;
    }


    public void onTestSuccess(ITestResult result) {
        logger.warn("用例【{}】执行成功",result.getMethod().getMethodName());
    }

    public void onTestSkipped(ITestResult result) {
        logger.warn("用例【{}】执行跳过",result.getMethod().getMethodName());
    }


    /**
     * <dependency>
     *       <groupId>io.qameta.allure</groupId>
     *       <artifactId>allure-cucumber7-jvm</artifactId>
     *       <version>2.24.0</version>
     *     </dependency>
     *
     *
     *     <dependency>
     *       <groupId>io.qameta.allure</groupId>
     *       <artifactId>allure-testng</artifactId>
     *       <version>2.24.0</version>
     *     </dependency>
     *
     *     <dependency>
     *       <groupId>io.qameta.allure</groupId>
     *       <artifactId>allure-maven</artifactId>
     *       <version>2.10.0</version>
     *     </dependency>
     *
     *
     *
     * <plugin>
     *         <groupId>io.qameta.allure</groupId>
     *         <artifactId>allure-maven</artifactId>
     *         <version>2.10.0</version>
     *         <configuration>
     *           <resultsDirectory>${project.basedir}/allure-results</resultsDirectory>
     *         <!--  <reportDirectory>${project.basedir}/allure-report</reportDirectory> -->
     *         </configuration>
     *       </plugin>
     *
     *
     *       本地没有安装allure的安装包，所以直接通过配置的方式在pom.xml中获取allure的插件，采用方法3来生成Allure报告...
     *       方式1： 启动本地服务，直接打开浏览器
     *       前提： 在pom.xml中已经配置好了allure报告的生成的地址
     *       allure serve allure-results
     *
     *
     *       方式2： 生成静态HTML报告
     *       allure generate allure-results -0 allure-report --clean
     *
     *       方式3： 因为pom.xml中已经配置了allure-maven插件，可以不用命令行，直接用maven命令生成报告:
     *       mvn allure:serve
     *       自动读取allure-results，并启动服务来打开报告. 前提是已经用mvn test生成了报告文件.
     *
     *       Generating report to temp directory...
     *       Report successfullly generated to C:/allure-report
     *       starting web server....
     *
     *
     *
     *
     *
     *
     */


}
