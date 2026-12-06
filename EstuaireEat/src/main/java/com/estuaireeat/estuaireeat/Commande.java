/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaireeat.estuaireeat;

/**
 *
 * @author fygdev
 */
public class Commande {
    private int quantite;
    private double prix_total;
    
    public Commande(int q, double p_t){
        this.quantite=q;
        this.prix_total=p_t;
    }
    public int getQuantite(){
        return this.quantite;
        
    }
    public double getPrixtotal(){
        return this.prix_total;
    }
    public void setQuantite(int q){
        this.quantite=q;
    }
    public void setPrixtotal(double p_t){
        this.prix_total=p_t;
    }
}
