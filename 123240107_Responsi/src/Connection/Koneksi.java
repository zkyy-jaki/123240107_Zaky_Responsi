/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Connection;
import java.sql.*;
/**
 *
 * @author Lab Informatika
 */
public class Koneksi {
    public static Connection getConnection(){
       try{
           String url = "jdbc:mysql//localhost:3306/namadb";
           String user= "root";
           String pass= "";
           Class.forName("com.mysql.cj.jdbc.Driver");
           return DriverManager.getConnection(url,user,pass);
       } catch(Exception e){
           System.out.println("Koneksi Gagal : " + e.getMessage() );
           return null;
       }
    }
    
}
