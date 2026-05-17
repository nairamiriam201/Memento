package memento;

public class Main {

    public static void main(String[] args) {

        Documento documento = new Documento(
                "Trabalho de Padroes",
                "Conteudo inicial do documento.",
                "Hyna"
        );

        GerenciadorHistorico gerenciador = new GerenciadorHistorico();

        System.out.println("=== Estado inicial ===");
        documento.mostrarEstado();

        gerenciador.adicionarVersao(documento.salvar());

        System.out.println("\n=== Primeira alteracao ===");
        documento.editarDocumento("Adicionando introducao ao trabalho.");

        gerenciador.adicionarVersao(documento.salvar());

        System.out.println("\n=== Segunda alteracao ===");
        documento.editarDocumento("Adicionando conclusao e referencias.");

        System.out.println("\n=== Restaurando ultima versao salva ===");

        MementoDocumento versao = gerenciador.ultimaVersao();

        if (versao != null) {
            documento.restaurar(versao);
        }

        System.out.println("\n=== Restaurando versao mais antiga ===");

        versao = gerenciador.ultimaVersao();

        if (versao != null) {
            documento.restaurar(versao);
        }
    }
}