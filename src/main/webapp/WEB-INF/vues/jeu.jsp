<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- VUE : page principale du jeu -->
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Jeu </title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="cadre">
        <h1>Jeu du nombre mystérieux</h1>

        <!-- Message envoye par le modele : plus petit / plus grand -->
        <p>${jeu.message}</p>

       
        <form action="jeu" method="post">
            <label>Renseignez un nombre :</label>
            <input type="number" name="nombre" min="1" max="100" required autofocus>

            <p>Nombre de tentatives effectuées : ${jeu.nombreTentatives}</p>

            <button type="submit">Envoyer</button>
        </form>
    </div>
</body>
</html>
