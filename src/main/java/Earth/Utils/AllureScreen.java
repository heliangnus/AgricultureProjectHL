package Earth.Utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
//import io.qameta.allure.Allure;

public class AllureScreen {
    public static void captureScreenShot(WebDriver driver) {
        try{
            byte[] bytes = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
            //展示名，PNG格式，封装字节包，以附件形式存入报告，但以图片展示给大家看
            //Allure.addAttachment("@AferMethod的Allure失败截图","image/png",new ByteArrayInputStream(bytes),".png");
        }catch (Exception ex){
            System.out.println("Allure screenshot failed"+ex.getMessage());
        }
    }
}
