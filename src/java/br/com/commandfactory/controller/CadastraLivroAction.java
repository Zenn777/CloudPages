package br.com.commandfactory.controller;

import dao.LivroDAO;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Autor;
import model.Livro;

public class CadastraLivroAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String msg = "";
        LivroDAO ldao = new LivroDAO();
        Livro l = new Livro();

        try {
            String titulo = request.getParameter("txttitulo");
            int paginas = Integer.parseInt(request.getParameter("txtpaginas"));
            String editora = request.getParameter("txteditora");
            String genero = request.getParameter("txtgenero");

            int autorId = Integer.parseInt(request.getParameter("txtautorid"));
            Autor autor = new Autor();
            autor.setId(autorId);

            int anoPublicacao = Integer.parseInt(request.getParameter("txtanopublicacao"));
            String idioma = request.getParameter("txtidioma");
            String localPublicacao = request.getParameter("txtlocalpublicacao");
            double preco = Double.parseDouble(request.getParameter("txtpreco"));

            l.setTitulo(titulo);
            l.setPaginas(paginas);
            l.setEditora(editora);
            l.setGenero(genero);
            l.setAutor(autor);
            l.setAnoPublicacao(anoPublicacao);
            l.setIdioma(idioma);
            l.setLocalPublicacao(localPublicacao);
            l.setPreco(preco);

            ldao.cadastrar(l);
            msg = "Livro cadastrado com sucesso.";
            System.out.println("Livro cadastrado com sucesso.");
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao cadastrar livro: " + ex.getMessage();
        }

        request.setAttribute("msg", msg);
        return "resultado.jsp";
    }
}
