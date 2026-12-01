package Earth.Utils;

import Earth.BaseDir.DriverManager;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;

public class DefinedWaitImport {
    WebDriver driver = DriverManager.getWebDriverOnly();
    Wait<WebDriver> wait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(15))
            .pollingEvery(Duration.ofMillis(300))
            .ignoring(NoSuchElementException.class)
            .ignoring(StaleElementReferenceException.class)
            .withMessage("等待元素超时： 动态按钮未出现");

    //=========2.等待自定义条件=====================
    /**
     * Function<WebDriver,?> 传入driver类型，返回任意类型，但一定得返回类型，否则程序出错。可以找到元素之后进行输入或者重新操作，但最后得返回一种类型才可以</WebDriver,?>
     * 1.wait.until()的防止，取决于你的lambda里面返回什么
     * (1)返回webElement元素
     * (2) 返回判断之后的 boolean值
     * (3)返回任意对象--返回哪个对象
     * (4) 返回null/抛异常
     * 当返回非null等待结果，当返回null/抛异常则继续等待，直到timeout超时抛异常
     * while(未超时){
     *     try{
     *         T result = conditoin.apply(driver); //执行写你的lambda
     *         if(result!=null){
     *             return result; //直接返回
     *         }catch(){
     *
     *         }
     *         //等待下一轮查找
     *     }
     *     throw TimeOutException
     * }
     *
     *
     *
     */
}
