package Earth.Listener;

import com.mysql.cj.exceptions.ClosedOnExpiredPasswordException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/**
 * 1.ItestListener(用例级别/方法级别监听器.. 全局异常，截图，失败监听，两种方法都可以生效, test.xml运行或右键单个@Test运行都可以
 * 可以在类头前面加上注解或在xml中配置监听器都可以，不需要在testng.xml中写上测试类.
 * 2. InnotationTransfer 注解监听器。 只能在xml运行生效，得把测试类也在xml中配置好，运行testng.xml才能生效，右键单个方法直接失效.
 *
 *
 */
public class RetryListener implements IAnnotationTransformer {//是测试套件的前置监听器，在类级别监听器@listener级别之前，所以不能放在类头定义，得放置在testng.xml中才行.
    Logger logger = LoggerFactory.getLogger(RetryListener.class);



    /**
     * 自动给所有@Test绑定StaleRetryAnalyzer重试器.  只能在testng.xml全局注册才生效. 类上加@Listener无效.
     * @param annotation
     * @param testClass
     * @param testConstructor
     * @param testMethod
     */
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        logger.warn("=================RetryListener监听器被触发调用了=====================");
        annotation.setRetryAnalyzer(StaleRetryAnalyzer.class);

    }

    /**
     * IAnnotationTransfer 注册StaleRetryAnalyzer.class,让每个@Test方法都具备自动重试功能. 而stale元素过期异常是自动用例重试的触发条件
     * 而RetryableStaleElement工具类是处理元素过期stale的方法
     * ITestListener 类监听器监听测试用例运行结果，截图，日志等
     * IAnnotationTransferformer: 全局自动绑定重试器，只能XML注册
     * StaleRetryAnalyzer: 定义元素过期异常的重试规则--重试器
     * RetryableStaleElement: 处理元素过期的工具方法，重试器触发后重新执行@Test方法的步骤. 这个时候会调用该工具类类手动重新定位元素..
     * ITestListener: 用例监听，失败截图，日志等.
     *
     *
     */

}
