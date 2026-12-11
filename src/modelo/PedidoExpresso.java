package modelo;

import interfaces.Rastreavel;
import excecoes.DestinoInvalidoException;

public class PedidoExpresso extends Pedido implements Rastreavel {

    private double taxaUrgencia;
    private HistoricoRastreamento historico;

    public PedidoExpresso(String codigo, double peso,
                          String destino, double taxaUrgencia)
            throws DestinoInvalidoException {

        super(codigo, peso, destino);

        this.taxaUrgencia = taxaUrgencia;

        historico = new HistoricoRastreamento();
        historico.adicionarEvento("Pedido expresso recebido");
    }

    @Override
    public double calcularCustoTotal() {
        return (getPeso() * 5.0) + taxaUrgencia;
    }

    public void adicionarEvento(String status) {
        historico.adicionarEvento(status);
    }

    @Override
    public String statusAtual() {
        return historico.statusAtual();
    }
}