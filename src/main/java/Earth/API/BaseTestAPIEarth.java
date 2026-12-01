package Earth.API;

import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;

import java.sql.SQLException;
import java.util.List;

public class BaseTestAPIEarth {
    String captachaCode;
    String captchaId;


    @BeforeClass
    public void testVerifiedCodeAndGetToken() throws SQLException {
        //清空该单子的所有相关数据
        String error_id = "ERTH20271215110466433";
        deleteRelatedData(error_id);
        String uid = "111111111";
        getTokenByPerson(uid);

        uid = "222222222";
        getTokenByPerson(uid);

        uid = "333333333";
        getTokenByPerson(uid);
        uid = "444444444";
        getTokenByPerson(uid);
        uid = "555555555";
        getTokenByPerson(uid);

        GlobalDefined.globalErrorInfo = getErrorInfo(error_id);
        InterFaceEarthAPI api = new InterFaceEarthAPI();
        System.out.println("该单子开始重启...");
        api.reStartCase();
        System.out.println("该单子已经重启了.....");



    }

    private void getTokenByPerson(String uid) {
        InterFaceEarthAPI interFaceEarthAPI = new InterFaceEarthAPI();
        Response response = interFaceEarthAPI.verfiCode();
        captachaCode = response.jsonPath().getString("data.captachaCode");
        captchaId = response.jsonPath().getString("data.captchaId");
        Response response1 = interFaceEarthAPI.loginEarth(uid, captachaCode, captchaId);
        //获取响应体
        String jwt = response1.getHeader("jwt");
        GlobalDefined.tokenMap.put(uid, jwt);

    }

    private void deleteRelatedData(String errorId) throws SQLException {
        String sql_adj_sql_account = "select id_sql from erth_adj_sql_account where id_error = ?";
        List ids = EarthUtils.queryData(sql_adj_sql_account,errorId);
        String is_sql = "";
        if(ids!=null&&ids.size()>0){
            is_sql = String.valueOf(ids.get(0));
        }
        String sql_delete = "delete from erth_adj_script where id_sql=?";
        EarthUtils.deleteData(sql_delete,is_sql);

        String sql_erth_union_err_task = "delete from erth_union_err_task where id_error=?";
        EarthUtils.deleteData(sql_erth_union_err_task,is_sql);

        String sql_erth_union_err_bath = "delete from erth_union_err_bath where id_error=?";
        EarthUtils.deleteData(sql_erth_union_err_bath,is_sql);

        String sql_erth_adj_sql = "delete from erth_adj_sql where id_error=?";
        EarthUtils.deleteData(sql_erth_adj_sql,is_sql);

        String sql_erth_adj_account = "delete from erth_adj_account where id_error=?";
        EarthUtils.deleteData(sql_erth_adj_account,is_sql);

        String sql_rth_adj_analyst_err = "delete from erth_rth_adj_analyst_err where id_error=?";
        EarthUtils.deleteData(sql_rth_adj_analyst_err,is_sql);

        System.out.println("相关数据已经被清空，可以处理新单子了............");
    }


    public ErrorInfo getErrorInfo(String error_id) {
        String sql_error = "select id_error,app_code,date_acc,cod_tr,num_jrn_no,typ_acc_err,ind_uncmpl" +
                "from earth_union_error where id_error=?";
        ErrorInfo errorInfo = EarthUtils.getTestDataEarth(sql_error,error_id);
        return errorInfo;
    }


}
