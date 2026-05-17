package memento;

import java.util.Stack;

public class GerenciadorHistorico {

    private Stack<MementoDocumento> historico = new Stack<>();

    public void adicionarVersao(MementoDocumento memento) {
        historico.push(memento);
    }

    public MementoDocumento ultimaVersao() {

        if (!historico.isEmpty()) {
            return historico.pop();
        }

        return null;
    }
}