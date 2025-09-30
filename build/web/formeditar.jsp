<%-- 
    Document   : formeditar
    Created on : 26 de set. de 2024, 20:11:53
    Author     : ptoledo
--%>

<%@page import="model.Autor"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Formulário Editar</title>
    </head>
    <body>
        <h1>Formulário Editar</h1>
        <h2>
            <%Autor autor = (Autor) request.getAttribute("autor");%>

            <%
                if (autor.getNome() != null) {
            %>

            <form action="ManterAutor" method="GET">
                ID..............: <input type="text" name="txtid" readonly value="<%out.println(autor.getId());%>"><BR>
                Nome..:<input type="text" name="txtnome" value="<%out.println(autor.getNome());%>"><BR>
                Ano de nascimento.........:<input type="text" name="txtanonascimento" value="<%out.println(autor.getAnoNascimento());%>"><BR>
                Sexo..:<input type="text" name="txtsexo" value="<%out.println(autor.getNome());%>"><BR>
                Nacionalidade..:<input type="text" name="txtnacionalidade" value="<%out.println(autor.getNacionalidade());%>"><BR>
                Email..:<input type="text" name="txtemail" value="<%out.println(autor.getEmail());%>"><BR>
                Telefone..:<input type="text" name="txttelefone" value="<%out.println(autor.getTelefone());%>"><BR>
                Site pessoal..:<input type="text" name="txtsitepessoal" value="<%out.println(autor.getSitePessoal());%>"><BR>
                Pais residência..:<input type="text" name="txtpaisresidencia" value="<%out.println(autor.getPaisResidencia());%>"><BR>
                <button type="submit" name="btnop" value="Atualiza">ATUALIZAR</button>
                <%} else {%>
                ID NÃO ENCONTRADO
                <%}%>
            </form>

        </h2>
    </body>
</html>
