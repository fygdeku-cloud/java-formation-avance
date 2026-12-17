/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaireeat.estuaireeat;

/**
 *
 * @author fygdev
 */
public class Plat {
    private String nom;
    private int quantite;
    private double prix;
    
    public Plat(String nom, int q, double prix){
        this.nom=nom;
        this.prix=prix;
        this.quantite=q;
    }
    public String getNom(){
        return this.nom;
    }
    public double getPrix(){
        return this.prix;
    }
    public int getQuantite(){
        return this.quantite;
    }
    public void setNom(String nom){
        this.nom=nom;
    }
    public void setPrix(double prix){
        this.prix= prix;
    }
    public void setQuantite(int quantite){
        this.quantite=quantite;
    }

}
