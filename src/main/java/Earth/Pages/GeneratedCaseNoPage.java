package Earth.Pages;

import Earth.BaseDir.BasePage;
import Earth.Utils.ToolsUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GeneratedCaseNoPage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private ToolsUtil toolsUtil;

    public GeneratedCaseNoPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10);
        this.toolsUtil = new ToolsUtil(driver);
    }

    //@Step(value="科技经办登录查查平台生成变更单")
    public void login_operation(String uname,String pwd){
        toolsUtil.sendkeysByBase("xpath","//*[@placeholder='请输入用户名']",uname);
        toolsUtil.sendkeysByBase("xpath","//*[@placeholder='密码']",pwd);
        toolsUtil.clickButtonByBse("xpath","//span[contains(text(),'登录')]");
    }



    public void generateCaseNo(){
        //差错单ID
        String error_id_xpath = "//label[text()='差错ID']/following-sibling::div[1]//input";
        WebElement error_ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(error_id_xpath)));
        error_ele.click();

        //生成变更单号
        String update_no_css = ".el-table_fixed td:last-child button:first-child";
        WebElement update_gene = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(update_no_css)));
        update_gene.click();

        //创建变更单成功-确定
        String dismissCss = ".el-message-box__btns button";
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(dismissCss)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", submit);

        //===上传制品库
        String uploadCss = ".el-tabl_fixed tr td:last-child button:first-child";
        WebElement uploadCssBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(uploadCss)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", uploadCssBtn);

        //确认
        String confirmZip = "//button/span[normalize-space()='确定']";
        WebElement confirmBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(confirmZip)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", confirmBtn);


    }

    int tryCounts = 3;
    public void tryClicks(WebElement ele){
        int retries = 0;
        WebElement element = null;
        while(retries<tryCounts){
            try{
                element = wait.until(ExpectedConditions.elementToBeClickable(ele));
                element.click();
                logger.info("点击成功");
                return;
            } catch (RuntimeException e) {
                retries++;
                logger.warn("点击失败");
                ((JavascriptExecutor)driver).executeScript("arguments[0].click();", ele);
                if(retries>tryCounts){
                    //takeScreenshot(driver);
                    throw e;
                }
            }
            interval(20000);
        }
    }

    public static void interval(long millSeconds){
        try{
            Thread.sleep(millSeconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public static Boolean retryExecute(int tryCounts,int interval,Runnable task){
        int count = 0;
        while(count < tryCounts){
            try{
                task.run();
                return true;

            }catch (WebDriverException ex){
                count++;
                System.out.println("第"+count+"次重试，异常："+ex.getMessage());
            }

            //重试次数用完
            if(count >= tryCounts){
                return false;
            }
            interval(interval);
        }
        return false;
    }



    public static void safeClick_Thread(final WebDriver driver,final WebElement element){
        Runnable clickTask = new Runnable() {
            @Override
            public void run() {
                try{
                    element.click();
                }catch (WebDriverException ex){
                    Actions actions = new Actions(driver);
                    actions.moveToElement(element).click().perform();
                }
            }
        };
        //传入任务执行
        boolean result = retryExecute(3,500,clickTask);
        if(result){
            throw new RuntimeException("元素点击多次重试仍然失效");
        }
    }


    public void trySends(WebElement element,String text){
        int retries = 0;
        WebElement ele = null;
        while(retries<tryCounts){
            try{
                ele = wait.until(ExpectedConditions.visibilityOf(element));
                ele.sendKeys(text);
                logger.info("输入成功");
            }catch (WebDriverException ex){
                retries++;
                logger.info("输入失败");
                if(retries>tryCounts){
                    throw new RuntimeException("点击重试"+retries+"失败",ex);
                }
            }
        }
    }
}
