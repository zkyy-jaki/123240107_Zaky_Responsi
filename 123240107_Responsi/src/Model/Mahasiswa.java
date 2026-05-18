/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;



/**
 *
 * @author Lab Informatika
 */
public class Mahasiswa {
        private int id;
        private String nama;
        private String nim ;
        private String angkatan;
        
        
        
       public int getid(){
           return id;
       }
       public void setid(){
         this.id=id;
       }
       public String getnama(){
           return nama;
       }
       public void setnama(){
         this.nama=nama;
       }
       public String getnim(){
           return nim;
       }
       public void setnim(){
         this.nim=nim;
       }
       public String getangkatan(){
           return angkatan ;
       }
       public void setangkatan(){
         this.angkatan=angkatan;
       }
}
