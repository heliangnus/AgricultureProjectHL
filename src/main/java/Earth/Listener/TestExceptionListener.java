package Earth.Listener;

import Earth.BaseDir.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 一般自动化UI测试，@AfterMethod可以处理每一个@Test用例的所有异常，用例相关信息等处理。但这里用监听器方便理解也可以达到这种效果
 * 但在自动化API测试中百分之90用监听器来监控全局异常等操作
 * 采用的是观察者模式继承观察者接口(内部有onTestFailure()等方法）),大量观察者注册加入观察者列表，类似关注公众号，当公众号有事件发生调用观察者接口的方法
 * 通知所有的观察者，列表循环调用.
 *
 *
 *
 *
 * 一次配置，所有测试类生效。不用每个类都加注解，方便统一管理所有监听器(重试，截图，日志，弹窗处理),不会因为多个@Listener叠加导致混乱.
 * 但这个全局捕获异常的监听器依赖于当前测试类实例的driver对象，所以只能用
 *
 *
 *
 */
public class TestExceptionListener implements ITestListener {
    private static Logger log = LoggerFactory.getLogger(TestExceptionListener.class);


    public void onTestFailure(ITestResult result) {
        System.out.println("===========全局异常监听器被触发================");
        log.error("用例失败: {}"+result.getName());
        Throwable throwable = result.getThrowable();

        if(throwable != null) {
            log.error("异常信息：{}",result.getThrowable());
            log.error("异常具体信息： {}",result.getThrowable().getMessage());
        }else{
            log.warn("异常对象为NULL，可能是被用例标记为失败但未抛出异常");
        }

        //统一截图
        try{
            Object instance = result.getInstance();
            WebDriver driver = ((BaseTest)instance).getDriver();
            if(driver != null) {
                String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                String desc  = System.getProperty("user.dir")+"/test-output/screenshots";
                String caseName = result.getName();
                String path = desc+caseName+"_"+time+".png";
                Files.createDirectories(Paths.get(desc));
                byte[] pic = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
                Files.write(Paths.get(path), pic);
                log.info("全局监听器-----失败截图已经保持: {}",path);
            }
        } catch (IOException e) {
            log.error("全局监听器截图失败....");
            throw new RuntimeException(e);
        }
    }

    public void onTestStart(ITestResult result){

    }
    public void onTestSuccess(ITestResult result){

    }
    public void onStart(ITestContext context){

    }
    public void onFinish(ITestContext context){

    }
}
