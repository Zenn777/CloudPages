<%-- 
    Document   : resultadoconsultartodos
    Created on : 26 de set. de 2024, 21:38:17
    Author     : ptoledo
--%>

<%@page import="java.util.List"%>
<%@page import="model.Autor"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Consultar Todos</title>
    </head>
    <h1>Resultado Consultar Todos</h1>
    <h2>
        <%List<Autor> lautor = (List<Autor>) request.getAttribute("lautor");%>

        <%
            for (Autor autor : lautor) {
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
        <%}%>
    </h2>
</html>
