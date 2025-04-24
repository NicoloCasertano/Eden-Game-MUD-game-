package org.generation.italy.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import org.postgresql.Driver;
//ogni driver ha un blocco statico e viene istanziato un oggetto della sua classe e poi fa
//driverManager.registerdDriver(x)

public class Examples {
    public static void main (String[] args) {
        //questo metodo è più lungo rispetto a Driver d = null perchè avendo il driver come stringa
        //potrò modificarlo più facilmente
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver jdbc non configurato correttamente");;
            System.exit(-1);
        }
        //Driver d = null;

        String url = "jdbc:postgresql://localhost:5432/company";
        String user = "postgresMaster";
        String password = "goPostgresGo";
        String query = "SELECT productid, productname, unitprice FROM products";
        //  simple factory idiom
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connessione stabilita");
            System.out.println(con.getClass().getName());
            //  factory method pattern
            Statement st = con.createStatement();
            System.out.println(st.getClass().getName());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
