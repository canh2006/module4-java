
package com.barbershop.module4_quanlylichhen;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            System.out.println("Da ket noi database!");
        } else {
            System.out.println("Khong ket noi duoc database!");
        }
    }
}
