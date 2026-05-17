package memento;

public class Documento {

    private String titulo;
    private String conteudo;
    private String autor;

    public Documento(String titulo, String conteudo, String autor) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.autor = autor;
    }

    public void editarDocumento(String novoConteudo) {
        this.conteudo = novoConteudo;
        System.out.println("Documento editado.");
        mostrarEstado();
    }

    public MementoDocumento salvar() {

        System.out.println("Versao salva.");
        return new MementoDocumento(titulo, conteudo, autor);
    }

    public void restaurar(MementoDocumento memento) {
        this.titulo = memento.getTitulo();
        this.conteudo = memento.getConteudo();
        this.autor = memento.getAutor();
        System.out.println("Documento restaurado.");
        mostrarEstado();
    }

    public void mostrarEstado() {
        System.out.println("Titulo: " + titulo
                + " | Autor: " + autor
                + " | Conteudo: " + conteudo);
    }
}