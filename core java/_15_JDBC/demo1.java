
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

