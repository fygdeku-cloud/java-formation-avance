/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaireeat.estuaireeat;

import java.util.Date;

/**
 *
 * @author fygdev
 */
public class Livraison {
    private Date date;
    private String lieu;
    private int quantite;
    
    public Livraison(Date d, String l, int q){
        this.date=d;
        this.lieu=l;
        this.quantite=q;
    }
    public Date getDate(){
        return this.date;
    }
    public String getLieu(){
        return this.lieu;
    }
    public int getQuantite(){
        return this.quantite;
    }
    public void setDate(Date d){
        this.date=d;
    }
    public void setLieu(String l){
        this.lieu= l;
    }
    public void setQuantite(int q){
        this.quantite=q;
    }

}
