package Earth.BaseDir;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/**
 * 对于1000+自动化脚本，我们通过模块化分包，业务分组执行，并发执行，双层重试减少误报，统一日志截图报告，结合JENKINS持续性集成，实现了大规模自动化用例的
 * 高效管理与稳定运行，同时通过分层设计保证脚本可维护性，支撑项目持续回归
 */
public class DriverManager {
    public static ThreadLocal<WebDriver> threadLocal = new ThreadLocal<>();

    public static WebDriver getWebDriver() {
        if(threadLocal.get() == null || isDriverAlive()) {
            System.setProperty("webdriver.edge.driver", "drivers/msedgedriver.exe");
            EdgeOptions options = new EdgeOptions();
            WebDriver driver = new EdgeDriver(options);
            threadLocal.set(driver);
        }
        return threadLocal.get();
    }


    public static WebDriver getWebDriverOnly(){
        return threadLocal.get();
    }


    public static boolean isDriverAlive() {
        try{
            //简单检测当前窗口
            getWebDriverOnly().getWindowHandles();
            return true;
        }catch(Exception e){
            return false;
        }
    }

    public static void releaseDriver() {
        if(threadLocal.get() != null) {
            threadLocal.get().quit();
            threadLocal.remove(); //必须得移除到driver,不然会被其他@Test 依赖到
        }
    }


    public static void restartDriver() {
        releaseDriver();
        getWebDriver();
    }

    public static void main(String[] args) {
        System.setProperty("webdriver.edge.driver", "drivers/msedgedriver.exe");
        EdgeOptions options = new EdgeOptions();
        WebDriver driver = new EdgeDriver(options);
        driver.get("https://xc-earth-test.earth.abc:89/login");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
    }


    public static WebDriver getWebDriverDetail(){//请把该驱动和JAR包放在同一个目录下
        if(threadLocal.get() == null || isDriverAlive()) {
            String workDir = System.getProperty("user.dir");
            String driverPath = workDir + File.separator+"drivers"+File.separator+"msedgedriver.exe";
            File driverFile = new File(driverPath);
            if(!driverFile.exists()) {
                throw new RuntimeException("Driver does not exist"+driverPath+",请把该驱动与jar包放在同一个目录下面！");
            }
            //4.设置驱动路径
            System.setProperty("webdriver.edge.driver", driverPath);
            EdgeOptions options = new EdgeOptions();
            WebDriver driver = new EdgeDriver(options);
            threadLocal.set(driver);
        }
        return threadLocal.get();
    }

    public static WebDriver getWebDriverJenkins() throws IOException {
        if(threadLocal.get() == null || isDriverAlive()) {
            InputStream driverStream = DriverManager.class.getClassLoader().getResourceAsStream("drivers/msedgedriver.exe");
            if(driverStream==null) {
                throw new RuntimeException("Driver does not exist");
            }

            //2.创建临时文件，后缀名称必须是exe
            File tempDriver = File.createTempFile("msedgedriver",".exe");
            tempDriver.setExecutable(true);
            tempDriver.deleteOnExit();//jvm退出时自动删除
            //3.把流写入到临时文件
            Files.copy(driverStream,tempDriver.toPath(), StandardCopyOption.REPLACE_EXISTING);
            driverStream.close();

            //4.把临时文件的绝对路径传给System.setProperty
            System.setProperty("webdriver.edge.driver", tempDriver.getAbsolutePath());
            //5.初始化驱动
            EdgeOptions options = new EdgeOptions();

            //options.addArguments("--headless=new");
            WebDriver driver = new EdgeDriver(options);
            threadLocal.set(driver);
            return threadLocal.get();
        }
        return null;
    }
}



