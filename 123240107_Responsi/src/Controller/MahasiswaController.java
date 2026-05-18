/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Connection.Koneksi;
import java.sql.*;
import javax.swing.*;
import Model.*;
import View.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Lab Informatika
 */
public class MahasiswaController implements MahasiswaInterface {
    MahasiswaView view;
    Connection conn = Koneksi.getConnnection();
    DefaultTableModel model;
    public MahasiswaController(MahasiswaView view){
        this.view=view;
    }
    public void loadTable(){
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("NIM");
        model.addColumn("Angkatan");
        try {
            String sql= "SELECT * FROM mahasiswa";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getString("nim"),
                rs.getString("angkatan")
            });
        }
            view.getTableMahasiswa().setModel(model);
    }catch(Exception e){
            System.out.println("Error"+ e.getMessage());
    }

}
@Override
public void insert(){
    try {
        String nama = view.getTxtNama().getText();
        String nim = view.getTxtNim().getText();
        String angkatan = view.getTxtAngkatan().getText();
        if (nama.isEmpty()|| nim.isEmpty()){
        JOptionPane.showInternalMessageDialog(null, "Field Nama / NIM Tidak Boleh Kosong");
        return;
}
        String sql = "INSERT INTO mahasiswa (nama,nim,angkatan)VALUES(?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1,nama);
        ps.setString(2,nim);
        ps.setString(3,angkatan);
        ps.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data Berhasil Ditambah");
        reset();
        loadTable();
        
    }catch(Exception e){
        
        System.out.println("Error" + e.getMessage());
    }
}
@Override
public void update(){
    try{
        int baris = view.getTableMahasiswa().getSelectedRow();
        if(baris==-1){
            JOptionPane.showMessageDialog(null, "Puluh data dulu");
            return ;
                    
        }
        int id = Integer.parseInt(view.getTableMahasiswa().getValueAt(baris, 0).toString());
        String sql = "UPDATE mahasiswa SET nama = ? , nim =?,angkatan=? WHERE id = ? ";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1,view.getTxtNama());
        ps.setString(2,view.getTxtNim());
        ps.setString(3,view.getTxtAngkatan());
        ps.executeUpdate();
        JOptionPane.showMessageDialog(null,"Data berhasil diubah");
        reset();
        loadTable();
        
    }catch(Exception e){
        System.out.println("Error" +e.getMessage());
    }
}


}
    
//        try{
//            String sql= "SELECT * FROM mahasiswa";
//            PreparedStatement ps = conn.prepareStatement(sql);
//            ResultSet rs = ps.executeQuery();
//            while(rs.next()){
//                model.addRow(new Object[]{
//                rs.getInt("id");
//                rs.getString("nama");
//                rs.getString("nim");
//                rs.getString("angkatan");
//            });
//            }view.getTableMahasiswa().setModel(model);
//        }catch (Exception e){
//            System.out.println("Error Load Table : "+ e.getMessage());
//    }
//    }
//@Override
//public void insert(){
//    try {
//        String nama = view.getTxtnama().getText();
//        String nim = view.getTxtnim().getText();
//        String angkatan = view.getTxtangkatan().getText();
//        if (nama.isEmpty()|| nim.isEmpty()){
//        JOptionPane.showInternalMessageDialog(null, "Field Nama / NIM Tidak Boleh Kosong");
//        return;
//}
//        String sql = "INSERT INTO mahasiswa (nama,nim,angkatan)VALUES(?,?,?)";
//        PreparedStatement ps = conn.prepareStatement(sql);
//        ps.setString(1,nama);
//        ps.setString(1,nim);
//        ps.setString(1,angkatan);
//        ps.executeUpdate();
//        JOptionPane.showMessageDialog(null, "Data Berhasil Ditambah");
//reset();
//loadTable();
//}catch
//}
//}
