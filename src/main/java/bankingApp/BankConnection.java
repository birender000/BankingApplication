package bankingApp;

import java.sql.Connection;
import java.sql.DriverManager;

// this class will return connection object will all values.

public class BankConnection {
    static Connection con;

    // this method will create connection.
    public static Connection getConnection(){
        try{
            // 1. First load the driver.
            String mysqlJDBCDriver = "com.mysql.cj.jdbc.Driver";
            Class.forName(mysqlJDBCDriver);

            // establish connection using driverManager using credential
            String url = "jdbc:mysql://localhost:3306/BANK";
            String user = "root";
            String password = "password";


            con = DriverManager.getConnection(url, user, password);
        }
        catch(Exception e){
            System.out.println("Connection Failed!" + e.getMessage());
        }
        return con;
    }
}
