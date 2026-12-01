package Earth.Listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * 用例级别的多次尝试执行，背后机制就是让用例多跑几次，如果用例执行失败的话
 * BasePage重试-细粒度操作重试，它是某一步操作的重试。  TestRetry重试=整个流程从头跑，直接从头执行一遍完整流程，通过双重重试，通过率从75升到了90.
 * 元素重试，打日志，截图，全局异常捕获处理，截图，日志输出到统一文件等操作.
 */
public class TestRetry implements IRetryAnalyzer {
    private static final int MAX_RETRIES = 3;
    private static final Logger log = LoggerFactory.getLogger(TestRetry.class);

    private int retryCount = 0;

    public boolean retry(ITestResult result) {
        if(retryCount<MAX_RETRIES) {
            retryCount++;
            log.warn("用例失败执行，开始第{}次尝试：",retryCount,result.getName());
            return true;
        }
        log.warn("重试{}次都失败",MAX_RETRIES);
        return false;
    }
}
/**
 * 用例级别重试器：
 *   加载在@Test(retryAnalyzer=TestRetry.class)单独生效
 *   会在@Test--编写脚本用例上面使用.
 */
