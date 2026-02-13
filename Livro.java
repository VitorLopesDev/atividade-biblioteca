public class Livro {
    int id;
    String titulo;
    Autor autor;
    boolean disponivel;
    
    public Livro(int id, String titulo, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }
}
