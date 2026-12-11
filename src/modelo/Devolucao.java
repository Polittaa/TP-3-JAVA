package modelo;

import interfaces.Rastreavel;

public class Devolucao implements Rastreavel {

    private HistoricoRastreamento historico;

    public Devolucao() {

        historico = new HistoricoRastreamento();
        historico.adicionarEvento("Devolução solicitada");
    }

    public void adicionarEvento(String status) {
        historico.adicionarEvento(status);
    }

    @Override
    public String statusAtual() {
        return historico.statusAtual();
    }
}