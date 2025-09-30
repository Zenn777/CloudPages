package controller;

import br.com.commandfactory.controller.ICommand;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ManterLivro", urlPatterns = {"/ManterLivro"})
public class ManterLivro extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            
            try {
                String paramAction = request.getParameter("btnop");
                
                String nomeDaClasse = "br.com.commandfactory.controller." + paramAction + "LivroAction";
                Class classAction = Class.forName(nomeDaClasse);
                ICommand commandAction = (ICommand) classAction.newInstance();

                String pageAction = commandAction.executar(request, response);
                request.getRequestDispatcher(pageAction).forward(request, response);
                
            } catch (Exception e) {
                String msg = "Erro Genérico: " + e.getMessage();
                request.setAttribute("msg", msg);
                request.getRequestDispatcher("resultado.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet responsável por gerenciar ações da entidade Livro";
    }

}
