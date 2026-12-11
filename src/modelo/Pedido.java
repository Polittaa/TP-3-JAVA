package modelo;

import excecoes.DestinoInvalidoException;
import java.time.LocalDateTime;
import java.util.Arrays;

public abstract class Pedido {

    private String codigo;
    private double peso;
    private String destino;
    private LocalDateTime dataCriacao;

    public Pedido(String codigo, double peso, String destino)
            throws DestinoInvalidoException {

        if (peso <= 0) {
            throw new IllegalArgumentException(
                    "O peso deve ser maior que zero."
            );
        }

        String[] destinosValidos = {"SP", "RJ", "MG", "PR"};

        if (!Arrays.asList(destinosValidos).contains(destino)) {
            throw new DestinoInvalidoException(
                    "Destino inválido: " + destino
            );
        }

        this.codigo = codigo;
        this.peso = peso;
        this.destino = destino;
        this.dataCriacao = LocalDateTime.now();
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPeso() {
        return peso;
    }

    public String getDestino() {
        return destino;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public abstract double calcularCustoTotal();

    public String getDescricao() {
        return String.format(
                "Código: %s | Peso: %.2f kg | Destino: %s | Custo: R$ %.2f",
                codigo, peso, destino, calcularCustoTotal()
        );
    }
}