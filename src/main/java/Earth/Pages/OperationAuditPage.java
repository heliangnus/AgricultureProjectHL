package Earth.Pages;

import Earth.BaseDir.BasePage;
import Earth.BaseDir.LogoutAble;
import Earth.Utils.TTFDataManager;
import Earth.Utils.TTFMangerFastJson;
import Earth.Utils.ToolsUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class OperationAuditPage extends BasePage implements LogoutAble {
    private WebDriver driver;
    private WebDriverWait wait;
    private ToolsUtil toolsUtil;


    public OperationAuditPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10);
        this.toolsUtil = new ToolsUtil(driver);
    }


   // @Step(value="运管部登录差错平台...")
    public void login_operation_audit(String uname,String pwd) throws InterruptedException {
        toolsUtil.sendkeysByBase("xpath","//*[@placeholder='请收入用户号']",uname);
        toolsUtil.sendkeysByBase("xpath","//*[@placeholder='密码']",pwd);

        Thread.sleep(10000);
        toolsUtil.clickButtonByBse("xpath","//span[contains(text(),'登录')]");
    }


    public String login(String uname,String pwd) throws InterruptedException {
        toolsUtil.sendkeysByBase("xpath","//*[@placeholder='请收入用户号']",uname);
        toolsUtil.sendkeysByBase("xpath","//*[@placeholder='密码']",pwd);

        Thread.sleep(10000);
        toolsUtil.clickButtonByBse("xpath","//span[contains(text(),'登录')]");
        String msg = toolsUtil.findTextByLocator("//div[@id='msginfo']");
        return msg;
    }


    //@step(value="运管部审核调账方案通过...")
    public void oper_audit() throws InterruptedException {
        String xpath = "//span[text()='异常账务管理']";
        WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        actionClick(ele);

        String xpath_menu = "//span[text()='运管部待办']";
        WebElement ele_menu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath_menu)));
        actionClick(ele_menu);

        //差错单ID
        String error_id_xpath = "//label[text()='差错单ID']/following-sibling::div[1]//input";
        WebElement error_ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(error_id_xpath)));
        error_ele.sendKeys(TTFDataManager.Error_ID);

        //查询
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath_menu)));

        //审核方案按钮
        String xpath_audit = "//span[text()='审核方案']";
        WebElement auti_btn = findRealOneStale("xpath",xpath_audit);
        wait.until(ExpectedConditions.elementToBeClickable(auti_btn)).click();


        //全屏加载器存在，导致点击失败，得等加载罩消失才行
        By loadingMaskBy = By.className("loading-mask");
        wait.until(ExpectedConditions.visibilityOfElementLocated(loadingMaskBy));

        //再定位找到该单选框，同意点击
        String xpath_agree = "//span[text()='同意']/preceding-sibling::span[1]/parent::label";
        WebElement ele_agree = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath_agree)));


        //滚动条移动到中间位置
        ((JavascriptExecutor)driver).executeScript("agruments[0].scrollIntoView({block:'center',behaviour:'smooth'})",ele_agree);
        Thread.sleep(300);
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();",ele_agree);


        //意见
        String xpath_comments = "//label[text()='意见']/following-sibling::div//textarea";
        WebElement comments_ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath_comments)));
        comments_ele.sendKeys("agreedddddd");

        //提交
        String xpath_submit = "button.el-button==primary span";
        WebElement subbmit = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(xpath_submit)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();",subbmit);



    }






    public void actionClick(WebElement ele){
        new Actions(driver).moveToElement(ele).click().perform();
    }

    public WebElement findRealOneStale(String path,String xpath){
        By realBy;
        if(path.equalsIgnoreCase("xpath")){
            realBy = By.xpath(xpath);
        }else if(path.equalsIgnoreCase("css-selector")){
            realBy = By.cssSelector(xpath);
        }else{
            realBy = null;
        }

        wait.until(driver ->{
            wait.until(ExpectedConditions.presenceOfElementLocated(realBy));
            return driver.findElements(realBy).size()>0;
        });


        //查找元素
        WebElement realOne = null;
        int size = driver.findElements(realBy).size();
        for(int i=0;i<size;i++){
            WebElement ele = driver.findElements(realBy).get(i);
            wait.until(ExpectedConditions.presenceOfElementLocated(realBy));
            if(ele.isEnabled()){
                realOne = ele;
                break;
            }
        }
        return realOne;
    }


    @Override
    public void logout_pate() {

    }
}
