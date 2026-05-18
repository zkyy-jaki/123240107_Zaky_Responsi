/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import Controller.*;
    import javax.swing.*;
    import java.awt.*;
/**
 *
 * @author Lab Informatika
 */
public class MenuView extends JFrame{
       public MenuView(String username){
           setTitle("Menu Utama");
           setSize(400,300);
           setDefaultCloseOperation(EXIT_ON_CLOSE);
           setLayout(null);
           setLocationRelativeTo(null);
           JLabel l1 =  new JLabel("Selamat Datang , " + username,SwingConstants.CENTER);
           l1.setFont(new Font("Arial",Font.BOLD,20));
           l1.setBounds(20,30,340,30);
           add(l1);
           JButton btnMahasiswa =new JButton("Mahasiswa");
           btnMahasiswa.setBounds(80,80,220,35);
           add(btnMahasiswa);
           JButton btnDosen =new JButton("Dosen");
           btnDosen.setBounds(80,130,220,35);
           add(btnDosen);
           JButton btnLogout = new JButton("Logout");
           btnLogout.setBounds(80,30,220,35);
           add(btnLogout);
           btnMahasiswa.addActionListener(e->{
               new MahasiswaView(this).setVisible(true);
              this.setVisible(false);
           });  
           btnDosen.addActionListener(e->{
               new DosenView(this).setVisible(true);
              this.setVisible(false);
           });
           btnLogout.addActionListener(e->{
               int confirm = JOptionPane.showConfirmDialog(this,"Yakin mau Logout?","Konfirmasi",JOptionPane.YES_NO_OPTION);
               if (confirm== JOptionPane.YES_OPTION){
                   dispose();
                   new LoginView().setVisible(true);
               }
           });
           
           
       }
}
