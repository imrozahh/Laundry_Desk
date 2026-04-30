/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coba;
import java.sql.Connection;
import Connector.koneksi;
public class main {
    public static void main(String[] args){
        Connection conn = koneksi.connectionDB();
    }
}
