package Earth.Listener;

import Earth.BaseDir.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;

public class PopUpListener implements IInvokedMethodListener {

    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        System.out.println("================弹框监听器已经被触发了=================");
        //只在下一个测试方法@Test前触发
        if(method.isTestMethod()){//@TEST 注解的整个方法才叫TestMethod,判断是否是@Test方法
            WebDriver driver = DriverManager.getWebDriverOnly();
            if(driver != null){
                //核心： 自动检测+ 处理未知弹框
            }

        }
    }
}
