package modelo;

import java.util.ArrayList;
import java.util.List;

public class HistoricoRastreamento {

    private List<String> eventos = new ArrayList<>();

    public void adicionarEvento(String status) {
        eventos.add(status);
    }

    public String statusAtual() {

        if (eventos.isEmpty()) {
            return "Sem informações de rastreamento";
        }

        return eventos.get(eventos.size() - 1);
    }
}