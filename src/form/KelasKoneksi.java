package form;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KelasKoneksi {
    
    private static Connection konDB = null;
    
    public static Connection koneksiDB(){
        
        try{
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/toko_vania";
            String user = "root";
            String passw = "";
            
            konDB = DriverManager.getConnection(url, user, passw);
            System.out.println("KOneksi sukses");
            
        }catch(ClassNotFoundException | SQLException e){
            
            System.out.println("Koneksi gagal " +e.getMessage());
            
        }
        
        return konDB;
    }

    public static void main(String[] args) {
        KelasKoneksi kls = new KelasKoneksi();
        kls.koneksiDB();
    }
    
}