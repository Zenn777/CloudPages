package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Autor;
import util.FabricaConexao;


public class AutorDAO {
    
    public static Connection getConexao() throws ClassNotFoundException, SQLException{
        return FabricaConexao.getConexao();
    }
    
    public void cadastrar(Autor autor) throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement("insert into autor (nome, anoNascimento, sexo, nacionalidade, email, telefone, sitePessoal, paisResidencia, idiomaPrincipal) values (?,?,?,?,?,?,?,?,?)");
        comando.setString(1, autor.getNome());
        comando.setInt(2, autor.getAnoNascimento());
        comando.setString(3, autor.getSexo());
        comando.setString(4, autor.getNacionalidade());
        comando.setString(5, autor.getEmail());
        comando.setString(6, autor.getTelefone());
        comando.setString(7, autor.getSitePessoal());
        comando.setString(8, autor.getPaisResidencia());
        comando.setString(9, autor.getIdiomaPrincipal());
        comando.execute();
        con.close();
    }
    
    public void deletar(Autor autor) throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement("delete from autor where id = ?");
        comando.setInt(1, autor.getId());
        comando.execute();
        con.close();
    }
    
    public void atualizar(Autor autor) throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement("update autor set nome = ?, anoNascimento = ?, sexo = ?, nacionalidade = ?, email = ?, telefone = ?, sitePessoal = ?, paisResidencia = ?, idiomaPrincipal = ? where id = ?");
        comando.setString(1, autor.getNome());
        comando.setInt(2, autor.getAnoNascimento());
        comando.setString(3, autor.getSexo());
        comando.setString(4, autor.getNacionalidade());
        comando.setString(5, autor.getEmail());
        comando.setString(6, autor.getTelefone());
        comando.setString(7, autor.getSitePessoal());
        comando.setString(8, autor.getPaisResidencia());
        comando.setString(9, autor.getIdiomaPrincipal());
        comando.setInt(10, autor.getId());
        comando.execute();
        con.close();
    }  
    
    public Autor consultarById(Autor autor) throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement("select * from autor where id = ?");
        comando.setInt(1, autor.getId());
        ResultSet rs = comando.executeQuery();
        Autor a = new Autor();
        if (rs.next()) {
            a.setId(rs.getInt("id"));
            a.setNome(rs.getString("nome"));
            a.setAnoNascimento(rs.getInt("anoNascimento")); 
            a.setSexo(rs.getString("sexo"));
            a.setNacionalidade(rs.getString("nacionalidade"));
            a.setEmail(rs.getString("email"));
            a.setTelefone(rs.getString("telefone"));
            a.setSitePessoal(rs.getString("sitePessoal"));
            a.setPaisResidencia(rs.getString("paisResidencia"));
            a.setIdiomaPrincipal(rs.getString("idiomaPrincipal"));
        }       
        con.close();
        return a;
    }
    
    
    public List<Autor> consultarTodos() throws ClassNotFoundException, SQLException {
        Connection con = getConexao();
        PreparedStatement comando = con.prepareStatement("select * from autor");        
        ResultSet rs = comando.executeQuery();        
        List<Autor> lautor = new ArrayList<Autor>();
        int cont = 0;
        while(rs.next()){
            Autor a = new Autor();
            a.setId(rs.getInt("id"));
            a.setNome(rs.getString("nome"));
            a.setAnoNascimento(rs.getInt("anoNascimento")); 
            a.setSexo(rs.getString("sexo"));
            a.setNacionalidade(rs.getString("nacionalidade"));
            a.setEmail(rs.getString("email"));
            a.setTelefone(rs.getString("telefone"));
            a.setSitePessoal(rs.getString("sitePessoal"));
            a.setPaisResidencia(rs.getString("paisResidencia"));
            a.setIdiomaPrincipal(rs.getString("idiomaPrincipal")); 
            lautor.add(a);
            cont++;
        }
        System.out.println("Cont..: " + cont);
        con.close();
        return lautor;
    }
            
    
    
}
