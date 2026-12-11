package modelo;

import interfaces.Rastreavel;
import excecoes.DestinoInvalidoException;

public class PedidoPadrao extends Pedido implements Rastreavel {

    private HistoricoRastreamento historico;

    public PedidoPadrao(String codigo, double peso, String destino)
            throws DestinoInvalidoException {

        super(codigo, peso, destino);

        historico = new HistoricoRastreamento();
        historico.adicionarEvento("Pedido padrão recebido");
    }

    @Override
    public double calcularCustoTotal() {
        return getPeso() * 5.0;
    }

    public void adicionarEvento(String status) {
        historico.adicionarEvento(status);
    }

    @Override
    public String statusAtual() {
        return historico.statusAtual();
    }
}