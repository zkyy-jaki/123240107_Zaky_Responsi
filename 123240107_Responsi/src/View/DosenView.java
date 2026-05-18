/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import Controller.*;
import javax.swing.*;
import java.awt.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

/**
 *
 * @author Lab Informatika
 */
public class MahasiswaView extends JFrame {
    JTextField txtNama= new JTextField();
    JTextField txtNim= new JTextField();
    JTextField txtAngkatan= new JTextField();
    JTextField txtCari= new JTextField();
    JButton btnTambah = new JButton("Tambah");
    JButton btnEdit = new JButton("Edit");
    JButton btnHapus = new JButton("Hapus");
    JButton btnCari = new JButton("Cari");
    JButton btnKembali = new JButton("Kembali ke Menu");
    MahasiswaController controller;
    MenuView menu;
    public MahasiswaView (MenuView menu){
        this.menu=menu;
        setTitle("Kelola Data Mahasiswa");
        setSize(700,520);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JLabel l1 = new JLabel("Nama");
        l1.setBounds(20,20,100,25);
        add(l1);
        txtNama.setBounds(120,20,200,25);
        add(txtNama);
        JLabel l2 = new JLabel("NIM");
        l2.setBounds(20,60,100,25);
        add(l2);
        txtNim.setBounds(20,60,100,25);
        JLabel l3 = new JLabel ("Angkatan");
        l3.setBounds (20,100,100,25);
        add(l3);
        txtAngkatan.setBounds(120,100,200,25);
        add(txtAngkatan);
        btnTambah.setBounds(350,20,100,30);
        add(btnTambah);
        
        btnEdit.setBounds(460,20,100,30);
        add(btnEdit);
        
        btnHapus.setBounds(570,20,100,30);
        add(btnHapus);
        
        btnKembali.setBounds(350,60,320,30);
        add(btnKembali);
        
        JLabel lCari = new JLabel ("Cari Data ");
        lCari.setBounds(20,150,70,25);        
        add(lCari);
        txtCari.setBounds(90,150,230,250);
        add(txtCari);
        btnCari.setBounds(90,150,230,25);
        add(btnCari);
        JScrollPane scroll = new JScrollPane(tableMahasiswa);
        scroll.setBounds(20,200,650,250);
        add(scroll);
        controller = new MahasiswaController(this);
        controller.loadTable();
        btnTambah.addActionListener(e->{
            controller.insert();
        });
        btnEdit.addActionListener(e->{
            controller.update();
        });
        btnHapus.addActionListener(e-> {
            controller.delete();
        });
        btnCari.addActionListener(e-> {
            controller.search();
        });
        btnKembali.addActionListener(e-> {
            this.dispose();
            if(menu != null){
                menu.setVisible(true);
            }
        });
        tableMahasiswa.addMouseListener(new java.awt.event.MouseAdapter(){
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e){
                int baris = tableMahasiswa.getSelectedRow();
                controller.isiField(baris);
            }
        });
        
        
    }
    public JTextField getTxtNama(){
        return txtNama;
    }
    public JTextField getTxtNim(){
        return txtNim;
    }
    public JTextField getTxtAngkatan(){
        return txtAngkatan;
    }
    public JTable getTableMahasiswa(){
        return tableMahasiswa;
    }
    
}
