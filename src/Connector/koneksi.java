package Connector;

//import com.sun.jdi.connect.spi.koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class koneksi {
    private static Connection connectionmysql;
    public static Connection connectionDB() {
        if (connectionmysql == null) {
            try {
                String DB = "jdbc:mysql://localhost:3306/laundri";
                String user = "root";
                String password = "";

                // Membuat koneksi ke database
                connectionmysql = DriverManager.getConnection(DB, user, password);
                // JOptionPane.showMessageDialog(null, "Koneksi sukses!");

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Koneksi gagal! Error: " + e.getMessage());
            }
        }
        return connectionmysql;
    }
}