package com.wipro.candidate.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    public static Connection getDBConn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/wipro_db"
                       + "?useSSL=false"
                       + "&allowPublicKeyRetrieval=true"
                       + "&serverTimezone=UTC";

            return DriverManager.getConnection(
                    url,
                    "root",
                    "2005"
            );

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
