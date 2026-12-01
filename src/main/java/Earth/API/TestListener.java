package Earth.API;

import org.testng.ITestContext;
import org.testng.ITestResult;

public class TestListener {
    public void onStart(ITestContext testContext) {
        System.out.println("onStart"+testContext.getName());
    }


    //单个测试方法开始
    public void onTestStart(ITestResult testResult) {
        System.out.println("onTestStart"+testResult.getName());
    }


    //测试方法成功
    public void onTestSuccess(ITestResult testResult) {
        System.out.println("onTestSuccess"+testResult.getName());
    }


    //测试失败
    public void onTestFailure(ITestResult testResult) {
        System.out.println("onTestFailure"+testResult.getName());
        Throwable throwable = testResult.getThrowable();
        String message = throwable.getMessage();
        System.out.println(message);
    }

    public void onTestSkipped(ITestResult testResult) {
        System.out.println("onTestSkipped"+testResult.getName());
    }

    //测试结果
    public void onFinish(ITestContext testContext) {
        System.out.println("onFinish"+testContext.getName());
    }


    /***
     * xpath：
     *  1. id, name属性唯一
     *   定位子孙元素URL
     *   //div[contains(@class,'info-row')]//ul
     *
     *   //div[starts-with(@class,'AB')]//div[3]
     *   //div[ends-with(text(),‘_ab’)]//div[last()-1]
     *
     *   css-selector:
     *
     *   .class
     *   #id
     *   ele>ele 子元素
     *   ele ele 说不清楚层级关系，空格代表子孙元素
     *   div+p 紧接在div元素之后的所有p元素
     *
     *   [attribute]属性
     *   [attr=value] 属性等于值
     *   :nth-child(n) 第几个孩子
     *
     *   .Info-row div:nth-child(4)  第4个子元素div
     *   .Info-row>div:nth-last-child(1) 最后一个div子元素
     *   [class='info-row']>div:nth-last-child(1)
     *   $('.el-table_body tr:nth-last-child(3)')
     *   .el-table_body tr:nth-last-child(1)
     *
     *
     *   shell：
     *   sed -e 's/root/oooo/g' test.txt 流处理把root替换成oooo全局，文件内容不发生变化
     *   sed -i 's/root/ooo/g' test.txt  文件内容真正改变了
     *   awk '{print $2 $6}' awktest.txt  默认按照空格或TAB分割，输出第2列和第6列
     *
     *
     *
     *   1. 打包知识点汇总
     *   1. 先定位到工程目录下： D:\CodeTest\testEarth
     *   2. 创建bin, lib\* 通过mvn自带的命令把.m2/repoistory工程相关的目录copy到lib目录下面: mvn dependency:copy-dependencies -DoutputDirectory=lib
     *   3. java -cp "lib/*" -d bin src/main/java/**-*.java 依赖于相关的依赖包手工编译项目的所有类文件src/*，把编译好的类文件放在bin目录
     *   javac -encoding UTF-8 -cp "lib\*" -d bin src/main/java/org/example/Earth/*.java ....*.java
     *   4.运行该包： java -cp "bin:lib\*" org.testng.TestNG testng.xml
     *   5.打包成*.jar:  jar cvfm mytest.jar mainfest.txt -C bin .  //输出的jar包名，清单文件，把bin目录下的所有文件都打包进jar里面
     *   6.用jar运行测试
     *   java -cp "mytest.jar:lib/*" org.testng.TestNG testng.xml
     *
     *
     *
     *   Docker打包：
     *   1. 在本地把所有依赖jar+编译好的class准备好
     *   2. 写一个Dockerfile文件，把这戏文件装进镜像
     *   3.构建镜像-->运行容器->自行跑测试
     *   4.全程不需要在Docker里面用maven
     *
     *
     *   -ProjectName
     *     -lib
     *     -target
     *        -classes
     *     -testng.xml
     *     -Dockerfile    //我们要写的镜像文件.
     *
     *
     *
     *
     *
     *
     *
     *
     *
     */

}
