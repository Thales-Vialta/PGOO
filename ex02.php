<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>
    <title>Testando Funções aritméticas </title>
</head>
<body class="bg-gray-400 flex justify-center h-screen">
        <div class=" bg-gray-100 h-fit border-4 border-indigo-600 rounded-sm justify-content hover:bg-sky-500 duration-200">
            <p><?php
                $anoatual = date("Y");
                $anoant = $anoatual - 1;
                
            echo"<br/>Estamos no ano de $anoatual ";
            echo"<br/>Ano passado foi o ano de $anoant";             
            echo"<br/>Ano que vem vai ser o ano de ". $anoatual +=1;
            ?></p>
        </div>
        <br>
</body>
</html>