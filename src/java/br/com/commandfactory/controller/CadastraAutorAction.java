
package br.com.commandfactory.controller;

import dao.AutorDAO;
import java.sql.SQLException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Autor;


public class CadastraAutorAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String msg = "";
        AutorDAO adao = new AutorDAO();
        Autor a = new Autor();
        try {
            String nome = request.getParameter("txtnome");
            int anoNascimento = Integer.parseInt(request.getParameter("txtanonascimento"));
            String sexo = request.getParameter("txtsexo");
            String nacionalidade = request.getParameter("txtnacionalidade");
            String email = request.getParameter("txtemail");
            String telefone = request.getParameter("txttelefone");
            String sitePessoal = request.getParameter("txtsitepessoal");
            String paisResidencia = request.getParameter("txtpaisresidencia");
            String idiomaPrincipal = request.getParameter("txtidiomaprincipal");
            a.setNome(nome);
            a.setAnoNascimento(anoNascimento);
            a.setSexo(sexo);
            a.setNacionalidade(nacionalidade);
            a.setEmail(email);
            a.setTelefone(telefone);
            a.setSitePessoal(sitePessoal);
            a.setPaisResidencia(paisResidencia);
            a.setIdiomaPrincipal(idiomaPrincipal);
            adao.cadastrar(a);
            msg = "Cadastrado com sucesso.";
            System.out.println("Cadastrado com sucesso.");
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao cadastrar." + ex.getMessage();
        }
        request.setAttribute("msg", msg);
        return "resultado.jsp";
    }

}
