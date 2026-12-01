package Earth.Pages;

import Earth.BaseDir.BasePage;
import Earth.Utils.TTFDataManager;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class LoginPage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private static Logger log = LoggerFactory.getLogger(LoginPage.class);

    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        wait = new WebDriverWait(driver, 10);
        System.out.println("wait=========="+wait+" wait 初始化成功...");
    }

    /**
     * @FindBy是先指定元素在哪里，8中方式定位，但真正找元素的是pageFactory还是通过findElement底层方法来找到该元素
     * 并且是懒加载，页面没有加载完全也不会报错，元素刷新了也能自动查找
     * 但前提条件是在父类基类basepage里面构造函数初始化的时候定义好pageFactory，否则不会去找元素.
     */

    @FindBy(xpath="//input[@name='userId']")
    WebElement userName;

    @FindBy(xpath = "//input[@name='txtRem']")
    WebElement password;

    @FindBy(xpath = "//button//span[normalize-space(text()=登录)]")
    WebElement loginBtn;

    public String loginEarth(String uname, String pwd) throws InterruptedException {
        userName.sendKeys(uname);
        password.sendKeys(pwd);
        Thread.sleep(10000);
        loginBtn.click();
        return null;
    }

   // @Step(value="科技经办开始受理单子-----个人负债业务-----")
    public String issueHandle() throws InterruptedException {
       String xpath = "//span[text()='异常账务管理']";
       WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
       actionClick(ele);

       //发起方待办
        String xpath_menu= "//div[text()='发起方待办']";
        WebElement ele_menu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath_menu)));
        actionClick(ele_menu);

        //差错单
        String error_id_xpath = "//label[text()='差错单ID']/following-sibling::div[1]//input";
        WebElement error_ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(error_id_xpath)));
        error_ele.sendKeys(TTFDataManager.Error_ID);

        //查询
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='查询']"))).click();

        //受理
        String handle_btn_xpath = "//div[@class='el-table__fixed-body']//tr[1]/td[last()]//span[text()='受理']";
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(handle_btn_xpath))).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='el-message-box']/button[2]"))).click();


        /**
         * 编辑方案点击，对于2个元素，其中一个是隐藏的定位显示的元素
         */

        WebElement solutionBtn = findRealEle("//span[text()='编制方案']");
        solutionBtn.click();

        //新增方案
        String xpath_solutionAdd = "//span[text()='新增方案']";
        WebElement addElement = findRealEle(xpath_solutionAdd);
        //滚动scolle
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'})", addElement);

        //点击
        wait.until(ExpectedConditions.elementToBeClickable(addElement));
        clickEleTry(addElement);

        //描述
        String xpath_desc = "(//div[text='非调账类']/parent::div/following-sibling::div)[1]//tr[@class='el-table']/td[1]//textarea)[1]";
        findRealEle(xpath_desc).sendKeys("this is first solution");
        //参与方
        String xpath_attender = "//div[text()='非调账类']/parent::div/following-sibling::div[1]//tr[@class='el-table']/td[2]//input";


        //选择个人负债业务-借记卡
        selectOption(xpath_attender,"个人负债业务-借记卡");

        //保存
        String xpath_save = "//div[text()='非调整类']/parent::div/following-sibling::div[1]//tbody/tr[last()]//button[1]";
        findRealEle(xpath_save).click();

        //异常原因，优化系统
        String referenceCustomerAccount = "(//label[text()='调账涉及客户账']/following::input[@class='el-radion' and @value='0'])[1]";
        WebElement ele_ref_customer = driver.findElement(By.xpath(referenceCustomerAccount));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'})", ele_ref_customer);
        ((JavascriptExecutor)driver).executeScript("arguments[0].click()", ele_ref_customer);

        //提交
        String xpath_submit = ".dialog-footer button";
        WebElement submit_ele = driver.findElement(By.cssSelector(xpath_submit));
        wait.until(ExpectedConditions.elementToBeClickable(submit_ele));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'})", submit_ele);
        Thread.sleep(10000);
        safeClick_Thread(driver,submit_ele);
        submit_ele.click();
        logger.info("等待10秒提交，避免出错....提交已经完成....");
        return null;


    }


    //@Step(value="科技经办受理组合支付的单子")
    public void handle_zhuhezhifuCase() throws InterruptedException {
        String xpath = "//span[text()='异常账务管理']";
        WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        actionClick(ele);

        //发起方待办
        String xpath_menu= "//div[text()='发起方待办']";
        WebElement ele_menu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath_menu)));
        actionClick(ele_menu);

        //差错单
        String error_id_xpath = "//label[text()='差错单ID']/following-sibling::div[1]//input";
        WebElement error_ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(error_id_xpath)));
        error_ele.sendKeys(TTFDataManager.Error_ID);

        //查询
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='查询']"))).click();

        //受理
        String handle_btn_xpath = "//div[@class='el-table__fixed-body']//tr[1]/td[last()]//span[text()='受理']";
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(handle_btn_xpath))).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='el-message-box']/button[2]"))).click();


        /**
         * 编辑方案点击，对于2个元素，其中一个是隐藏的定位显示的元素
         */

        WebElement solutionBtn = findRealEle("//span[text()='编制方案']");
        solutionBtn.click();

        //新增方案
        String xpath_solutionAdd = "//span[text()='新增方案']";
        WebElement addElement = findRealEle(xpath_solutionAdd);
        //滚动scolle
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'})", addElement);


        //调账账号
        String adjust_acco = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[1]//input";
        staleInputStr_handle(adjust_acco,"02100053200001864");
        //借贷方向
        String credit_direct = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[2]//input";
        selectOption(credit_direct,"贷");
        //红蓝紫
        String red_blue = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[3]//input";
        selectOption(red_blue,"红字");
        //调账金额
        String adjust_amount = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[4]//input";
        staleInputStr_handle(adjust_amount,"100");

        //币种
        String currency = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[5]//input";
        staleInputStr_handle(currency,"CNY");

        //参与方
        String part_in_xpath = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[6]//input";
        selectOption(part_in_xpath,"个人负债业务-借记卡");
        //调分户
        String adjust_distruct_xpath = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[7]//input";
        selectOption(adjust_distruct_xpath,"是");
        //调分类
        String adjust_class_xpath = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[8]//input";
        selectOption(adjust_class_xpath,"否");
        //调ifar
        String adjust_ifar_xpath = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[9]//input";
        //移动到可见位置
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(adjust_ifar_xpath)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'})", element);
        selectOption(adjust_ifar_xpath,"是");

        //产品号
        String product_xpath = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[12]//input";
        staleInputStr_handle(product_xpath,"13232342423422342432");
        //账户类型
        String account_type_xpath = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[14]//input";
        //移动到可见位置
        WebElement account_ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(account_type_xpath)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'})", account_ele);
        selectOption(account_type_xpath,"卡号");

        //调PDS交易码
        String pds_account_xpath = "//div[text()='调账类']/parent::div/parent::div/div[3]/div[3]/table//tr[last()]/td[15]//input";
        staleInputStr_handle(pds_account_xpath,"z000");
        //保存脚本
        String save_btn_xpath = "";
        WebElement btn_ele = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(save_btn_xpath)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click()", btn_ele);

        //提交
        String xpath_submit = ".dialog-footer button";
        WebElement submit_ele = driver.findElement(By.cssSelector(xpath_submit));
        wait.until(ExpectedConditions.elementToBeClickable(submit_ele));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'})", submit_ele);
        Thread.sleep(10000);
        safeClick_Thread(driver,submit_ele);
        submit_ele.click();
        logger.info("等待10秒提交，避免出错....提交已经完成....");





    }





    public void login_out_page(){
        String image_xpath = "//img[@class='headPortrait']";
        WebElement image_ele = findRealEle(image_xpath);
        actionClick(image_ele);
        String login_out_xpath = "//span[text()='退出登录']";
        WebElement logout = driver.findElement(By.xpath(login_out_xpath));
        wait.until(ExpectedConditions.visibilityOf(logout));
        logout.click();
    }


    public WebElement findRealEle(String xpath){
        //把等待和查找分开,清晰可见，推荐
        WebElement realOne = null;
        wait.until(driver ->{
            return driver.findElements(By.xpath(xpath)).size()>0;
        });
        //查找
        List<WebElement> eles = driver.findElements(By.xpath(xpath));
        System.out.println(eles.size());
        for(WebElement ele : eles){
            System.out.println("===="+ele.isDisplayed()+"==="+ele.isEnabled());
            if(ele.isDisplayed()&&ele.isEnabled()){
                realOne = ele;
                break;
            }
        }
        return realOne;
    }


    /**
     * 这个是标准写法
     *
     */
    public WebElement selectOption(String xpath,String optionText){
        WebElement realOne = findRealEle(xpath);
        //1. 先等下拉框本身可点击且不被遮挡
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(realOne));
        //2.把元素显示在可见位置，滚动下拉框在合适的位置
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'})", elem);
        try{
            //点开下拉框
            realOne.click();
            System.out.println("下拉框已经被点击了......");
        }catch(ElementClickInterceptedException ex){
            ((JavascriptExecutor)driver).executeScript("arguments[0].click()", elem);
        }


        //3.等下拉框出现后再根据文件内容进行选择
        String expression = "(//li[contains(@class,'el-select-dropdown__item') and span[contains(text(),'"+optionText+"')]])[last()]";
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(expression)));
        //3.选项点击选择
        WebElement ele = wait.until(driver ->{
            WebElement option = driver.findElement(By.xpath(expression));
            if(option.isDisplayed()&&option.isEnabled()){
                option.click();
                return option;
            }
           return null;
        });
        return ele;
    }


    public static Boolean retryExecute(int tryCounts,int interval,Runnable task) throws InterruptedException {
        int count = 0;
        while(count<=tryCounts){
           try{
               task.run();
               return true;
           }catch(WebDriverException ex){
               count++;
               System.out.println("第"+count+"次重试，异常："+ex.getMessage());
           }
           if(count>tryCounts){
               return false;
           }
           interval(interval);
        }
        return false;
    }

    public static void interval(int interval) throws InterruptedException {
        Thread.sleep(interval);
    }


    public void actionClick(WebElement element){
        new Actions(driver).moveToElement(element).click().perform();

    }




    //------防重复点击/点击兜底截图
    private static long lastOperateTime = 0;
    private static final long LIMIT_INTERVAL =  800;
    public static boolean isAllowOperate(){
        long now = System.currentTimeMillis();
        if(now - lastOperateTime > LIMIT_INTERVAL){
            lastOperateTime = now;
            return true;
        }
        System.out.println("拦截重复点击：操作时间间隔过短....");
        return false;
    }



    //安全点击：防重复+自动重试+失败降级Action点击...
    public static void safeClick_Thread(final WebDriver driver,final WebElement element) throws InterruptedException{
        if(!isAllowOperate()){
            return;//拦截重复点击速度快
        }

        Runnable clickTask = new Runnable() {
            public void run() {
                try{
                    element.click();
                    System.out.println("按钮被点击了......");
                }catch (WebDriverException ex){
                    Actions action = new Actions(driver);
                    action.moveToElement(element).click().perform();
                }
            }
        };
        //传入任务执行
        boolean result = retryExecute(3,500,clickTask);
        if(!result){
            throw new InterruptedException("元素点击多次重试后仍然失败");
        }
    }




    public void staleClick_handle(String xpath) throws InterruptedException {
        int max_count = 3;
        for(int icount=0;icount<max_count;icount++){
            WebElement ele = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
            try{
                wait.until(ExpectedConditions.elementToBeClickable(ele));
                ele.click();
                return;
            }catch(StaleElementReferenceException ex){
                logger.warn("已经重试{}次了",icount+1);
            }catch(TimeoutException ex){
                //优先原生点击，失败之后进行JS兜底
                logger.warn("等待元素可见/可点击超时,重试{}",icount+1);
                JavascriptExecutor js = (JavascriptExecutor)driver;
                js.executeScript("arguments[0].click()", ele);
                logger.warn("JS兜底点击了....");
                return;
            }
            if(icount>max_count){
                throw new RuntimeException("已经尝试最大次数"+max_count+"但仍未找到该元素"+xpath);
            }
            System.out.println("-----count==="+icount);
            Thread.sleep(500);
        }
    }



    public void staleInputStr_handle(String xpath,String text) throws InterruptedException {
        int max_count = 3;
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
                    throw new RuntimeException("已经尝试最大次数"+max_count+"但仍未找到"+xpath);
                }
                Thread.sleep(500);
            }

        }

    }





}
