package Earth.API;

import Earth.Utils.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EarthUtils {


    public static List queryData(String sql, String id) throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<String> listId = new ArrayList<>();

        try {
            pstmt = DBUtils.getConnection().prepareStatement(sql);
            pstmt.setString(1, id);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                String id_sql = rs.getString("id_sql");
                listId.add(id_sql);
                System.out.println(id_sql);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtils.closeConnection(pstmt, rs);
        }
        return listId;
    }

    public static void deleteData(String sql, String id_sql) {
        PreparedStatement pstmt = null;
        try {
            pstmt = DBUtils.getConnection().prepareStatement(sql);
            pstmt.setString(1, id_sql);
            int rows = pstmt.executeUpdate();
            System.out.println("删除了" + rows + "记录");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtils.closeConnection(pstmt, null);
        }
    }


    public static String getReuqiredData(String sql, String proc_id) throws SQLException {
        String is_task_test = "";
        Connection con = null;
        PreparedStatement stms = null;
        ResultSet rs = null;
        try {
            con = DBUtils.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, proc_id);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                is_task_test = rs.getString("ID_");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtils.closeConnection(stms, rs);
        }
        return is_task_test;
    }

    public static ErrorInfo getTestDataEarth(String sqlError, String errorId) {
        return null;
    }


    public Object[][] getTestData(String sql, String colum1, String colum2, String colum3) {
        List<Object[]> dataList = new ArrayList<>();
        sql = "select id,username,password,age from user";
        try {
            Connection con = DBUtils.getConnection();
            PreparedStatement stms = con.prepareStatement(sql);
            ResultSet rs = stms.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String uname = rs.getString("username");
                String pwd = rs.getString("password");
                int age = rs.getInt("age");
                //每一行对应着一个object[]
                Object[] row = new Object[]{id, uname, pwd, age};
                dataList.add(row);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {

        }
        //转化成object[][]返回
        Object[][] data = new Object[dataList.size()][];
        for (int i = 0; i < dataList.size(); i++) {
            data[i] = dataList.get(i);
        }
        return data;
    }


    public static ErrorInfo queryErrorInfo(String sql, String id) throws SQLException {
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        ErrorInfo errorInfo = new ErrorInfo();
        try {
            pstmt = DBUtils.getConnection().prepareStatement(sql);
            pstmt.setString(1, id);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                String id_error = rs.getString("id_error");
                String app_code = rs.getString("app_code");
                String date_acc = rs.getString("date_acc");
                String cod_tr = rs.getString("code_tr");
                String num_jrn_no = rs.getString("num_jrn_no");
                String id_uncmpl = rs.getString("id_uncmpl");

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtils.closeConnection(pstmt, rs);
        }
        return errorInfo;
    }

    public static Object[][] getTestDataEarth(String sql, String colum1, String colum2, String column3) {
        List<Object[]> dataList = new ArrayList<>();
        Connection con = null;
        PreparedStatement stms = null;
        ResultSet rs = null;
        try {
            con = DBUtils.getConnection();
            stms = con.prepareStatement(sql);

            rs = stms.executeQuery();
            while (rs.next()) {
                String PROC_ID = rs.getString(colum1);
                String TASK_ID = "";
                String ID_CASE = "";
                if (colum2 != null && !colum2.isEmpty()) {
                    TASK_ID = rs.getString(colum2);
                }
                if (column3 != null) {
                    if (!column3.isEmpty()) {
                        ID_CASE = rs.getString(column3);
                    }
                }
                //每一行对应着一个OBJECT[][]
                Object[] row = new Object[]{PROC_ID, TASK_ID};
                if (column3 != null && !column3.isEmpty()) {
                    row = new Object[]{PROC_ID, TASK_ID, ID_CASE};
                }
                dataList.add(row);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtils.closeConnection(stms, rs);
        }

        Object[][] data = new Object[dataList.size()][];
        for (int i = 0; i < dataList.size(); i++) {
            data[i] = dataList.get(i);
        }
        return data;
    }
    /**
     *
     * [H1 W1 WW 21],
     * [h2,W2,WW,23]
     *
     */
}


