package Earth.Listener;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestSkipListener implements ITestListener {
    Logger log = LoggerFactory.getLogger(this.getClass());


    public void onTestSkipped(ITestResult result) {
        log.info("跳过监听,当前用例已经跳过: ", result.getMethod().getMethodName());

        if(result.getThrowable() != null) {
            log.warn("跳过原因： "+result.getThrowable().getMessage());
        }else{
            log.warn("跳过原因： 配置忽略依赖用例失败/环境未就绪");
        }
    }
}


