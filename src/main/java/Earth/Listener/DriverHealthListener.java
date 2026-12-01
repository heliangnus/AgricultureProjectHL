package Earth.Listener;

import Earth.BaseDir.DriverManager;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * 浏览器webdriver 健康保活监听器
 * 池化管理，自动检测，异常重启，全局统一销毁
 */
public class DriverHealthListener implements ITestListener, ISuiteListener {
    //套件开始：初始化一次浏览器--这里是放在@BeforeSUITE里面做了
    public void onStart(ISuite suite) {
        System.out.println("=========Suite open=【驱动保活监听】打开了===========");
    }

    //每条用例执行前；检测驱动是否奔溃
    public void onTestStart(ITestResult result) {
        if(!DriverManager.isDriverAlive()){
            System.out.println("【驱动保活监听】 检测到浏览器异常，自动重启");
            DriverManager.restartDriver();
        }
    }


    public void onTestFailure(ITestResult result) {
        //可选: 失败后刷新页面，防止后续用例卡死
        System.out.println("【驱动保活监听】 失败后刷新页面，防止后续用例卡死");
        DriverManager.getWebDriver().navigate().refresh();
    }

    //套件全部执行完毕：统一关闭浏览器，释放资源： 这里放在@AfterSuite里面做了
    public void onFinish(ISuite suite) {
        DriverManager.releaseDriver();
        System.out.println("【驱动保活监听】全局浏览器已经销毁，释放资源完成");
    }






}
