package Earth.Tests;

import Earth.BaseDir.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.openqa.selenium.StaleElementReferenceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import org.testng.util.RetryAnalyzerCount;

@Epic(value="测试元素不稳定进行重试处理方法")
@Feature(value="银行审核流，表单提交")
public class StaleTestCase extends BaseTest {
    @Test(retryAnalyzer = RetryAnalyzerCount.class)
        public void testBankAccountSubmit(){
            Logger logger = LoggerFactory.getLogger(Earth.Tests.StaleTestCase.class);
            logger.warn("准备数据...");
            logger.warn("开始执行相关流程....");
            throw new StaleElementReferenceException("元素不稳定，重新刷新后异常产生....");
        }

}
