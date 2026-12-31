package com.tp2.model;

import java.util.Random;





public class Jeu {

    // Nombre maximum de tentatives 
    public static final int MAX_TENTATIVES = 10;

  
    private int nombreMystere;    
    private int nombreTentatives;  
    private int nombreSaisi;      
    private String message;       

   
    
    
    public Jeu() {
        Random random = new Random();
        nombreMystere = random.nextInt(100) + 1;  
        nombreTentatives = 0;
        message = "Devinez le nombre mystérieux entre 1 et 100";
    }

    
    
   
    public void comparer(int nombre) {
        nombreSaisi = nombre;
        nombreTentatives++;                  

        if (nombre < nombreMystere) {
            message = "Le nombre que vous avez saisi est plus petit que le nombre recherché";
        } else if (nombre > nombreMystere) {
            message = "Le nombre que vous avez saisi est plus grand que le nombre recherché";
        } else {
            message = "Bravo, vous avez trouvé le nombre mystérieux !";
        }
    }

    
   
    
    public boolean estTrouve() {
        return nombreSaisi == nombreMystere;
    }
    
    
    

    
    
    public boolean estPerdu() {
        return !estTrouve() && nombreTentatives >= MAX_TENTATIVES;
    }

    
    // Getters (utilises par les pages JSP) 
    public int getNombreMystere() {
        return nombreMystere;
    }

    public int getNombreTentatives() {
        return nombreTentatives;
    }

    public int getNombreSaisi() {
        return nombreSaisi;
    }

    public String getMessage() {
        return message;
    }

    // Setter utilisé quand la saisie n'est pas valide
    public void setMessage(String message) {
        this.message = message;
    }
}
