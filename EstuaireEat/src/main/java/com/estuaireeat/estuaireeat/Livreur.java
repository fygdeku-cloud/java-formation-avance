/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaireeat.estuaireeat;

/**
 *
 * @author fygdev
 */
public class Livreur {
    private String nom;
    private String profession;
    private int age;
    
    public Livreur(String nom, String profession, int age){
        this.nom=nom;
        this.profession=profession;
        this.age=age;
    }
    public String getNom(){
        return this.nom;
    }
    public String getProfession(){
        return this.profession;
    }
    public int getAge(){
        return this.age;
    }
    public void setNom(String nom){
        this.nom=nom;
    }
    public void setProfession(String profession){
        this.profession= profession;
    }
    public void setAge(int age){
        this.age=age;
    }
    
    public void livrer(Plat p, Commande c, Client cl){
        String n=p.getNom();
        String nom_client=cl.getNom();
        int q=p.getQuantite();
        double price=p.getPrix();
        int qut_t=c.getQuantite();
        double price_total=c.getPrixtotal();
        System.out.println("la Livraison de la commmande  a ete effectuee : "
                + "\n Nom du client : "+nom_client+" "
                + "\n Nom du plat : "+n+" "
                + "\n Quantite de ce plat : "+q+" "
                + "\n Prix Unitaire du plat : "+price+" "
                + "\n Quantite Total : "+qut_t+" "
                + "\n Prix Total : "+price_total
        );
    }

}
