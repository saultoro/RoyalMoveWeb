package com.royalmove;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    Connection con;

    public Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/royalmove",
                "root",
                ""
            );

            System.out.println("Conexión exitosa");

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return con;
    }
}
