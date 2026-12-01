package Earth.Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class ToolsUtil {
    private WebDriver driver;
    private WebDriverWait wait;

    public ToolsUtil(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, 10);
    }


    public void sendkeysByBase(String path,String locator,String text){
        By realBy = null;
        if(path.equalsIgnoreCase("xpath")){
            realBy = By.xpath(locator);
        }else if(path.equalsIgnoreCase("css")){
            realBy = By.cssSelector(locator);
        }else if(path.equalsIgnoreCase("id")){
            realBy = By.id(locator);
        }else if(path.equalsIgnoreCase("link")){
            realBy = By.linkText(locator);
        }else if(path.equalsIgnoreCase("className")){
            realBy = By.className(locator);
        }

        WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(realBy));
        ele.clear();
        ele.sendKeys(text);
/*
        ExpectedConditions.presenceOfAllElementsLocatedBy(realBy);
        ExpectedConditions.urlContains(text);
        ExpectedConditions.alertIsPresent();
        ExpectedConditions.attributeContains(ele,"class","title");
        ExpectedConditions.textToBePresentInElement(ele,"hello");

 */
    }


    public String findTextByLocator(String locator){
        return wait.until(driver -> {
            WebElement ele = driver.findElement(By.xpath(locator));
            return ele.isDisplayed()&&ele.isEnabled() ? ele.getText() : null;
        });
    }


    //包含文本
    public Boolean containsTextByLocator(String locator,String text){
        Boolean result = wait.until(driver ->{//把整个wait当成一个返回值定义为一个变量，然后整个返回就行，记着和方法返回类型保持一致就可以，或直接return 整个wait.unti的返回值也可以(element,flag,null)
            WebElement ele = driver.findElement(By.xpath(locator));
            if(ele.getText().contains(text)){
                return true;
            }
            return false;
        });
        return result;
    }


    //等待元素从不可用变成可用.--返回三种方式: 1.直接返回查找等待的元素。2多个条件组合判断类型 3找到该元素之后点击等操作
    public Boolean isUseable(String xpath){
        Boolean result = wait.until(driver ->{
            WebElement ele = driver.findElement(By.xpath(xpath));
            return ele.getAttribute("disabled") == null ? true : false;
        });
        return result;
    }


    public Boolean isUseableFor(String xpath){
        boolean flag = wait.until(dirver->{
            List<WebElement> eles = driver.findElements(By.xpath(xpath));
            for(WebElement ele : eles){
                try{
                    if(ele.isDisplayed()&&ele.isEnabled()){
                        return true;
                    }
                }catch (StaleElementReferenceException ex){
                    continue;//遇到元素过期直接跳过，继续下一次查找
                }
            }
            return false;
        });
        return flag;
    }


    public void clickButtonByBse(String path,String locator){
        By realBy = null;
        if(path.equalsIgnoreCase("xpath")){
            realBy = By.xpath(locator);
        }else if(path.equalsIgnoreCase("css")){
            realBy = By.cssSelector(locator);
        }else if(path.equalsIgnoreCase("id")){
            realBy = By.id(locator);
        }else if(path.equalsIgnoreCase("link")){
            realBy = By.linkText(locator);
        }else if(path.equalsIgnoreCase("className")){
            realBy = By.className(locator);
        }

        wait.until(driver->{
            WebElement ele = driver.findElement(By.xpath(locator));
            if(ele.isDisplayed()&&ele.isEnabled()){
                ele.click();
            }
            return null;
        });

    }
}
