
package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class jdbcApp1 {

    String driver = "oracle.jdbc.OracleDriver";
    String DBurl = "jdbc:oracle:thin:@//localhost:1521/FREE";
    String Uname = "username";
    String pwd = "password";

    void connect() {

        System.out.println("Connecting to the database");

        try {
            Class.forName(driver);

            Connection con = DriverManager.getConnection(
                DBurl, Uname, pwd
            );

            System.out.println("Connection Created....");

            con.close();
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        jdbcApp1 obj = new jdbcApp1();
        obj.connect();
    }
}
