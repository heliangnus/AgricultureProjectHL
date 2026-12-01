package Earth.Utils;

public class EnvConfigDBS {
    //单例
    private static EnvConfigDBS instance;
    private String region;
    private String url;
    private String username;
    private String password;

    /**
     * #HK
     * mvn clean test --% -Dtest=com.cucumberTestRunner -Dregion=HK -Dcucumber.filter.tags="@smoke"
     *
     * #SG
     * mvn clean test --% -Dtest=com.cucumberTestRunner -Dregion=HK -Dcucumber.filter.tags="@smoke"
     * 在@Before的初始化方法里面调用
     * EnvConfigDBS  config = EnvConfigDBS.getInstance();
     * String url = config.getUrl();
     */
    private EnvConfigDBS() {
        //读取JVM参数，默认HK
        region = System.getProperty("region","HK");
        loadByRegion();
    }

    public static EnvConfigDBS getInstance() {
        if (instance == null) {
            instance = new EnvConfigDBS();
        }
        return instance;
    }

    private void loadByRegion() {
        if("SG".equalsIgnoreCase(region)) {
            //SG 配置
            this.url = "http://sg-test.xxx.com";
            this.username = "sg_admin";
            this.password = "123456";
        }else if("HK".equalsIgnoreCase(region)) {
            //HK 配置
            this.url = "https://hk-test.xxx.com";
            this.username = "hk_admin";
            this.password = "123456";
        }else{
            throw new RuntimeException("不支持的region: " + region);
        }


    }
    public String getRegion(){
        return region;
    }
    public String getUrl(){
        return url;
    }

    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }

}
