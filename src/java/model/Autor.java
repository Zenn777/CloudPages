package model;

import java.util.List;

public class Autor {

    // Atributos
    private String nome;
    private int anoNascimento;
    private String sexo;
    private String nacionalidade;
    private String email;
    private String biografia;
    private String site;
    private String generosEscritos;
    private boolean vivo;
    private String idiomaPrincipal;

    // Construtor privado (só pode ser chamado via Builder)
    private Autor() {}

    // Getters e Setters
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
    public String getBiografia() {
        return biografia;
    }
    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }
    public String getSite() {
        return site;
    }
    public void setSite(String site) {
        this.site = site;
    }
    public String getGenerosEscritos() {
        return generosEscritos;
    }
    public void setGenerosEscritos(String generosEscritos) {
        this.generosEscritos = generosEscritos;
    }
    public boolean isVivo() {
        return vivo;
    }
    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }
    public String getIdiomaPrincipal() {
        return idiomaPrincipal;
    }
    public void setIdiomaPrincipal(String idiomaPrincipal) {
        this.idiomaPrincipal = idiomaPrincipal;
    }

    @Override
    public String toString() {
        return "Autor{" +
                "nome='" + nome + '\'' +
                ", anoNascimento=" + anoNascimento +
                ", sexo='" + sexo + '\'' +
                ", nacionalidade='" + nacionalidade + '\'' +
                ", email='" + email + '\'' +
                ", biografia='" + biografia + '\'' +
                ", site=" + site +
                ", generosEscritos='" + generosEscritos + '\'' +
                ", vivo=" + vivo +
                ", idiomaPrincipal='" + idiomaPrincipal + '\'' +
                '}';
    }

//     Método para acessar o Builder
    public static AutorBuilder getBuilder() {
        return new AutorBuilder();
    }

    // Classe interna Builder
    public static class AutorBuilder {
        private Autor autor;

        public AutorBuilder() {
            this.autor = new Autor();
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

        public AutorBuilder biografia(String biografia) {
            autor.biografia = biografia;
            return this;
        }

        public AutorBuilder site(String site) {
            autor.site = site;
            return this;
        }

        public AutorBuilder generosEscritos(String generosEscritos) {
            autor.generosEscritos = generosEscritos;
            return this;
        }

        public AutorBuilder vivo(boolean vivo) {
            autor.vivo = vivo;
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
