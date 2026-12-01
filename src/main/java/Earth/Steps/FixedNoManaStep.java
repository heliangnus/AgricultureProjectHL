package Earth.Steps;

import Earth.BaseDir.DriverManager;
import Earth.Pages.FixedNoCucumberPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class FixedNoManaStep {
    private WebDriver driver = DriverManager.getWebDriverOnly();
    private WebDriverWait wait = new WebDriverWait(driver, 10);

    public FixedNoCucumberPage fixedNoCucumberPage = new FixedNoCucumberPage(driver);


    /**
     * 内部账务管理-外部专户尾号审批流程
     *
     */

    @When("点击内部账户管理和待办任务在尾号输入 {string} 和点击查询")
    public void clickFixedNoInputStr(String taskId) throws InterruptedException {
        fixedNoCucumberPage.clickFixedNoInputStrPage(taskId);
    }


    @And("在选中的待处理记录点击处理")
    public void clickHandle() throws InterruptedException {
        fixedNoCucumberPage.clickHandlePage();
    }


    @And("在处理页面选择审核同意和在意见输入 {string} 和点击提交")
    public void auditAgreeProcess(String comments) throws InterruptedException {
        fixedNoCucumberPage.auditAgreeProcessPage(comments);
    }


    @Then("预增新增提交成功")
    public void insertSuccess(){
        fixedNoCucumberPage.insertSuccessPage();
    }


    @And("点击提交按钮")
    public void clickSubmit() throws InterruptedException {
        fixedNoCucumberPage.clickSubmitPage();
    }


    @When("点击内部账户管理和管理单查询")
    public void switchToLogCheck() throws InterruptedException {
        fixedNoCucumberPage.switchToLogCheckPage();
    }



    @And("在管理类型选择 {string} 和尾号输入 {string} 和操作类型选择 {string} 和点击查询")
    public void caseNoLogCheck(String caseType,String caseNo,String operType) throws InterruptedException {
        fixedNoCucumberPage.caseNoLogCheckPge(caseType,caseNo,operType);
    }



    @Then("在结束时间有日期更新")
    public void finishAuditProcess() throws InterruptedException {
        String text = fixedNoCucumberPage.finishAuditProcessPage();
        System.out.println(text);
        Assert.assertNotNull(text,"审核过程未完成");//为空则提示审核未完成...
    }



}
