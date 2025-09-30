package model;

public class Autor {

    //Atributos
    private int id;
    private String nome;
    private int anoNascimento;
    private String sexo;
    private String nacionalidade;
    private String email;
    private String telefone;
    private String sitePessoal;
    private String paisResidencia;
    private String idiomaPrincipal;

    //Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getAnoNascimento() {
        return anoNascimento;
    }
    public void setAnoNascimento(int anoNascimento) {
        this.anoNascimento = anoNascimento;
    }
    public String getSexo() {
        return sexo;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    public String getNacionalidade() {
        return nacionalidade;
    }
    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    public String getSitePessoal() {
        return sitePessoal;
    }
    public void setSitePessoal(String sitePessoal) {
        this.sitePessoal = sitePessoal;
    }
    public String getPaisResidencia() {
        return paisResidencia;
    }
    public void setPaisResidencia(String paisResidencia) {
        this.paisResidencia = paisResidencia;
    }
    public String getIdiomaPrincipal() {
        return idiomaPrincipal;
    }
    public void setIdiomaPrincipal(String idiomaPrincipal) {
        this.idiomaPrincipal = idiomaPrincipal;
    }
    //Getters and Setters
    
    
    //Construtor
    public Autor() {
        super();
    }

    //Método static para chamar o Builder
    public static AutorBuilder getBuilder() {
        return new AutorBuilder();
    }

    //classe Builder
    public static class AutorBuilder {

        Autor autor;

        public AutorBuilder id(int id) {
            autor.id = id;
            return this;
        }

        public AutorBuilder nome(String nome) {
            autor.nome = nome;
            return this;
        }

        public AutorBuilder anoNascimento(int anoNascimento) {
            autor.anoNascimento = anoNascimento;
            return this;
        }

        public AutorBuilder sexo(String sexo) {
            autor.sexo = sexo;
            return this;
        }

        public AutorBuilder nacionalidade(String nacionalidade) {
            autor.nacionalidade = nacionalidade;
            return this;
        }

        public AutorBuilder email(String email) {
            autor.email = email;
            return this;
        }

        public AutorBuilder telefone(String telefone) {
            autor.telefone = telefone;
            return this;
        }

        public AutorBuilder sitePessoal(String sitePessoal) {
            autor.sitePessoal = sitePessoal;
            return this;
        }

        public AutorBuilder paisResidencia(String paisResidencia) {
            autor.paisResidencia = paisResidencia;
            return this;
        }

        public AutorBuilder idiomaPrincipal(String idiomaPrincipal) {
            autor.idiomaPrincipal = idiomaPrincipal;
            return this;
        }
        
        public Autor build() {
            return autor;
        }
        

    }
}
