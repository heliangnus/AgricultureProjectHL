package Earth.Utils;

import java.sql.*;

public class DBUtils {
    private static final String URL  = "jdbc:mysql://82.3.36.173:1501/earthdbtest?useUnicode=true&characterEncoding=utf-8";
    private static final String USER = "earthdbuser";
    private static final String PWD = "earthdbtest";

    private static Connection conn;

    public static Connection getConnection() {
        if (conn == null) {
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(URL, USER, PWD);
                System.out.println("数据库连接成功");
            }catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return conn;
    }



    public static void closeConnection(PreparedStatement psmt, ResultSet rs) {
        try{
            if (rs != null) rs.close();
            if(psmt != null) psmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void closeConn(){
        if(conn != null){
            try{
                conn.close();
                conn = null;
                System.out.println("数据库连接释放");
            }catch (SQLException e) {
                e.printStackTrace();
            }

        }
    }


}
