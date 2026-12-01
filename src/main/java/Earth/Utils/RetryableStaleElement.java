package Earth.Utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.List;

public class RetryableStaleElement {
    private final WebDriver driver;
    WebDriverWait wait;
    private final By locator;

    private static final int MAX_RETRIES = 3;
    int intervalTime = 500;

    Logger logger = LoggerFactory.getLogger(RetryableStaleElement.class);

    public RetryableStaleElement(WebDriver driver, By locator) {
        logger.warn("重试补偿方法开始调用....进行过期元素重试获取操作......");
        this.driver = driver;
        this.locator = locator;
        wait = new WebDriverWait(driver, intervalTime);
    }


    private WebElement getElement(){
        WebElement ele = new WebDriverWait(driver, intervalTime).until(
                ExpectedConditions.presenceOfElementLocated(locator));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void click(){
        for(int i=0; i<MAX_RETRIES; i++){
            try{
                getElement().click();
                return;
            }catch(StaleElementReferenceException ee){
                logger.warn("元素过期，第{}次点击重试",i+1);
            }catch(ElementNotInteractableException ext){
                logger.warn("元素过期，第{}次点击重试",i+1);
            }
        }
        throw new RuntimeException("点击元素失效,已经重试"+MAX_RETRIES+"次了");
    }

    public void sendKeys(String key){
        for(int i=0; i<MAX_RETRIES; i++){
            try{
                getElement().sendKeys(key);
                return;
            }catch (StaleElementReferenceException ee){
                logger.warn("元素过期，第{}次点击重试"+i+1);
            }
        }
        throw new RuntimeException("点击元素失效，已经重试"+MAX_RETRIES+"次了");
    }

    public WebElement waitElement(By locator){//根据wait等待类返回NULL则继续等待查找的原理
        //捕获旧元素，超时前反复重试定位
        WebElement item = wait.until(driver->{
            try{
                WebElement ele = driver.findElement(locator);
                if(ele.isEnabled()&&ele.isDisplayed()){
                    return ele;
                }
                return null;
            }catch(StaleElementReferenceException ee){
                return null; //捕获元素过期，返回NULL，让wait继续重试
            }
        });
        return item;
    }


    public WebElement getElementVisib(By by){
        return new WebDriverWait(driver, intervalTime).until(ExpectedConditions.visibilityOfElementLocated(by));
    }


    public int getElementCount(By locator){
        List<WebElement> elements = Collections.singletonList(wait.until(ExpectedConditions.presenceOfElementLocated(locator)));
        return elements.size();

    }

    public void clickElmentByindex(By locator, int index) throws InterruptedException {
        int tryCount = 0;
        while(tryCount<MAX_RETRIES){
            try{
                List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
                if(index>=elements.size()){
                    throw new IndexOutOfBoundsException("数组越界：index="+index);
                }
                WebElement element = elements.get(index);
                element.click();
                logger.warn("按索引点元素成功:{}{}",locator,index);
                return;
            }catch (StaleElementReferenceException ex){
                tryCount++;
                Thread.sleep(500);
            }
            throw new RuntimeException("已经重试最大次数"+MAX_RETRIES+"元素："+locator);
        }
    }


    /**
     * 获取文本
     *
     */
    public String getText(By locator) throws InterruptedException {
        int count = 0;
        while(count<=MAX_RETRIES){
            try{
                WebElement ele = getElementVisib(locator);
                String text = ele.getText().trim();
                logger.warn("获取文本成功: {} -{} ",locator,text);
                return text;
            }catch (StaleElementReferenceException ex){
                count++;
                logger.warn("已经重试{}次获取文本：",count,locator);
                if(count>MAX_RETRIES){
                    logger.warn("已经重试最大次数了"+MAX_RETRIES);
                    throw new RuntimeException("获取文本失效，已经重试"+MAX_RETRIES+"次："+locator);
                }
            }
            Thread.sleep(500);
        }
        return "";
    }



}
