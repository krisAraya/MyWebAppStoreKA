package StoreDB.pck.myapp;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/store",
                "root",
                ""
            );
        } catch (Exception e) {
            System.out.println("Error de conexión");
            return null;
        }
    }
}
