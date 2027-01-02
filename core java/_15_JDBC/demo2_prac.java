//package _15_JDBC;

//import java.sql.*;
//
//public class demo2_prac{
//    public static void main(String[] args) {
//        try{
//            class.forname("com.mysql.cj.jdbc.driver");
//
//            String url = "jdbc:mysql://MySQL@localhost:3306/jdbc_prac";
//            String username = "root";
//            String password = "Vikas@840";
//
//            connection con = DriverManager.getconnection(url, username,password);
//
//            statement stmt = con.createstatement();
//
//            System.out.println("database connected succesfully!");
//
//            // sql queries
//
//            String sql = "SELECT COUNT(*) FROM employees";
//
//            ResultSet rs = stmt.executeQuery(sql);
//
//            if (rs.next()) {
//                System.out.println("Total Employees: " + rs.getInt(1));
//            }
//        }
//
//        }
//    }
//
//}




package _15_JDBC;

import java.sql.*;

public class demo2_prac {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/hr";
            String username = "root";
            String password = "Vikas@840";

            Connection con = DriverManager.getConnection(url, username, password);

            Statement stmt = con.createStatement();

            System.out.println("Database connected successfully!");

            // SQL Query

            String sql = "SELECT COUNT(*) FROM employees";

            ResultSet rs = stmt.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Total Employees: " + rs.getInt(1));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}