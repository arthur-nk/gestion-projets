<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>

    <style>

        body{
            font-family: Arial, Helvetica, sans-serif;
            background:#f4f4f4;
        }

        .container{

            width:350px;
            margin:100px auto;
            background:white;
            padding:25px;
            border-radius:8px;
            box-shadow:0 0 10px rgba(0,0,0,0.2);

        }

        h2{

            text-align:center;

        }

        input{

            width:100%;
            padding:10px;
            margin-top:10px;
            margin-bottom:15px;
            box-sizing:border-box;

        }

        button{

            width:100%;
            padding:10px;
            background:#007BFF;
            color:white;
            border:none;
            cursor:pointer;
            font-size:16px;

        }

        button:hover{

            background:#0056b3;

        }

        .erreur{

            color:red;
            text-align:center;

        }

    </style>

</head>

<body>

<div class="container">

    <h2>Connexion</h2>

    <%
        String erreur=(String)request.getAttribute("erreur");
        if(erreur!=null){
    %>

        <p class="erreur"><%= erreur %></p>

    <%
        }
    %>

    <form action="login" method="post">

        <input
                type="email"
                name="email"
                placeholder="Email"
                required>

        <input
                type="password"
                name="motdepasse"
                placeholder="Mot de passe"
                required>

        <button type="submit">
            Se connecter
        </button>

    </form>

</div>

</body>

</html>