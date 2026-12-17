/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaireeat.estuaireeat;

/**
 *
 * @author fygdev
 */
public class Client {
    private String nom;
    private String prenom;
    private String telephone;
    
    public Client(String nom, String prenom, String telephone){
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
    }
    
    public String getNom(){
        return this.nom;
    }
    public String getPrenom(){
        return this.prenom;
    }
    public String getTelephone(){
        return this.telephone;
    }
    public void setNom(String nom){
        this.nom=nom;
    }
    public void setPrenom(String prenom){
        this.prenom= prenom;
    }
    public void setTelephone(String telephone){
        this.telephone=telephone;
    }
    public void passerCommande(Plat p, Commande c){
        String n=p.getNom();
        int q=p.getQuantite();
        double price=p.getPrix();
        int qut_t=c.getQuantite();
        double price_total=c.getPrixtotal();
        System.out.println("la commande a ete effectuer : "
                + "\n Nom du plat : "+n+" "
                + "\n Quantite de ce plat : "+q+" "
                + "\n Prix Unitaire du plat : "+price+" "
                + "\n Quantite Total : "+qut_t+" "
                + "\n Prix Total : "+price_total
        );
    }   
        
}
