package Earth.Pages;

import Earth.BaseDir.BasePage;
import io.cucumber.java.et.Ja;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class TaskHandleCucumberPage extends BasePage {
    private static WebDriver driver;
    private static WebDriverWait wait;

    public static int MAX_TRY = 3;

    private static Logger logger = LoggerFactory.getLogger(TaskHandleCucumberPage.class);

    public TaskHandleCucumberPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10);
    }



    //待办任务-输入调账单-处理
    public void common_handle_case(String caseNo){
        String xpath = "//span[text()='业务申请调账']";
        //多次尝试-wait等待方法--重新定位获取元素
        staleClick(3,driver,xpath);

        String toDoMenu_xpath = "//div[@title='业务申请调账']/parent::div/following-sibling::ul//span[text()='待办任务']";
        staleClick(3,driver,toDoMenu_xpath);


        String inputCase_xpath = "//label[contains(text(),'调账单ID')]/following-sibling::div[1]/div/input";

        staleInputStr(3,driver,inputCase_xpath,caseNo);
        String search_xpath = "//button//span[text()='查询']";
        staleClick(3,driver,search_xpath);

        String handle_xpath = "//span[text()='处理']";
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(handle_xpath)));//等待加载到DOM
        List<WebElement> eles = driver.findElements(By.xpath(handle_xpath));
        for(WebElement ele : eles){
            if(ele.isDisplayed()&&ele.isEnabled()){
                ele.click();
                break;
            }
        }


    }




    public void clickInsertOACScriptBtn(){
        //新增脚本--开放通用调账(OAC_ACTG_ADJ_ACC)
        logger.info("clickInsertOACScriptBtn=============");
        String insert_script_xpath = "(//span[text()='新增脚本'])[1]";
        WebElement insert_ele = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(insert_script_xpath)));
        try{
            insert_ele.click();
        }catch(StaleElementReferenceException e){
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", insert_ele);
            System.out.println("JS方式点击了元素");
        }
    }



    public void inputFirstPartInfoOACScript(String contract_flag,String province,String accountBank,String currency){
        //合约产生标识
        logger.info("inputFirstPartInfoOACScript=============");
        String contract_flag_xpath = "//div[@class='queryForm right']//tr[@class='el_row'][last()]/td[3]//input";
        WebElement contract_flag_ele = findRealOneStale("xpath", contract_flag_xpath);
        contract_flag_ele.sendKeys(contract_flag);

        //省市代码
        String province_xpath = "//div[@class='queryForm right']//tr[@class='el_row'][last()]/td[4]//input";
        WebElement province_ele = findRealOneStale("xpath", province_xpath);
        province_ele.sendKeys(province);

        //账务行部
        String accountBank_str = "//div[@class='queryForm right']//tr[@class='el_row'][last()]/td[5]//input";
        WebElement accountBank_ele = findRealOneStale("xpath", accountBank_str);
        accountBank_ele.sendKeys(accountBank);
        //货币代码
        String currrency_str = "//div[@class='queryForm right']//tr[@class='el_row'][last()]/td[6]//input";
        WebElement currency_ele = findRealOneStale("xpath", currrency_str);
        currency_ele.sendKeys(currency);


    }



    public void inputSecondPartInfoOACScript(String productLine,String productGroup,String productNo,String accountPro){
        //产品线
        logger.info("inputSecondPartInfoOACScript=============");
        String productLine_str = "//div[@class='queryForm right']//tr[@class='el_row'][last()]/td[7]//input";
        WebElement productLine_ele = findRealOneStale("xpath", productLine_str);
        productLine_ele.sendKeys(productLine);

        //产品组
        String productGroup_str = "//div[@class='queryForm right']//tr[@class='el_row'][last()]/td[8]//input";
        WebElement productGroup_ele = findRealOneStale("xpath", productGroup_str);
        productGroup_ele.sendKeys(productGroup);

        //产品号
        String productNo_str = "//div[@class='queryForm right']//tr[@class='el_row'][last()]/td[9]//input";
        WebElement productNo_ele = findRealOneStale("xpath", productNo_str);
        productNo_ele.sendKeys(productNo);

        //财会产品代码
        String accountPro_str = "//div[@class='queryForm right']//tr[@class='el_row'][last()]/td[10]//input";
        WebElement accountPro_ele = findRealOneStale("xpath", accountPro_str);
        accountPro_ele.sendKeys(accountPro);
    }


    public void inputThirdPartInfoOACScript(String scriptType,String contact_no,String transType,String moneyType,String codBalType){
        //合约选择
        //调账类脚本-脚本类型下拉框
        logger.info("inputThirdPartInfoOACScript=============");
        String select_scriptType_contract = "//div[@class='queryForm right']//tr[@class='el_row'][last()]//input[@placeholder='请选择']";
        //选择下拉框具体值-合约
        selectRealOption("xpath",select_scriptType_contract,scriptType);
        //合约号
        String contract_no_str = "//div[@class='queryForm']//tr[last()/td[12]//input";
        WebElement contract_no_ele = findRealOneStale("xpath", contract_no_str);
        contract_no_ele.sendKeys(contact_no);


        //先转标识
        String select_TransType_str = "(//div[@class='queryForm right']//[last()]//input[@placeholder='请选择'])[2]";
        selectRealOption("xpath",select_TransType_str,transType);

        //现金
        String select_MoneyType_str = "(//div[@class='queryForm right']//[last()]//input[@placeholder='请选择'])[3]";
        selectRealOption("xpath",select_MoneyType_str,moneyType);

        //余额类型
        String codBalType_str = "";
        //选择下拉框具体指
        WebElement codBalType_ele = driver.findElement(By.xpath(codBalType_str));
        codBalType_ele.sendKeys(codBalType);
        //需要下拉框选中输入值19110的DIV点击才能输入该值
        String value_div = "//div[contains(@class,'el-select-dropdown')]//li[contains(@class,'el-select') and span(text()='19110')]";
        wait.until(driver->{
            List<WebElement> div_list = driver.findElements(By.xpath(value_div));
            for(WebElement div:div_list){
                if(div.isDisplayed()&&div.isEnabled()){
                    div.click();
                    return div;
                }
            }
            return null;
        });
    }


    public void inputFourPartInfoOACScript(String ind_actg_drec,String ind_red_bule,String adjust_amount,String ind_adj_bal
    ,String ind_adj_cls,String ind_ntf_ifar,String cod_actg_apr){
        logger.info("inputFourPartInfoOACScript=============");
        //记账方向
        String ind_actg_drec_str = "(//div[@class='queryForm right']//[last()]//input[@placeholder='请选择'])[5]";
        selectRealOption("xpath",ind_actg_drec_str,ind_actg_drec);

        //红蓝字
        String ind_red_bule_str = "(//div[@class='queryForm right']//[last()]//input[@placeholder='请选择'])[6]";
        selectRealOption("xpath",ind_red_bule_str,ind_red_bule);

        //调账金额
        String adjust_amount_str = "(//div[@class='queryForm right']//[last()]//input[@placeholder='请选择'])[7]";
        selectRealOption("xpath",adjust_amount_str,adjust_amount);

        //调分类
        String ind_adj_cls_str = "(//div[@class='queryForm right']//[last()]//input[@placeholder='请选择'])[8]";
        selectRealOption("xpath",ind_adj_cls_str,ind_adj_cls);

        //核算操作码
        String cod_actg_apr_str = "(//div[@class='queryForm right']//[last()]//td[23]/input";
        WebElement cod_actg_apr_ele = findRealOneStale("xpath",cod_actg_apr_str);
        cod_actg_apr_ele.sendKeys(cod_actg_apr);

        

    }


    public void inputFivePartInfoOACScript(String cod_brch_ou,String startTime,String endTime,String adjust_desc,String idShard){
        logger.info("inputFivePartInfoOACScript=============");
        //交易行部
        String cod_brch_ou_sr = "(//div[@class='queryForm right']//[last()]//td[24]/input";
        WebElement  cod_brch_ou_ele = findRealOneStale("xpath",cod_brch_ou_sr);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});",cod_brch_ou_ele);
        cod_brch_ou_ele.sendKeys(cod_brch_ou);


        //起始时间
        String startTime_str = "(//div[@class='queryForm right']//[last()]//input[@placeholder='选择日期'])[2]";
        WebElement startTime_ele = findRealOneStale("xpath",startTime_str);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});",startTime_ele);
        startTime_ele.sendKeys(startTime);
        System.out.println("startTime_ele:"+startTime);


        //调账说明
        String adjust_desc_str = "//div[@class='queryForm right']//[last()]//td[28]/input";
        WebElement adjust_desc_ele = findRealOneStale("xpath",adjust_desc_str);
        adjust_desc_ele.sendKeys(adjust_desc);

        //idSHARD
        String idShard_str = "//div[@class='queryForm right']//[last()]//td[29]/input";
        WebElement idShard_ele = findRealOneStale("xpath",idShard_str);
        idShard_ele.sendKeys(idShard);


    }


    public  void clickSaveBtnPage(){
        //保存脚本
        String save_sript_str = "//div[@class='queryForm right']//[last()]//td[31]/button[1]";
        WebElement save_script_ele = findRealOneStale("xpath",save_sript_str);
        save_script_ele.click();
    }





    public String checkInsertOACScript(){
        //最后一行记录的保存按钮的文字为编辑  则代表保存成功

        throw new RuntimeException("获取文本重试耗尽");
    }


    /**
     *
     *
     *
     * 审核调账单的流程从这里开始
     * @return
     */
    public void processHandling(String caseNo){
        String xpath = "//span[text()='业务申请调账']";
        staleClick(3,driver,xpath);

        //单子尝试从新建的流程获取
        caseNo = "EARTH14234234234";
        String toDoMenu_xpath = "//div[@title='业务申请调账']/parent::div/following-sibling::ul//span[text()='待办任务']";
        staleClick(3,driver,toDoMenu_xpath);

        String inputCase_xpath = "//label[contains(text(),'调账单')]/following-sibling::div[1]/input";

        staleInputStr(3,driver,inputCase_xpath,caseNo);

        String search_xpath = "//button//span[text()='查询']";
        staleClick(3,driver,search_xpath);

        String handle_xpath = "//span[text()='处理']";
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(handle_xpath)));
        List<WebElement> eles = driver.findElements(By.xpath(handle_xpath));
        for(WebElement ele:eles){
            if(ele.isDisplayed()&&ele.isEnabled()){
                ele.click();
                System.out.println("按钮被点击了.."+ele.getText());
                break;
            }
        }
    }



    //审核流程中点击输入同意和输入意见
    public void inputAgreeAndCommentsPage(String comment_str) throws InterruptedException {
        String agree_xpath = "//div[@role='radiogroup']//label[1]//span[@class='el-readion_inner']";
        WebElement agree_ele = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(agree_xpath)));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();",agree_ele);
        //意见
        String comments = "//textarea";
        WebElement comments_ele = driver.findElement(By.xpath(comments));
        comments_ele.sendKeys(comment_str);
        Thread.sleep(8000);

        //提交
        String submit_xpath = "//span[text()='提交']/parent::button";
        WebElement submit_ele = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(submit_xpath)));
        submit_ele.click();
        Thread.sleep(8000);
        System.out.println("审核通过=====================");

    }



    public void clickInsertVCBATScriptBtnPage(){
        logger.warn("========信用卡开放分户调账vc_bat_adj_reg_perp");
        String insert_btn_xpath = "(//span[text()='新增脚本'])[2]";
        WebElement insert_btn_ele = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(insert_btn_xpath)));
        try{
            insert_btn_ele.click();
        }catch (ElementClickInterceptedException e){
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();",insert_btn_ele);
            System.out.println("JS方式执行新增脚本.....");
        }




    }

    public void insertfirstInfoVCBATScriptPage(String distributed_key,String account_no,
                                               String adjust_date,String adjust_method){
        //分片键
        String distributed_key_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[1]//input";
        WebElement distributed_key_ele = findRealOneStale("xpath",distributed_key_xpath);
        distributed_key_ele.sendKeys(distributed_key);
        //账户
        String account_no_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[2]//input";
        WebElement account_no_ele = findRealOneStale("xpath",account_no_xpath);
        account_no_ele.sendKeys(account_no);

        //调账日期
        String adjust_date_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[3]//input";
        WebElement adjust_date_ele = findRealOneStale("xpath",adjust_date_xpath);
        adjust_date_ele.sendKeys("2026-05-20");



        //调账方式
        String adjust_method_xpath ="//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[5]//input";
        selectRealOption("xpath",adjust_method_xpath,"按切片编号");


    }


    public void inputsecodINforVCBATScriptPage(String adjust_area,String issue_handle,String amount_adjust,String send_msg,String record_keep,String adjust_flag){
        //调账账户范围
        String adjust_area_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[6]//input[@placeholder='请选择']";
        selectRealOption("xpath",adjust_area_xpath,"交易账户");
        //借贷方余额不足处理
        String issue_handle_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[7]//input[@placeholder='请选择']";
        selectRealOption("xpath",issue_handle_xpath,"报错");

        //是否发送短信
        String send_msg_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[8]//input[@placeholder='请选择']";
        selectRealOption("xpath",send_msg_xpath,"发送");

    }

    public void inputthirdINforVCBATScriptPage(String transaction,String noExpire,String direction,String amount){
        //周末-未到期
        String noExpire_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[10]//input[@placeholder='请选择']";
        selectRealOption("xpath",noExpire_xpath,transaction);
        //调账方向
        String direction_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[11]//input[@placeholder='请选择']";
        selectRealOption("xpath",direction_xpath,transaction);
        //调账金额
        String amount_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[12]//input[@placeholder='请选择']";
        WebElement amount_ele = findRealOneStale("xpath",amount_xpath);
        amount_ele.sendKeys(amount);
    }


    public  void clickVCBATScriptSaveBtnPage() throws InterruptedException {
        String save_btn_xpath = "(//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]/td[27]//button[1])[2]";
        WebElement save_btn_ele = findRealOneStale("xpath",save_btn_xpath);
        Thread.sleep(50000);
        save_btn_ele.click();
        ((JavascriptExecutor)driver).executeScript("argument[0].click();", save_btn_ele);
        new Actions(driver).moveToElement(save_btn_ele).click().perform();

    }


    public String checkVCBAScriptResultPage(){
        String save_btn_span_xpath = "//div[contains(text(),'VC_BAT')]/parent::div/following-sibling::div//tbody//tr[last()]//button[1]//span//span";
        WebElement save_btn_span_ele = findRealOneStale("xpath",save_btn_span_xpath);
        return save_btn_span_ele.getText();
    }



    public void click_insert_btn(String xpath){
        WebElement insert_noneAdjust_btn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        try{
            insert_noneAdjust_btn.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor)driver).executeScript("argument[0].click();", insert_noneAdjust_btn);
            System.out.println("JS方式点击了新增脚本按钮");
        }
    }










    /**
     *
     * @param path
     * @param xpath
     * @param optionText
     * @return
     */
    public WebElement selectRealOption(String path,String xpath,String optionText){
        //1.获取真正的元素，去掉赢藏元素
       WebElement element = findRealOneStale(path,xpath);
       //2.等待一段时间加载，元素可点击且不被遮挡
       wait.until(ExpectedConditions.elementToBeClickable(element));
       //3.展示在视口位置
       ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
       //4.点击展示下拉框
       wait.until(driver->{
          List<WebElement> elements = driver.findElements(
                  By.xpath("//li[contains(@class,'el-select-dropdown_item')]//span[text()='"+optionText+"']"));
                for(WebElement ele : elements) {
                    ele.click();
                    return ele;
                }
                return null;
       });
       return null;
   }










    public static void staleClick(int tryCount,WebDriver driver,String xpath){
        for(int i=0;i<tryCount;i++){
            try{
                WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
                wait.until(ExpectedConditions.elementToBeClickable(element)).click();
                return;
            }catch (StaleElementReferenceException ex){
                logger.warn("重试第{}次，locator:{}",i+1,xpath);
            }
            if(i>MAX_TRY){
                throw new RuntimeException("已经重试最大次数"+MAX_TRY+"但仍未找到该元素:"+xpath);

            }
            try{
                Thread.sleep(500);
            }catch (InterruptedException ex){
                Thread.currentThread().interrupt();
            }
        }
    }


    public static void staleInputStr(int tryCount, WebDriver driver, String xpath, String text){
        for(int i=0;i<tryCount;i++){
            try{
                WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
                wait.until(ExpectedConditions.elementToBeClickable(element)).sendKeys(text);
                return;
            }catch (StaleElementReferenceException ex){
                logger.warn("重试第{}次，locator:{}",i+1,xpath);
            }
            if(i>MAX_TRY){
                throw new RuntimeException("已经重试最大次数"+MAX_TRY+"但仍未找到该元素:"+xpath);

            }
            try{
                Thread.sleep(500);
            }catch (InterruptedException ex){
                Thread.currentThread().interrupt();
            }
        }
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




}
