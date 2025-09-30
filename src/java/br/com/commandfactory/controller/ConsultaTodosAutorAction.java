
package br.com.commandfactory.controller;

import dao.AutorDAO;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Autor;


public class ConsultaTodosAutorAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        AutorDAO adao = new AutorDAO();
        try {
            List<Autor> lautor = adao.consultarTodos();
            request.setAttribute("lautor", lautor);
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            System.out.println("ERRO: " + ex.getMessage());
        }
        return "resultadoconsultartodos.jsp";
    }
}
