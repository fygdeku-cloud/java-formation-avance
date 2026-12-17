/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.estuaireeat.estuaireeat;

import interfaces.Commander;
import interfaces.Connexion;
import interfaces.Inscription;
import java.sql.Connection;
import java.sql.SQLException;


/**
 *
 * @author fygdev
 */
public class EstuaireEat {

    public static void main(String[] args) {
        Connexion c = new Connexion();
        c.setVisible(true);
//          Connection cn = ConnexionBD.getConnection();
//          if(cn != null){
//              System.out.println("Connexion OK !!");
//          }else{
//              System.out.println("Connexion echec !!");
//          }
    }
}
