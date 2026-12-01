package Earth.Cucumber;
import Earth.Listener.StaleRetryAnalyzer;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * codSelennium
 *            -src
 *               -main
 *                 -java
 *                   -JavaSelenium-Utils
 *                   -JavaSelenium-Page
 *                 resources
 *                   -features
 *                   -allure
 *                   drivers
 * 先定位在根目录， java -cp target/classes;target/classes/lib/*  org.testng.TestNG testng.xml
 */
@CucumberOptions( //classpath就是/codSelenium/target/classes 根目录下面的classes目录,用classpath定位更方便.
       // features = {"src/main/resources/features/createAdjustCase.feature","src/main/resources/features/processAudit.feature"},
        features = {"classpath:features/createAdjustCase.feature","classpath:features/processAudit.feature"},
        glue = {"JavaSelenium.Steps","JavaSelenium.Cucumber"}, //类路径不需要带src/main/java,默认自带.
        plugin = {"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm","pretty"},
        monochrome = true
)
public class TestRunnerCucumber extends AbstractTestNGCucumberTests{
    @DataProvider(parallel = false)
    //@Test(retryAnalyzer = StaleRetryAnalyzer.class)

    @Test
    public Object[][] scenarios() {
        return super.scenarios();
    }
    /**
     * 这样每个cucumber scenario 都会被当成独立@Test用例，失败自动触发你的RetryAnalyzer重试.
     * 但得用testng.xml对待普通的@Test一样处理，因为这里的scenario都被当成是一个个的@Test了.
     *
     *
      */



}
