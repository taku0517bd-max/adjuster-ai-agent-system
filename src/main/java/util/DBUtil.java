package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String URL =
            "jdbc:mysql://localhost:3306/adjuster_support_db"
            + "?useUnicode=true"
            + "&characterEncoding=UTF-8"
            + "&serverTimezone=Asia/Tokyo";

    private static final String USER = "root";

    private static final String PASSWORD =
            System.getenv("ADJUSTER_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (PASSWORD == null || PASSWORD.isBlank()) {
            throw new SQLException(
                    "環境変数 ADJUSTER_DB_PASSWORD が設定されていません"
            );
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "MySQL JDBC Driver が見つかりません",
                    e
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}