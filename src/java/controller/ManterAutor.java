
package controller;

import br.com.commandfactory.controller.ICommand;
import dao.AutorDAO;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Autor;


@WebServlet(name = "ManterAutor", urlPatterns = {"/ManterAutor"})
public class ManterAutor extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
             
            AutorDAO adao = new AutorDAO();
            Autor a = new Autor();

            try {
                String paramAction = request.getParameter("btnop");
                
                String nomeDaClasse = "br.com.commandfactory.controller."+paramAction+"AutorAction";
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

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
