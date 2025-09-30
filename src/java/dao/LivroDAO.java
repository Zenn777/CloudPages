package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Autor;
import model.Livro;
import util.FabricaConexao;

public class LivroDAO {
    
    public static Connection getConexao() throws ClassNotFoundException, SQLException {
        return FabricaConexao.getConexao();
    }
    
    // Cadastrar
    public void cadastrar(Livro livro) throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement(
            "INSERT INTO livro (titulo, paginas, editora, genero, autor_id, anoPublicacao, idioma, localPublicacao, preco) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)"
        );
        comando.setString(1, livro.getTitulo());
        comando.setInt(2, livro.getPaginas());
        comando.setString(3, livro.getEditora());
        comando.setString(4, livro.getGenero());
        comando.setInt(5, livro.getAutor().getId());
        comando.setInt(6, livro.getAnoPublicacao());
        comando.setString(7, livro.getIdioma());
        comando.setString(8, livro.getLocalPublicacao());
        comando.setDouble(9, livro.getPreco());
        comando.execute();
        con.close();
    }
    
    // Deletar
    public void deletar(Livro livro) throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement("DELETE FROM livro WHERE id = ?");
        comando.setInt(1, livro.getId());
        comando.execute();
        con.close();
    }
    
    // Atualizar
    public void atualizar(Livro livro) throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement(
            "UPDATE livro SET titulo = ?, paginas = ?, editora = ?, genero = ?, autor_id = ?, " +
            "anoPublicacao = ?, idioma = ?, localPublicacao = ?, preco = ? WHERE id = ?"
        );
        comando.setString(1, livro.getTitulo());
        comando.setInt(2, livro.getPaginas());
        comando.setString(3, livro.getEditora());
        comando.setString(4, livro.getGenero());
        comando.setInt(5, livro.getAutor().getId());
        comando.setInt(6, livro.getAnoPublicacao());
        comando.setString(7, livro.getIdioma());
        comando.setString(8, livro.getLocalPublicacao());
        comando.setDouble(9, livro.getPreco());
        comando.setInt(10, livro.getId());
        comando.execute();
        con.close();
    }
    
    // Consultar por ID
    public Livro consultarById(Livro livro) throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement("SELECT * FROM livro WHERE id = ?");
        comando.setInt(1, livro.getId());
        ResultSet rs = comando.executeQuery();
        Livro l = new Livro();
        if (rs.next()) {
            l.setId(rs.getInt("id"));
            l.setTitulo(rs.getString("titulo"));
            l.setPaginas(rs.getInt("paginas"));
            l.setEditora(rs.getString("editora"));
            l.setGenero(rs.getString("genero"));
            
            // Relacionamento com Autor (chave estrangeira)
            Autor autor = new Autor();
            autor.setId(rs.getInt("autor_id"));
            l.setAutor(autor);
            
            l.setAnoPublicacao(rs.getInt("anoPublicacao"));
            l.setIdioma(rs.getString("idioma"));
            l.setLocalPublicacao(rs.getString("localPublicacao"));
            l.setPreco(rs.getDouble("preco"));
        }
        con.close();
        return livro;
    }
    
    // Consultar todos
    public List<Livro> consultarTodos() throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement("SELECT * FROM livro");
        ResultSet rs = comando.executeQuery();
        List<Livro> livros = new ArrayList<>();
        int cont = 0;
        while (rs.next()) {
            Livro livro = new Livro();
            livro.setId(rs.getInt("id"));
            livro.setTitulo(rs.getString("titulo"));
            livro.setPaginas(rs.getInt("paginas"));
            livro.setEditora(rs.getString("editora"));
            livro.setGenero(rs.getString("genero"));
            
            Autor autor = new Autor();
            autor.setId(rs.getInt("autor_id"));
            livro.setAutor(autor);
            
            livro.setAnoPublicacao(rs.getInt("anoPublicacao"));
            livro.setIdioma(rs.getString("idioma"));
            livro.setLocalPublicacao(rs.getString("localPublicacao"));
            livro.setPreco(rs.getDouble("preco"));
            
            livros.add(livro);
            cont++;
        }
        System.out.println("Quantidade de livros: " + cont);
        con.close();
        return livros;
    }
}
