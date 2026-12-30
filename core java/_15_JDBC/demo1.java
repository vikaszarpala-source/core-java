//package _15_JDBC;
//
//public class demo1 {
//    public static void main(String[] args) {
//
//        // step 01 : create the project
//        // step 02 : add the mysql connector jar
//        // step 03 : load and register the driver
//        Class.forName("com.mysql.cj.jdbc.Driver");
//
//
//
//// step 04 : get the connection from DriverManager by giving url, username, password
//
//        String url = "jdbc:mysql://localhost:3306/hr";
//
//        String username = "root";
//
//        String password = "Vikas@840";
//        Connection connection = DriverManager.getConnection(url, username, password);
//// step 05 : create tge
//        Statement statement = connection.createStatement();
//// step 06 : execute the query
//        ResultSet resultSet = statement.executeQuery("select * from employees");
//// step 07 : use the result set
//        while (resultSet.next()) {
//            System.out.println(resultSet.getInt("employee_id")
//                    + " " + resultSet.getString("first_name"));
//        }
//// step 08 : close the connection
//
//        connection.close();
//
//    }
//}

//
//package _15_JDBC;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.Statement;
//import java.sql.ResultSet;
//
//public class demo1 {
//
//    public static void main(String[] args) throws Exception {
//
//        // Step 01: Create the project
//
//        // Step 02: Add MySQL Connector JAR
//
//        // Step 03: Load and register the driver
//        Class.forName("com.mysql.cj.jdbc.Driver");
//
//        // Step 04: Establish the connection
//        String url = "jdbc:mysql://localhost:3306/hr";
//        String username = "root";
//        String password = "Vikas@840";
//
//        Connection connection =
//                DriverManager.getConnection(url, username, password);
//
//        System.out.println("Database connected successfully!");
//
//        // Step 05: Create Statement
//        Statement statement = connection.createStatement();
//
//        // Step 06: Execute the query
//        ResultSet resultSet =
//                statement.executeQuery("SELECT * FROM employees");
//
//        // Step 07: Process the ResultSet
//        while (resultSet.next()) {
//
//            System.out.println(
//                    resultSet.getInt("employee_id") + " " +
//                            resultSet.getString("last_name")
//            );
//        }
//
//        // Step 08: Close the connection
//        resultSet.close();
//        statement.close();
//        connection.close();
//
//        System.out.println("Connection closed successfully!");
//    }
//}

package _15_JDBC;

import java.sql.*;

public class demo1 {
    public static void main(String[] args) throws Exception {

// step 01 : create the project

// step 02 : add the mysql connector jar

// step 03 : load and register the Driver

        Class.forName("com.mysql.cj.jdbc.Driver");


// step 04 : get the connection from DriverManager by giving url, username, password

        String url = "jdbc:mysql://localhost:3306/hr";

        String username = "root";

        String password = "Vikas@840";

        Connection connection = DriverManager.getConnection(url, username, password);


// step 05 : create tge

        Statement statement = connection.createStatement();


// step 06 : execute the query

        ResultSet resultSet = statement.executeQuery("select * from employees");


// step 07 : use the result set

        while (resultSet.next()) {

            System.out.println(resultSet.getInt("employee_id")

                    + " " + resultSet.getString("first_name"));

        }


// step 08 : close the connection

        connection.close();
    }
}

