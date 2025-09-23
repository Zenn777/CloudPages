import model.Autor;
import model.Editora;
import model.Livro;

public class Main {
    public static void main(String[] args) {
        Autor autor = Autor.getBuilder()
                .nome("Flavia")
                .sexo("Feminino")
                .build();

        Editora editora = Editora.getBuilder()
                .nome("Garrido")
                .email("garridos@email.com")
                .build();

        Livro livro = Livro.getBuilder()
                .autor(autor)
                .editora(editora)
                .titulo("Romance")
                .paginas(200)
                .build();

        System.out.println(livro);
    }
}
