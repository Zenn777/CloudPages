package br.com.commandfactory.controller;

import dao.LivroDAO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Livro;

public class ConsultaByIdLivroAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String msg = "";
        LivroDAO ldao = new LivroDAO();
        Livro l = new Livro();
        try {
            int id = Integer.parseInt(request.getParameter("txtid"));
            l.setId(id);
            Livro livro = ldao.consultarById(l);
            request.setAttribute("livro", livro);
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao consultar: " + ex.getMessage();
            request.setAttribute("msg", msg);
        }
        return "resultadoconsultarbyidlivro.jsp";
    }
}
