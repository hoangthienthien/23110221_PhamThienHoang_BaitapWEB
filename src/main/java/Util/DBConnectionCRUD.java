package Util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnectionCRUD {
    private final String serverName = "localhost";
    private final String dbName = "ServletCRUDMVC"; // Database mới
    private final String portNumber = "1433";
    private final String instance = ""; // nếu SQL Server có instance name thì thêm vào
    private final String userID = "sa";
    private final String password = "123";

    public Connection getConnection() throws Exception {
        String url;
        if (instance == null || instance.trim().isEmpty()) {
            url = "jdbc:sqlserver://" + serverName + ":" + portNumber
                    + ";databaseName=" + dbName
                    + ";encrypt=true;trustServerCertificate=true";
        } else {
            url = "jdbc:sqlserver://" + serverName + "\\" + instance + ":" + portNumber
                    + ";databaseName=" + dbName
                    + ";encrypt=true;trustServerCertificate=true";
        }

        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(url, userID, password);
    }
    public static void main(String[] args) {
        try {
            DBConnectionCRUD db = new DBConnectionCRUD();
            Connection conn = db.getConnection();
            if (conn != null) {
                System.out.println("✅ Kết nối SQL Server thành công!");
                conn.close();
            } else {
                System.out.println("❌ Kết nối thất bại!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
