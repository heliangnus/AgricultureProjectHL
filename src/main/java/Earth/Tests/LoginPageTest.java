package Earth.Tests;

import Earth.BaseDir.BaseTest;
import Earth.Pages.LoginPage;
import Earth.Pages.OperationAuditPage;
import org.testng.annotations.Test;

//@Epic(value="查错平台全流程测试")
//@Feature(value="差错平台从受理处理直至关单全流程测试")
@Test(singleThreaded = true)
public class LoginPageTest extends BaseTest {
    private LoginPage loginPage;
    private OperationAuditPage operationAuditPage;


    /*
      运管经办--ycy
      运管审核--2222222222
      科技经办-受理-写调账脚本
      科经审核-审核脚本
      科经经办-审核脚本
      科技经办-变更单三步
     */


   // @Story(value="测试登录功能")
    @Test(description = "科技经办受理单子",priority = 1)
    public void testLogin() {
        loginPage = new LoginPage(driver);
        try{
            //科技经办受理单子---个人负债业务
            String uname = "111111111";
            String pwd = "Meath123!";
            loginPage.loginEarth(uname,pwd);
            loginPage.issueHandle();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    //@Story(value="运管经办登录审核登录页面-审核调账方案")
    @Test(description = "运管经办登录审核页面-审核调账方案",priority = 2)
    public void testOperationUser(){
        String opr_uname = "111111111";
        String pwd = "Meath123!";
        operationAuditPage = new OperationAuditPage(driver);
    }


}
