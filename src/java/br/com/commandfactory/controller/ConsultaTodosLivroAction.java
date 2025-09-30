package br.com.commandfactory.controller;

import dao.LivroDAO;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Livro;

public class ConsultaTodosLivroAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        LivroDAO ldao = new LivroDAO();
        try {
            List<Livro> llivro = ldao.consultarTodos();
            request.setAttribute("llivro", llivro);
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            System.out.println("ERRO: " + ex.getMessage());
        }
        return "resultadoconsultartodoslivro.jsp";
    }
}
