package Earth.TestMineWinAppUI;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.User32;
import io.appium.java_client.windows.WindowsDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

import com.sun.jna.Native;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * AlignmentResult — 与 fig1_corrosion_modeling.alignment.json 等价的 Java 数据类。
 *
 * <p>说明：
 * <ul>
 *   <li>字段名按 Java 惯例由 snake_case 转 camelCase（schema_version -&gt; schemaVersion 等）；</li>
 *   <li>数据与 JSON 逐字段一致，见 {@link #buildSample()}；</li>
 *   <li>使用 {@link List#of} 构建不可变列表，需要 Java 9+。</li>
 * </ul>
 */
public class AlignmentResult {

    public final int schemaVersion;
    public final boolean applicable;
    public final boolean auditable;
    public final String verdict;
    public final String backend;
    public final Summary summary;
    public final Tolerances tolerances;
    public final Layout layout;
    public final List<Finding> findings;

    public AlignmentResult(int schemaVersion, boolean applicable, boolean auditable,
                           String verdict, String backend, Summary summary,
                           Tolerances tolerances, Layout layout, List<Finding> findings) {
        this.schemaVersion = schemaVersion;
        this.applicable = applicable;
        this.auditable = auditable;
        this.verdict = verdict;
        this.backend = backend;
        this.summary = summary;
        this.tolerances = tolerances;
        this.layout = layout;
        this.findings = findings;
    }

    /** 对应 JSON 的 "summary" 对象。 */
    public static class Summary {
        public final int fail;
        public final int warn;
        public final int comparisons;
        public final int exemptions;

        public Summary(int fail, int warn, int comparisons, int exemptions) {
            this.fail = fail;
            this.warn = warn;
            this.comparisons = comparisons;
            this.exemptions = exemptions;
        }
    }

    /** 对应 JSON 的 "tolerances" 对象。 */
    public static class Tolerances {
        public final double alignmentPt;
        public final double gutterPt;

        public Tolerances(double alignmentPt, double gutterPt) {
            this.alignmentPt = alignmentPt;
            this.gutterPt = gutterPt;
        }
    }

    /** 对应 JSON 的 "layout" 对象。 */
    public static class Layout {
        public final int schemaVersion;
        public final String backend;
        public final Figure figure;
        public final List<Panel> panels;
        public final List<Group> rowGroups;
        public final List<Group> columnGroups;
        public final List<Group> boundaryGroups;
        public final List<Object> exemptions;

        public Layout(int schemaVersion, String backend, Figure figure,
                      List<Panel> panels, List<Group> rowGroups, List<Group> columnGroups,
                      List<Group> boundaryGroups, List<Object> exemptions) {
            this.schemaVersion = schemaVersion;
            this.backend = backend;
            this.figure = figure;
            this.panels = panels;
            this.rowGroups = rowGroups;
            this.columnGroups = columnGroups;
            this.boundaryGroups = boundaryGroups;
            this.exemptions = exemptions;
        }
    }

    /** 对应 JSON 的 "layout.figure" 对象。 */
    public static class Figure {
        public final double widthPt;
        public final double heightPt;

        public Figure(double widthPt, double heightPt) {
            this.widthPt = widthPt;
            this.heightPt = heightPt;
        }
    }

    /** 对应 JSON 的 "layout.panels[]" 对象。 */
    public static class Panel {
        public final String id;
        public final List<Double> bboxPt;
        public final String gridId;
        public final int rowStart;
        public final int rowStop;
        public final int colStart;
        public final int colStop;
        public final String panelLabel;
        public final List<Double> panelLabelAnchorPt;

        public Panel(String id, List<Double> bboxPt, String gridId,
                     int rowStart, int rowStop, int colStart, int colStop,
                     String panelLabel, List<Double> panelLabelAnchorPt) {
            this.id = id;
            this.bboxPt = bboxPt;
            this.gridId = gridId;
            this.rowStart = rowStart;
            this.rowStop = rowStop;
            this.colStart = colStart;
            this.colStop = colStop;
            this.panelLabel = panelLabel;
            this.panelLabelAnchorPt = panelLabelAnchorPt;
        }
    }

    /** 对应 JSON 的 "row_groups[]" / "column_groups[]" / "boundary_groups[]" 对象。 */
    public static class Group {
        public final String id;
        public final List<String> panels;

        public Group(String id, List<String> panels) {
            this.id = id;
            this.panels = panels;
        }
    }

    /** 对应 JSON 的 "findings[]" 对象。 */
    public static class Finding {
        public final String severity;
        public final String kind;
        public final String message;

        public Finding(String severity, String kind, String message) {
            this.severity = severity;
            this.kind = kind;
            this.message = message;
        }
    }

    /** 用与 JSON 完全一致的数据构建实例（数据等价，无逻辑改动）。 */
    public static AlignmentResult buildSample() {
        Summary summary = new Summary(0, 0, 2, 0);
        Tolerances tolerances = new Tolerances(1.5, 1.5);

        Figure figure = new Figure(510.48, 471.59999999999997);
/*
        List<Panel> panels = List.of(
            new Panel("a",
                List.of(45.9432, 290.3039999999999, 206.95860141176476, 443.3039999999999),
                "matplotlib-grid-1", 0, 3, 0, 1, "a",
                List.of(42.7228919717647, 450.95399999999995)),
            new Panel("b",
                List.of(318.9999529411765, 290.3039999999999, 495.16560000000004, 443.3039999999999),
                "matplotlib-grid-2", 0, 1, 1, 2, "b",
                List.of(315.47664000000003, 450.95399999999995)),
            new Panel("c",
                List.of(45.9432, 42.44400000000004, 222.10884705882359, 195.444),
                "matplotlib-grid-2", 1, 2, 0, 1, "c",
                List.of(42.41988705882353, 203.094)),
            new Panel("d",
                List.of(318.9999529411765, 42.44400000000004, 495.16560000000004, 195.444),
                "matplotlib-grid-2", 1, 2, 1, 2, "d",
                List.of(315.47664000000003, 203.094))
        );

        List<Group> rowGroups = List.of(new Group("inferred-row-3", List.of("c", "d")));
        List<Group> columnGroups = List.of(new Group("inferred-column-2", List.of("b", "d")));
        List<Group> boundaryGroups = List.of();
        List<Object> exemptions = List.of();

        Layout layout = new Layout(1, "python-matplotlib", figure,
                                   panels, rowGroups, columnGroups, boundaryGroups, exemptions);

        List<Finding> findings = List.of();

        return new AlignmentResult(1, true, true, "PASS", "python-matplotlib",
                                   summary, tolerances, layout, findings);


 */
        return null;
    }

    public static void main(String[] args) throws MalformedURLException {
        /*
        AlignmentResult r = buildSample();
        System.out.println("verdict = " + r.verdict);
        System.out.println("summary = " + r.summary.fail + " fail, "
                + r.summary.warn + " warn, "
                + r.summary.comparisons + " comparisons");
        System.out.println("tolerances = " + r.tolerances.alignmentPt + " pt / "
                + r.tolerances.gutterPt + " pt");
        System.out.println("figure = " + r.layout.figure.widthPt + " x "
                + r.layout.figure.heightPt + " pt");
        for (Panel p : r.layout.panels) {
            System.out.println("panel " + p.id + "  bboxPt=" + p.bboxPt
                    + "  grid=" + p.gridId);
        }
        System.out.println("rowGroups = " + r.layout.rowGroups.get(0).panels);
        System.out.println("columnGroups = " + r.layout.columnGroups.get(0).panels);
        System.out.println("findings = " + r.findings.size() + " items");
        */
        WindowsDriver driver = null;
   try{
       DesiredCapabilities cap = new DesiredCapabilities();
       cap.setCapability("platformName", "Windows");
       cap.setCapability("deviceName","WindowsPC");
       cap.setCapability("app","C:\\Windows\\notepad.exe");
       //cap.setCapability("app","D:\\IQIYI_Video\\LStyle\\QyClient.exe");
       driver  = new WindowsDriver(new URL("http://127.0.0.1:4723"),cap);
      // RemoteWebDriver testDriver = new RemoteWebDriver(new URL("http://127.0.0.1:4723"),cap);
//====业务操作=============
       driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
       WebDriverWait wait = new WebDriverWait(driver, 10);
       By inputFile = By.name("文本编辑器");
       wait.until(ExpectedConditions.presenceOfElementLocated(inputFile))
               .sendKeys("hello, what's my name?");

     // wait.until(ExpectedConditions.presenceOfElementLocated(inputFile)).sendKeys(Keys.chord(Keys.CONTROL,"s"));
       Thread.sleep(1000);

       String sessionId = driver.getSessionId().toString();
       System.out.println("\n---------收尾打印sessionID提供给inspector来定位元素，然后反写到win_app_java代码里面去自动化操作界面元素------------"+sessionId+"---------------");
       System.out.println("------------这里inspector只");
       System.out.println("---复制上面的ID，在appium insepector选择attach to session挂载： ");
       StringSelection selection = new StringSelection(sessionId);
       Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
       System.out.println("sessionID已经复制到剪贴板了...");



       //--------------
       User32.INSTANCE.EnumWindows((hwnd,arg) ->{
           char[] windowText = new char[512];
           User32.INSTANCE.GetWindowText(hwnd,windowText,512);
           String title = Native.toString(windowText);
           if(title.contains("记事本")){
               long value = Pointer.nativeValue(hwnd.getPointer());
               String hwndStr = "0x"+Long.toHexString(value);
               System.out.println("窗口标题："+title+" ,HWND="+hwndStr);
           }
           return true;
       },null);
       //阻塞等待回车，保持session存活，方便Appium Inspector attach定位元素，作用类似于网页中的xpath定位元素，只不过这里还得通过winAPPDriver后台服务器来连接要操作的界面程序.
       //真正做自动化的是win_app_java客户端的代码也就是这里的代码来操作元素进行界面元素操作，可以参考inspector怎么去定位界面元素的，写在这里来进行自动化元素操作...
       Scanner scanner = new Scanner(System.in);
       scanner.nextLine();
   }catch (Exception ex ){
       (ex).printStackTrace();
   }finally {
       if(driver!=null){
           driver.quit();
       }
   }

    }
}

/**
 * 1. 自动弹出记事本，自动输入文字，控制台输出sessionId并且阻塞
 * 打开inspector, Attach填入sessionID,既可以查看当前页面所有控件了.
 * inspector只是拿着这个sessioId去跟winAppDriver服务器端通信，查看界面控件，它不会执行你写在win_app_java客户端里面的业务自动化代码的...
 * sessionId保存在WinAppDriver服务器端，不是保存在JAVA代码里面，也不在inspector里面.只要driver不关闭，服务器端不关闭，这个sessionid一直存在
 * ，多个客户端(java,insepector)都可以连接这个同一个session.这2个客户端是相互独立的，他们都只是去连接同一个winAppDriver服务上已经存在的session,
 * 而该服务器监听着应用界面程序.
 *
 * 2. inspector也可以通过capability的json方式来打开目标界面程序来查看所有控件
 * 为什么用inspector: 可视化拿到元素定位表达式，然后复制到你的win_app_java客户端代码里面写自动化逻辑...
 *
 * 汇总： WindowsDriver是java-client包提供的客户端类，通过http协议访问WinAppDriver(得预先启动监听目标程序的界面)服务端(4732端口),
 * capability配置启动应用或者附件已有窗口; 元素定位依赖appium insepector 探查获取id, API风格与selenium高度一致...
 *
 *windowsDriver类似于Appium手机中的驱动UiAutomator2Options中的AndroidDriver，需要它来操作元素控件
 * WinAppDriver类似于手机中的Appium服务器启动，对所在程序进行监听，
 *我的WinAppDriver放置在C；Windows_Application_Driver, 双击可以启动，服务器目录仍然是:http://127.0.0.1:4723
 * 和appium服务启动的目录一样.
 *
 */

/**
 * Cucumber Runner--->@Before: new page--->winDriverUtill.getDriver()--->
 * new RemoteWebDriver(url,caps)-->请求发给 127.0.0.1:4723的WinAppDriver
 * -->WinAppDriver去启动exe-->返回session, Java拿到driver，开始操作.
 *
 * 包引用： 1.RemoteWebDriver --->Selenium-java : org.openqa.selenium.remote
 *       2. WindowsDriver ---> java-client: io.appium.java_client.windows.
 *
 *        <dependency>
 *       <groupId>io.appium</groupId>
 *       <artifactId>java-client</artifactId>
 *       <version>7.6.0</version>
 *     </dependency>
 *
 *     Android: AndroidDriver (java-client) -->继承AppiumDriver-->底层RemoteWebDriver
 *        windows:  windowsDriver (java-client)---继承AppiumDriver-->底层RemoteWebDriver
 *
 *        如果直接裸用selenium的RemoteWebDriver,够用，缺点是拿不到windows专属定位器.如果要复杂的windows自动化，
 *        想要AutomationId专用查找，windows手势，得使用java-client包才行,然后把RemoteWebDriver换成windowsDriver.
 */