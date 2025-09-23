package model;

public class Editora {

    // Atributos
    private String nome;
    private String pais;
    private String site;
    private String email;
    private String editorChefe;
    private int livrosPublicados;
    private String telefone;
    private String endereco;
    private int anoFundacao;
    private String cnpj;

    // Construtor privado -> só pode ser usado pelo Builder
    private Editora() {}

    // Getters e Setters
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    public String getSite() {
        return site;
    }
    public void setSite(String site) {
        this.site = site;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getEditorChefe() {
        return editorChefe;
    }
    public void setEditorChefe(String editorChefe) {
        this.editorChefe = editorChefe;
    }
    public int getLivrosPublicados() {
        return livrosPublicados;
    }
    public void setLivrosPublicados(int livrosPublicados) {
        this.livrosPublicados = livrosPublicados;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public int getAnoFundacao() {
        return anoFundacao;
    }
    public void setAnoFundacao(int anoFundacao) {
        this.anoFundacao = anoFundacao;
    }
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    @Override
    public String toString() {
        return "Editora{" +
                "nome='" + nome + '\'' +
                ", pais='" + pais + '\'' +
                ", site='" + site + '\'' +
                ", email='" + email + '\'' +
                ", editorChefe='" + editorChefe + '\'' +
                ", livrosPublicados=" + livrosPublicados +
                ", telefone='" + telefone + '\'' +
                ", endereco='" + endereco + '\'' +
                ", anoFundacao=" + anoFundacao +
                ", cnpj='" + cnpj + '\'' +
                '}';
    }

    // Método para acessar o Builder
    public static EditoraBuilder getBuilder() {
        return new EditoraBuilder();
    }

    // Classe interna Builder
    public static class EditoraBuilder {
        private Editora editora;

        public EditoraBuilder() {
            this.editora = new Editora();
        }

        public EditoraBuilder nome(String nome) {
            editora.nome = nome;
            return this;
        }

        public EditoraBuilder pais(String pais) {
            editora.pais = pais;
            return this;
        }

        public EditoraBuilder site(String site) {
            editora.site = site;
            return this;
        }

        public EditoraBuilder email(String email) {
            editora.email = email;
            return this;
        }

        public EditoraBuilder editorChefe(String editorChefe) {
            editora.editorChefe = editorChefe;
            return this;
        }

        public EditoraBuilder livrosPublicados(int livrosPublicados) {
            editora.livrosPublicados = livrosPublicados;
            return this;
        }

        public EditoraBuilder telefone(String telefone) {
            editora.telefone = telefone;
            return this;
        }

        public EditoraBuilder endereco(String endereco) {
            editora.endereco = endereco;
            return this;
        }

        public EditoraBuilder anoFundacao(int anoFundacao) {
            editora.anoFundacao = anoFundacao;
            return this;
        }

        public EditoraBuilder cnpj(String cnpj) {
            editora.cnpj = cnpj;
            return this;
        }

        public Editora build() {
            return editora;
        }
    }
}
