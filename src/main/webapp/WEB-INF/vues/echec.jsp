<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Partie perdue</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="cadre">
        <h1>Partie perdue</h1>

        <p>Vous avez atteint les ${jeu.nombreTentatives} tentatives sans trouver le nombre.</p>
        <p>Le nombre mystérieux était : <strong>${jeu.nombreMystere}</strong></p>

  
        <a class="bouton" href="jeu">Rejouer</a>
    </div>
</body>
</html>
