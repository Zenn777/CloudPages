package br.com.commandfactory.controller;

import dao.LivroDAO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Autor;
import model.Livro;

public class AtualizaLivroAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String msg = "";
        LivroDAO ldao = new LivroDAO();
        Livro l = new Livro();

        try {
            int id = Integer.parseInt(request.getParameter("txtid"));
            String titulo = request.getParameter("txttitulo");
            int paginas = Integer.parseInt(request.getParameter("txtpaginas"));
            String editora = request.getParameter("txteditora");
            String genero = request.getParameter("txtgenero");
            
            // FK do autor
            int autorId = Integer.parseInt(request.getParameter("txtautorid"));
            Autor autor = new Autor();
            autor.setId(autorId);
            
            int anoPublicacao = Integer.parseInt(request.getParameter("txtanopublicacao"));
            String idioma = request.getParameter("txtidioma");
            String localPublicacao = request.getParameter("txtlocalpublicacao");
            double preco = Double.parseDouble(request.getParameter("txtpreco"));

            l.setId(id);
            l.setTitulo(titulo);
            l.setPaginas(paginas);
            l.setEditora(editora);
            l.setGenero(genero);
            l.setAutor(autor);
            l.setAnoPublicacao(anoPublicacao);
            l.setIdioma(idioma);
            l.setLocalPublicacao(localPublicacao);
            l.setPreco(preco);

            ldao.atualizar(l);
            msg = "Livro atualizado com sucesso.";

        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao atualizar livro: " + ex.getMessage();
        }

        request.setAttribute("msg", msg);
        return "resultado.jsp";
    }
}
