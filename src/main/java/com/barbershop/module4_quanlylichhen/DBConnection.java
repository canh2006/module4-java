
package com.barbershop.module4_quanlylichhen;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Thong tin ket noi MySQL
    private static final String URL =
            "jdbc:mysql://localhost:3306/QuanLyTiemSpa";

    private static final String USER = "root";

    // Thay bang mat khau MySQL cua ban
    private static final String PASSWORD = "12345";

    // Ham ket noi database
    public static Connection getConnection() {

        try {
            Connection conn = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            System.out.println("Ket noi MySQL thanh cong!");

            return conn;

        } catch (SQLException e) {

            System.out.println("Ket noi that bai!");
            System.out.println(e.getMessage());

            return null;
        }
    }
}
