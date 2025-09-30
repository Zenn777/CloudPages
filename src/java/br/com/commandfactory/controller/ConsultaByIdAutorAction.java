package br.com.commandfactory.controller;

import dao.AutorDAO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Autor;


public class ConsultaByIdAutorAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String msg = "";
        AutorDAO adao = new AutorDAO();
        Autor a = new Autor();
        try {
            int id = Integer.parseInt(request.getParameter("txtid"));
            a.setId(id);
            Autor autor = adao.consultarById(a);
            request.setAttribute("autor", autor);
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao consultar";
            request.setAttribute("msg", msg);
        }
        return "resultadoconsultarbyid.jsp";
    }
}
