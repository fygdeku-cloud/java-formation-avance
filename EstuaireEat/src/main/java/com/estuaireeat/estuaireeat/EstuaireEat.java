/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.estuaireeat.estuaireeat;

import interfaces.Commander;
import interfaces.Inscription;
import java.sql.SQLException;

/**
 *
 * @author fygdev
 */
public class EstuaireEat {

    public static void main(String[] args) {
        try {
            Commander c = new Commander();
            c.setVisible(true);
        } catch (SQLException ex) {
            System.getLogger(EstuaireEat.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
