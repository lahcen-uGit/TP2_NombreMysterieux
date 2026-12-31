package com.tp2.controller;

import java.io.IOException;

import com.tp2.model.Jeu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



@WebServlet("/jeu")
public class JeuControllerServlet extends HttpServlet {
  
    
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Creer un nouveau jeu (un nouveau nombre mystérieux est tiré)
        Jeu jeu = new Jeu();
        

        // Le ranger dans la session pour le garder entre les requêtes
        HttpSession session = request.getSession();
        session.setAttribute("jeu", jeu);
        
        

        //Afficher la page du jeu
        request.getRequestDispatcher("/WEB-INF/vues/jeu.jsp").forward(request, response);
    }
    
    
    
    
    

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Recuprer le jeu dans la session
        HttpSession session = request.getSession();
        Jeu jeu = (Jeu) session.getAttribute("jeu");

        // Si la session a expire
        if (jeu == null) {
            jeu = new Jeu();
            session.setAttribute("jeu", jeu);
        }

        //  nombre saisi dans le formulaire
        String texte = request.getParameter("nombre");

        try {
            int nombre = Integer.parseInt(texte);

            if (nombre < 1 || nombre > 100) {
                jeu.setMessage("Veuillez saisir un nombre entre 1 et 100");
            } else {
                
                jeu.comparer(nombre);
            }
        } catch (NumberFormatException e) {
            jeu.setMessage("Veuillez saisir un nombre valide");
        }

        // Choisir la vue selon le résultat
        String page;
        if (jeu.estTrouve()) {
            page = "/WEB-INF/vues/felicitations.jsp";
        } else if (jeu.estPerdu()) {
            page = "/WEB-INF/vues/echec.jsp";
        } else {
            page = "/WEB-INF/vues/jeu.jsp";
        }

        request.getRequestDispatcher(page).forward(request, response);
    }
}
