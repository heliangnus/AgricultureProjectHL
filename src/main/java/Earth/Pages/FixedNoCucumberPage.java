package Earth.Pages;

import Earth.BaseDir.BasePage;
import org.apache.groovy.util.JavaShell;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class FixedNoCucumberPage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private Logger logger = LoggerFactory.getLogger(FixedNoCucumberPage.class);

    public FixedNoCucumberPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        wait = new WebDriverWait(driver, 15);
    }



   // @Step(value="内部账户管理-专户尾号新增外部户")
    public void clickFixedNoInputStrPage(String taskId) throws InterruptedException {
        String xpath = "//span[text()='内部账户管理']";
        staleClick_handle(xpath);
        String xpath_menu = "//div[@title='内部账户管理']/parent::div/following-sibling::ul//span[text()='待办任务']";
        staleClick_handle(xpath_menu);

        //尾号/账户
        String numAcc_xpath = "(//label[@for='numAcc'][1]/following-sibling::div[1]//input)";
        staleInputStr_handle(numAcc_xpath,taskId);

        //点击查询
        String button_xpath  = "//span[text()='查询']/parent::button";
        staleClick_handle(button_xpath);
        Thread.sleep(500);


    }


    public void clickHandlePage() throws InterruptedException {
        //点击处理按钮
        String handle_xpath = "//span[text()='处理']/parent::button";
        wait.until(driver->{
            List<WebElement> eles = driver.findElements(By.xpath(handle_xpath));
            for(WebElement ele : eles) {
                if(ele.isDisplayed()&&ele.isEnabled()){
                    ele.click();
                    System.out.println("点击了处理按钮==========");
                    return ele;
                }
            }
            return null;
        });
    }


    public void auditAgreeProcessPage(String comments) throws InterruptedException {
        //审核同意勾选
        String agree_xpath = "//div[text()='审核意见']/parent::div//div[@role='radiogroup']/label[1]//input";
        WebElement agree_ele = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(agree_xpath)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", agree_ele);
        //输入意见
        String comment_xpath = "//label[text()='意见']/following-sibling::div[1]//textarea";
        staleInputStr_handle(comment_xpath,comments);

        //提交
        String submit_xpath = "//span[text()='提交']/parent::button";
        staleClick_handle(submit_xpath);
        Thread.sleep(15000);

        logger.warn("等待10秒提交---避免出错----提交完成-----");
    }



    public void insertSuccessPage(){
        logger.warn("云管理审核成功");
    }

    public void clickSubmitPage() throws InterruptedException {
        String submit_xpath = "//span[text()='提交']";
        staleClick_handle(submit_xpath);
        Thread.sleep(10000);
        logger.warn("等待10秒提交---避免出错----提交完成-----");

    }


    public String finishAuditProcessPage() throws InterruptedException {
        String checkDate_xpath = "//tr[@class='el_table_row'][last()]//td[last()]/div";
        String text = staleGetText(checkDate_xpath);
        return  text;
    }


    //内部账户管理-管理查询
    public void switchToLogCheckPage() throws InterruptedException {
        String xpath = "//span[text()='内部账号管理']";
        staleClick_handle(xpath);
        String menu_search_xpath = "//div[@title='内部账号管理']/parent::div/following-sibling::ul//span[text()='管理单查询']";
        staleClick_handle(menu_search_xpath);
    }



    public void caseNoLogCheckPge(String caseType,String caseNo,String operType) throws InterruptedException {
        //管理类型-专户尾号管理
        String caseNoSearch_xpath = "(//label[@for='procType'])[1]/following-sibling::div[1]//input";
        selectOption(caseNoSearch_xpath,operType);
        //尾号/账户
        String fixedCaseNo = "(//label[text()='尾号|账号'])[1]/following-sibling::div[1]//input";
        staleInputStr_handle(fixedCaseNo,caseNo);
        //操作类型
        String operType_xpath = "(//label[text()='操作类型'])[1]/following-sibling::div[1]//input";
        selectOption(operType_xpath,operType);
        //点击查询
        String search_xpath = "//span[text()='查询']";
        staleClick_handle(search_xpath);

    }




    public void staleClick_handle(String xpath) throws InterruptedException {
        int max_count  = 3;
        for(int icount=0; icount<max_count; icount++){
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement ele = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
            try{
                wait.until(ExpectedConditions.elementToBeClickable(ele));
                ele.click();
                return;
            }catch (StaleElementReferenceException ex){
                logger.warn("已经重试{}次了",icount++);
            }catch (TimeoutException | ElementNotInteractableException exd){
                logger.warn("等待元素可见/可点击超时,重试{}次",icount+1);
                js.executeScript("arguments[0].click();",ele);
                logger.warn("JS点击兜底了.....");
                return;
            }
            if(icount>max_count){
                throw new RuntimeException("已经尝试最大失败次数"+max_count+"但仍未找到:"+xpath);
            }
            System.out.println("------icount="+icount);
            Thread.sleep(500);
        }
    }





    public void staleInputStr_handle(String xpath,String text) throws InterruptedException {
        int max_count  = 3;
        int icount=0;
        while(icount<max_count){
            try{
                WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
                ele.sendKeys(text);
                return;
            }catch (StaleElementReferenceException ex){
                icount++;
                logger.warn("已经重试{}次了",icount+1);
                if(icount>max_count){
                    throw new RuntimeException("已经尝试最大次数"+max_count+"但仍未找到:"+xpath);
                }

            }
            Thread.sleep(500);
        }
    }




    public String staleGetText(String xpath) throws InterruptedException {
        int max_count  = 3;
        int icount=0;
        while(icount<max_count){
            try{
                WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
                return ele.getText().trim();
            }catch (StaleElementReferenceException ex){
                icount++;
                logger.warn("已经重试{}次了",icount+1);
                if(icount>max_count){
                    throw new RuntimeException("已经尝试最大次数"+max_count+"但仍未找到:"+xpath);
                }

            }
            Thread.sleep(500);
        }
        return "";
    }


    public WebElement findRealEle(String xpath){
        //把等待和查找分开，清晰可见，推荐
        WebElement realOne = null;
        wait.until(driver->{
            return driver.findElements(By.xpath(xpath)).size()>0;
        });

        //查找
        int count = driver.findElements(By.xpath(xpath)).size();
        for(int i=0;i<count;i++){
            //每次循环重新定位当前下标元素，拿到新鲜DOM引用-这个关键
            WebElement ele = driver.findElements(By.xpath(xpath)).get(i);
            try{
                if(ele.isEnabled()&&ele.isDisplayed()){
                    realOne = ele;
                    break;
                }
            }catch (StaleElementReferenceException ex){
                //捕获过期异常，直接跳过本次，下一轮重新查找
                continue;
            }

        }
        return realOne;
    }



    public WebElement selectOption(String xpath,String optionText){
        WebElement realOne = findRealEle(xpath);
        //1.先等下拉框本身可点击且不被遮挡
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(realOne));
        //2.把元素显示在可见位置，滚动下拉框在合适的位置
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'})",elem);
        try{
            //点开下拉框
            Thread.sleep(500);
            realOne.click();
            System.out.println("下拉框已经被点击了.....");
        }catch (ElementClickInterceptedException | StaleElementReferenceException ex){
            realOne = findRealEle(xpath); //重新定位获取一次元素
            wait.until(ExpectedConditions.elementToBeClickable(realOne));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();",realOne);
            logger.warn("=========JS后续处理了===============");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


        //3.等下拉框出现后再根据文件进行选择
        String expression = "(//li[contains(@class,'el-select_item') and span[contains(text(),'"+optionText+"')]])";
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(expression)));
        //3.选项点击选择
        WebElement ele = wait.until(driver->{
           WebElement option = driver.findElement(By.xpath(expression));
           if(option.isDisplayed()&&option.isEnabled()){
               option.click();
               return option;
           }
           return null;
        });
        return ele;
    }
















}
