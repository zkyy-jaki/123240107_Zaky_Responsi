/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Connection.Koneksi;
import java.sql.*;
import javax.swing.*;
import View.LoginView;
import View.MenuView;

/**
 *
 * @author Lab Informatika
 */
public class LoginController {
    LoginView view;
    Connection conn = Koneksi.getConnection();
    public LoginController(LoginView view){
        this.view=view;
    } 
    public void login(){
        try{
            String username = view.getTxtUsername.getText();
            String password = new String(view.getTxtPassword().getPassword());
            if(username.isEmpty()|| password.isEmpty()){
                JOptionPane.showMessageDialog(null,"Username dan Password tidak boleh kosong");
                return;
            }
            String sql = "SELECT *FROM users WHERE username =? AND password=?";
            PreparedStatement ps = conn.prepareStatement (sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
               JOptionPane.showMessageDialog(null,"Login Berhasil");
               MenuView menu = MenuView(username);
               menu.setVisible(true);
               view.dispose();
            }else {
                JOptionPane.showMessageDialog(null,"Username atau Password Salah");
            }
            
        }catch(Exception e){
            JOptionPane.showInternalMessageDialog(null, "Error :"+ e.getMessage());
            System.out.println(e.getMessage());
            
        }
    }
}

