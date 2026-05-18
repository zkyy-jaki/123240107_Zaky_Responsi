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
public class LoginView extends JFrame{
       JTextField txtUsername = new JTextField();
       JPasswordField txtPassword = new JPasswordField();
       JButton btnLogin = new JButton("Login");
       public LoginView(){
           setTitle("Login Page");
           setLayout(null);
           setSize(380,280);
           setDefaultCloseOperation(EXIT_ON_CLOSE);
           setLocationRelativeTo(null);
           JLabel lblJudul = new JLabel ("Selamat Datang - Silahkan Login Dulu",SwingConstants.CENTER);
           lblJudul.setFont(new Font("Arial",Font.BOLD,20));
           lblJudul.setBounds(50,70,100,25);
           JLabel l1 = new JLabel("Username");
           l1.setBounds(50,95,270,30);
           add(l1);
           txtUsername.setBounds(50,95,270,30);
           add(txtUsername);
           JLabel l2 = new JLabel("Password");
           l1.setBounds(50,135,100 ,25);
           add(l1);
           txtUsername.setBounds(50,135,100,25);
           add(txtPassword);
           btnLogin.setBounds(50,205,270,32);
           add(btnLogin);
           LoginController controller = new LoginController(this);
           btnLogin.addActionListener(e->controller.login());
           
       }
       public JTextField getTxtUsername(){
           return txtUsername;
       }
       public JPasswordField getTxtPassword(){
           return txtPassword;
       }
    
}
