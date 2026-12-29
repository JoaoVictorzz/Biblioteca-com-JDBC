package dominio;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Livro {
    Integer id;
    String autor;
    String titulo;
    Integer ano_publicacao;
    String isbn;
}
