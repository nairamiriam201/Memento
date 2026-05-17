package memento;

import java.util.ArrayList;
import java.util.List;

public class HistoricoDocumento {

    private List<MementoDocumento> historico = new ArrayList<>();

    public void adicionarMemento(MementoDocumento memento) {
        historico.add(memento);
    }

    public MementoDocumento getMemento(int indice) {
        return historico.get(indice);
    }
}