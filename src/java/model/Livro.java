package model;

public class Livro {

    //Atributos 
    private int id;
    private String titulo;
    private int paginas;
    private String editora;
    private String genero;
    private Autor autor;
    private int anoPublicacao;
    private String idioma;
    private String localPublicacao;
    private double preco;

    //Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLocalPublicacao() {
        return localPublicacao;
    }

    public void setLocalPublicacao(String localPublicacao) {
        this.localPublicacao = localPublicacao;
    }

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

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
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

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
    //Getters and Setters

    //Construtor
    public Livro() {
        super();
    }

    //Método static para chamar o Builder
    public static LivroBuilder getBuilder() {
        return new LivroBuilder();
    }

    //classe Builder
    public static class LivroBuilder {

        Livro livro;

        public LivroBuilder id(int id) {
            livro.id = id;
            return this;
        }

        public LivroBuilder titulo(String titulo) {
            livro.titulo = titulo;
            return this;
        }

        public LivroBuilder paginas(int paginas) {
            livro.paginas = paginas;
            return this;
        }

        public LivroBuilder editora(String editora) {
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
