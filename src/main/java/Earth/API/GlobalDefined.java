package Earth.API;



import java.util.HashMap;
import java.util.Map;

public class GlobalDefined {

    public static String UID_111111111;
    public static String jwt_UID_111111111;


    //全局token存在hashmap中给各自的接口方法调用
    public static Map<String,String> tokenMap = new HashMap<>();
    public static ErrorInfo globalErrorInfo = new ErrorInfo();
}
