<%-- 
    Document   : resultadoconsultarbyid
    Created on : 19 de set. de 2024, 21:13:57
    Author     : ptoledo
--%>

<%@page import="model.Autor"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Resultado Consultar By Id</title>
    </head>
    <body>
        <h1>Resultado Consultar By Id</h1>
        <h2>
            <%Autor autor = (Autor) request.getAttribute("autor");%>

            <%
                if (autor.getNome() != null) {
            %>
            ID..............: <%out.println(autor.getId());%><BR>
            Nome..: <%out.println(autor.getNome());%><BR>
            Ano de nascimento......: <%out.println(autor.getAnoNascimento());%><BR>
            Sexo..: <%out.println(autor.getSexo());%><BR>
            Nacionalidade..: <%out.println(autor.getNacionalidade());%><BR>
            Email..: <%out.println(autor.getEmail());%><BR>
            Telefone..: <%out.println(autor.getTelefone());%><BR>
            Site pessoal..: <%out.println(autor.getSitePessoal());%><BR>
            Pais residência..: <%out.println(autor.getPaisResidencia());%><BR>
            Idioma principal..: <%out.println(autor.getIdiomaPrincipal());%><BR>
            <%} else {%>
            ID NÃO ENCONTRADO
            <%}%>
        </h2>
    </body>
</html>
