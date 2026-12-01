package Earth.Listener;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import java.text.SimpleDateFormat;
import java.util.Date;

public class StaleRetryAnalyzer implements IRetryAnalyzer {
    private static Logger logger = LoggerFactory.getLogger(StaleRetryAnalyzer.class.getName());


    //当前重试次数
    private int currentRetryCount = 0;

    private static final int MAX_RETRY = 3;
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public boolean retry(ITestResult result){
        logger.warn("StaleRetryAnalyzer元素过期监听器被调用了..........................");
        //1. 获取当前执行的测试用例名称
        String testCaseName = result.getMethod().getMethodName();
        Date now = new Date();
        //2.判断条件： 未达最大重试次数 + 异常未元素失效异常
        if(currentRetryCount < MAX_RETRY
              && (result.getThrowable() instanceof StaleElementReferenceException ||
                    result.getThrowable() instanceof TimeoutException ||
                    result.getThrowable() instanceof ElementClickInterceptedException)){
            currentRetryCount++;
            logger.warn("[{}]用例 [{}] 触发Stale元素失效重试，当前重试次数:{}/{},异常信息 : {}",
                       sdf.format(now),testCaseName,currentRetryCount,MAX_RETRY,result.getThrowable().getMessage());
            //通知 TESTNG：执行重试
            return true;

        }

        //3.终止重试尝试打印日志
        if(currentRetryCount >= MAX_RETRY){
            logger.warn("[{}]用例[{}]已达到最大重试次数{}次，终止重试，用标识失效",
                    sdf.format(now),testCaseName,MAX_RETRY);
        }
        return false;

    }

}
