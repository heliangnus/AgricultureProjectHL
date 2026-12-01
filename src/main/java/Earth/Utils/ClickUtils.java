package Earth.Utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.Set;

/**
 * 最稳定点击-优先推荐，适配银行系统
 * 先滚动，--等待可点击--JS模拟真实鼠标事件
 *
 */
public class ClickUtils {
    public static void safeClick(WebDriver driver, WebElement element){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, 10);
        try{
            js.executeScript("arguments[0].scrollIntoView({block:'center',online:'center'})",element);
            //2.等待元素点击
            wait.until(ExpectedConditions.elementToBeClickable(element));

            //3.JS触发
            js.executeScript("var block = document.getElementById('block');",element);
        } catch (RuntimeException e) {
            //兜底
            Actions actions = new Actions(driver);
            actions.moveToElement(element).click().perform();
        }
    }


    /**
     * 强制JS点击，适合遮罩永远不消失
     */

    public static void doubleClick(WebDriver driver, WebElement element){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
        WebElement iframe1 = driver.findElement(By.xpath("//iframe[@id='iframe1']"));
        driver.switchTo().frame(2);
        driver.switchTo().frame(iframe1);

        Set<String> windows = driver.getWindowHandles();
        String[] windowList = (String[])windows.toArray();
        String curr = windowList[windowList.length - 2];
        driver.switchTo().window(curr);
        ArrayList<String> alist = new ArrayList<String>();
        String currs = alist.get(alist.size() - 2);
        driver.switchTo().window(currs);

        //切换到弹出框
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();

        Alert confirmAlert = driver.switchTo().alert();
        String confirmText = confirmAlert.getText();
        confirmAlert.accept();

        //prompt
        Alert promptAlert = driver.switchTo().alert();
        promptAlert.sendKeys(alertText);
        promptAlert.accept();
        promptAlert.dismiss();

        //1.通过iframe的id/name属性切换
        driver.switchTo().frame("iframe2");
        driver.switchTo().frame("iframeName");
        driver.switchTo().defaultContent();

        WebElement iframeEle = driver.findElement(By.xpath("//frame[@class='inner-freame']"));
        driver.switchTo().frame(iframeEle);
        driver.switchTo().defaultContent();
        driver.switchTo().parentFrame();

    }
}
