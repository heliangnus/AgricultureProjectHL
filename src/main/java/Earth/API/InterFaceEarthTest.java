package Earth.API;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InterFaceEarthTest {
    String captchaCode;
    String captchaId;
    String taskId;
    String procId;
    String idCase;
    String changedID;
    String assignedID;


    InterFaceEarthAPI earthAPI = new InterFaceEarthAPI();


    //受理
    @Test(description="受理",priority = 1,alwaysRun = true)
    public void testHanldCase(){//提取响应传递什么的在test类里面做
        String sql = "select PROC_ID,TASK_ID from erth_union_error where id_error='"+GlobalDefined.globalErrorInfo.getId_error()+"'";
        Object[][] data = EarthUtils.getTestDataEarth(sql,"PROC_ID","TASK_ID"," ");
        procId = data[0][0].toString();
        taskId = data[1][0].toString();


        Response response = earthAPI.handleCase(procId);
        String returnCode = response.getBody().jsonPath().getString("data.Failure[0].returnCode");
        taskId = response.jsonPath().getString("data.Failure[0].data.taskId");



    }


    @Test(description = "编写方案",dependsOnMethods = "testHandleCase",priority = 2)
    public void testadjustCaseStrategy(){
        earthAPI.adjustCaseStrategy();
        System.out.println("编写方案完成");
    }


    @Test(description = "调账方案提交",dependsOnMethods = "testadjustCaseStrategy",priority = 3)
    public void testsubmitStrategy(){
        String sql = "select PROC_ID,TASK_ID from erth_union_error where id_error='"+GlobalDefined.globalErrorInfo.getId_error()+"'";
        Object[][] data = EarthUtils.getTestDataEarth(sql,"PROC_ID","TASK_ID"," ");
        procId = data[0][0].toString();
        taskId = data[1][0].toString();
        Response response = earthAPI.submitStrategy(procId,taskId);
        String returnCode = response.getBody().jsonPath().getString("returnCode");
    }


    @Test(description = "运管初审",dependsOnMethods = "testsubmitStrategy",priority = 4)
    public void testAudit_First(){
        String sql = "select PROC_ID,TASK_ID from erth_union_error where id_error='"+GlobalDefined.globalErrorInfo.getId_error()+"'";
        Object[][] data = EarthUtils.getTestDataEarth(sql,"PROC_ID","TASK_ID"," ");
        procId = data[0][0].toString();
        taskId = data[1][0].toString();
        Response response = earthAPI.Audit_First(taskId,procId);
        String returnCode = response.getBody().jsonPath().getString("returnCode");
        String returnMessage = response.jsonPath().getString("returnMessage");
        Assert.assertEquals(returnCode, "000000");
    }
    @Test(description = "编写脚本前的受理工作",dependsOnMethods = "testAudit_First",priority = 5)
    public void testpreWriteScript(){
        String sql = "select PROC_ID,TASK_ID ,ID_CASE from erth_union_error where id_error='"+GlobalDefined.globalErrorInfo.getId_error()+"'";
        Object[][] data = EarthUtils.getTestDataEarth(sql,"PROC_ID","TASK_ID","ID_CASE");
        taskId = data[0][1].toString();
        procId = data[0][0].toString();
        idCase = data[0][2].toString();

        Response response = earthAPI.preWriteScript(taskId,procId,idCase);

    }

    @Test(description = "编写脚本和保持",dependsOnMethods = "testpreWriteScript",priority = 6)
    public void testwriteScript(){
        String sql = "select PROC_ID,TASK_ID ,ID_CASE from erth_union_error where id_error='"+GlobalDefined.globalErrorInfo.getId_error()+"'";
        Object[][] data = EarthUtils.getTestDataEarth(sql,"PROC_ID","TASK_ID","ID_CASE");
        idCase = data[0][2].toString();
        earthAPI.writeScript(idCase);
    }

}
