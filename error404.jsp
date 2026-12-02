<%@ page contentType="text/html; charset=UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Erreur 404</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; margin-top: 80px; }
        h1 { color: #c0392b; font-size: 48px; }
        a { color: #2980b9; }
    </style>
</head>
<body>
    <h1>Erreur 404</h1>
    <p>La page demandée est introuvable sur le serveur StudentWeb.</p>
    <p>Vérifiez l'adresse saisie ou retournez à la page d'accueil.</p>
    <a href="${pageContext.request.contextPath}/">Retour à l'accueil</a>
    <!--
      Remplissage pour dépasser 512 octets : Chrome remplace les pages d'erreur
      HTTP trop courtes par sa propre page. Ce commentaire garantit que le
      contenu de cette page est affiché tel quel dans le navigateur.
    -->
</body>
</html>