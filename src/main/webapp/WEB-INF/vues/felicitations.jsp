<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!-- VUE : page affichée quand le joueur trouve le nombre -->
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Félicitations</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="cadre">
        <h1>Félicitations !</h1>

        <p>Vous avez trouvé le nombre mystérieux : <strong>${jeu.nombreMystere}</strong></p>
        <p>Nombre de tentatives : <strong>${jeu.nombreTentatives}</strong></p>

        <a class="bouton" href="jeu">Rejouer</a>
    </div>
</body>
</html>
