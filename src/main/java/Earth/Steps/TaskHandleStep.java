package Earth.Steps;

import Earth.BaseDir.DriverManager;
import Earth.Pages.TaskHandleCucumberPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TaskHandleStep {
    private WebDriver driver = DriverManager.getWebDriverOnly();
    private TaskHandleCucumberPage taskHandleCucumberPage = new TaskHandleCucumberPage(driver);

    @When("点击业务申请调账和点击待办任务和在调账单ID输入 {string} 和点击查询和点击处理按钮")
    public void handleCaseNoBtn(String caseNo) {
        taskHandleCucumberPage.common_handle_case(caseNo);
    }


    @And("在开放通用调账OAC_ACTG_ADJ_ACC点击新增脚本")
    public void clickInsertOACScriptBtn(){
        taskHandleCucumberPage.clickInsertOACScriptBtn();
    }

    @And("脚本处输入合约产生标识 {string} 和省市代码输入 {string} 和账户行部输入 {string} 和货币代码输入 {string}")
    public void inputFirstPartInfoOACScript(String contract_flag,String province,String accountBank,String currrency){
        taskHandleCucumberPage.inputFirstPartInfoOACScript(contract_flag,province,accountBank,currrency);
    }


    @And("在产品组输入 {string} 和产品组输入 {string} 和产品号输入 {string} 和财会产品代码输入 {string}")
    public void inputSecondPartInfoOACScript(String productLine,String productGroup,String productNo,String accountPro){
        taskHandleCucumberPage.inputSecondPartInfoOACScript(productLine,productGroup,productNo,accountPro);
    }


    @And("在记账方向选择 {string} 和红蓝字选择 {string} 和调账金额输入 {string} 和调分户选择 {string} 和调分类选择 {string} 和调IFAR选择 {string} 和核算操作码输入 {string}")
    public void inputFourPartInfoOACScript(String ind_actg_drec,String ind_red_bule,String adjust_amount,String ind_adj_bal
     ,String ind_adj_cls,String ind_ntf_ifar,String cod_actg_apr){
        taskHandleCucumberPage.inputFourPartInfoOACScript(ind_actg_drec, ind_red_bule, adjust_amount, ind_adj_bal, ind_adj_cls, ind_ntf_ifar, cod_actg_apr);
    }


    @And("在交易行部输入 {string} 和起始时间输入 {string} 和结束时间输入 {string} 和调账说明输入 {string} 和idSHARE输入 {string}")
     public void inputFivePartInfoOACScript(String cod_brch_ou,String startTime,String endTime,String adjust_desc,String idShard){
        taskHandleCucumberPage.inputFivePartInfoOACScript(cod_brch_ou,startTime,endTime,adjust_desc,idShard);
    }


    @And("点击保存脚本")
    public void clickSaveBtn(){
        taskHandleCucumberPage.clickSaveBtnPage();
    }


    @Then("开放通用调账OAC_ACTG_ADJ_ACC新建成功")
    public void checkInsertOACScript() throws InterruptedException {
        Thread.sleep(10000);
        String text = taskHandleCucumberPage.checkInsertOACScript();
    }

    @When("在定期开放分户调账OPDS_DPIT_ADJ_ACC点击新增脚本")
    public void clickInsertOPDSScriptBtn(){
        //taskHandleCucumberPage.clickIn
    }









}
