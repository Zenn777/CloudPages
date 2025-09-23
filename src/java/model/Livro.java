package model;

import java.util.Date;

public class Livro {

    // Atributos
    private String titulo;
    private int paginas;
    private Editora editora;
    private String genero;
    private Autor autor;
    private int anoPublicacao;
    private String idioma;
    private Date dataCadastro;
    private String localPublicacao;
    private double preco;

    //Construtor privado
    private Livro() {}

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public int getPaginas() {
        return paginas;
    }
    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }
    public Editora getEditora() {
        return editora;
    }
    public void setEditora(Editora editora) {
        this.editora = editora;
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public Autor getAutor() {
        return autor;
    }
    public void setAutor(Autor autor) {
        this.autor = autor;
    }
    public int getAnoPublicacao() {
        return anoPublicacao;
    }
    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
    public String getIdioma() {
        return idioma;
    }
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
    public Date getDataCadastro() {
        return dataCadastro;
    }
    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
    public String getLocalPublicacao() {
        return localPublicacao;
    }
    public void setLocalPublicacao(String localPublicacao) {
        this.localPublicacao = localPublicacao;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    // toString para exibir informações
    @Override
    public String toString() {
        return "Livro{" +
                "titulo='" + titulo + '\'' +
                ", paginas=" + paginas +
                ", editora=" + editora +
                ", genero='" + genero + '\'' +
                ", autor=" + (autor != null ? autor.getNome() : "N/A") +
                ", anoPublicacao=" + anoPublicacao +
                ", idioma='" + idioma + '\'' +
                ", dataCadastro=" + dataCadastro +
                ", localPublicacao='" + localPublicacao + '\'' +
                ", preco=" + preco +
                '}';
    }

    // Acesso ao Builder
    public static LivroBuilder getBuilder() {
        return new LivroBuilder();
    }

    // Classe interna Builder
    public static class LivroBuilder {
        private Livro livro;

        public LivroBuilder() {
            this.livro = new Livro();
        }

        public LivroBuilder titulo(String titulo) {
            livro.titulo = titulo;
            return this;
        }

        public LivroBuilder paginas(int paginas) {
            livro.paginas = paginas;
            return this;
        }

        public LivroBuilder editora(Editora editora) {
            livro.editora = editora;
            return this;
        }

        public LivroBuilder genero(String genero) {
            livro.genero = genero;
            return this;
        }

        public LivroBuilder autor(Autor autor) {
            livro.autor = autor;
            return this;
        }

        public LivroBuilder anoPublicacao(int anoPublicacao) {
            livro.anoPublicacao = anoPublicacao;
            return this;
        }

        public LivroBuilder idioma(String idioma) {
            livro.idioma = idioma;
            return this;
        }

        public LivroBuilder dataCadastro(Date dataCadastro) {
            livro.dataCadastro = dataCadastro;
            return this;
        }

        public LivroBuilder localPublicacao(String localPublicacao) {
            livro.localPublicacao = localPublicacao;
            return this;
        }

        public LivroBuilder preco(double preco) {
            livro.preco = preco;
            return this;
        }

        public Livro build() {
            return livro;
        }
    }
}
