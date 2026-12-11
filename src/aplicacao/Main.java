package aplicacao;

import modelo.Pedido;
import modelo.PedidoPadrao;
import modelo.PedidoExpresso;
import modelo.Devolucao;
import interfaces.Rastreavel;
import excecoes.DestinoInvalidoException;
import servicos.RelatorioPedidos;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.forLanguageTag("pt-BR"));

        try {

            // EXERCÍCIO 1

            System.out.println("=== EXERCÍCIO 1 ===");

            PedidoExpresso expresso1 =
                    new PedidoExpresso("EXP001", 10, "SP", 20);

            PedidoExpresso expresso2 =
                    new PedidoExpresso("EXP002", 5, "RJ", 15);

            System.out.printf("Custo do pedido 1: R$ %.2f%n",
                    expresso1.calcularCustoTotal());

            System.out.printf("Custo do pedido 2: R$ %.2f%n",
                    expresso2.calcularCustoTotal());


            // EXERCÍCIO 2

            System.out.println("\n=== EXERCÍCIO 2 ===");

            PedidoPadrao padrao1 =
                    new PedidoPadrao("PAD001", 8, "MG");

            PedidoPadrao padrao2 =
                    new PedidoPadrao("PAD002", 12, "PR");

            System.out.println(padrao1.getDescricao());
            System.out.println(expresso1.getDescricao());

            // Pedido pedido = new Pedido("PED001", 10, "SP");

            // A linha acima gera um erro de compilação,
            // pois Pedido é uma classe abstrata e não
            // pode ser instanciada diretamente.


            // EXERCÍCIO 3

            System.out.println("\n=== EXERCÍCIO 3 ===");

            System.out.printf("Custo padrão: R$ %.2f%n",
                    padrao1.calcularCustoTotal());

            System.out.printf("Custo expresso: R$ %.2f%n",
                    expresso1.calcularCustoTotal());


            // EXERCÍCIO 4

            System.out.println("\n=== EXERCÍCIO 4 ===");

            List<Pedido> pedidos = Arrays.asList(
                    padrao1, padrao2, expresso1, expresso2
            );

            double custoTotal = 0;

            for (Pedido pedido : pedidos) {

                double custo = pedido.calcularCustoTotal();

                System.out.printf("%s: R$ %.2f%n",
                        pedido.getCodigo(), custo);

                custoTotal += custo;
            }

            System.out.printf("Custo total: R$ %.2f%n",
                    custoTotal);

            System.out.println(
                    "O polimorfismo permite que cada objeto "
                            + "execute o método da sua própria classe, "
                            + "mesmo sendo referenciado como Pedido."
            );


            // EXERCÍCIO 5

            System.out.println("\n=== EXERCÍCIO 5 ===");

            Devolucao devolucao = new Devolucao();

            List<Rastreavel> rastreaveis = Arrays.asList(
                    padrao1, expresso1, devolucao
            );

            for (Rastreavel rastreavel : rastreaveis) {
                System.out.println(rastreavel.statusAtual());
            }


            // EXERCÍCIO 6

            System.out.println("\n=== EXERCÍCIO 6 ===");

            padrao1.adicionarEvento("Pedido padrão em transporte");
            expresso1.adicionarEvento("Pedido expresso em rota");
            devolucao.adicionarEvento("Devolução recebida");

            for (Rastreavel rastreavel : rastreaveis) {
                System.out.println(rastreavel.statusAtual());
            }


            // EXERCÍCIO 7

            System.out.println("\n=== EXERCÍCIO 7 ===");

            try {

                PedidoPadrao pedidoInvalido =
                        new PedidoPadrao("PAD003", -5, "SP");

            } catch (IllegalArgumentException e) {

                System.out.println("Erro de peso: " + e.getMessage());

            } catch (DestinoInvalidoException e) {

                System.out.println("Erro de destino: " + e.getMessage());

            } finally {

                System.out.println(
                        "Tentativa de criação com peso negativo concluída."
                );
            }

            try {

                PedidoPadrao pedidoInvalido =
                        new PedidoPadrao("PAD004", 0, "SP");

            } catch (IllegalArgumentException e) {

                System.out.println("Erro de peso: " + e.getMessage());

            } catch (DestinoInvalidoException e) {

                System.out.println("Erro de destino: " + e.getMessage());

            } finally {

                System.out.println(
                        "Tentativa de criação com peso zero concluída."
                );
            }

            try {

                PedidoExpresso pedidoInvalido =
                        new PedidoExpresso("EXP003", 10, "XX", 20);

            } catch (DestinoInvalidoException e) {

                System.out.println("Erro de destino: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println("Erro de peso: " + e.getMessage());

            } finally {

                System.out.println(
                        "Tentativa de criação com destino inválido concluída."
                );
            }


            // EXERCÍCIO 8

            System.out.println("\n=== EXERCÍCIO 8 ===");

            RelatorioPedidos.gravarResumo(
                    pedidos, "resumo_pedidos.txt", false
            );

            RelatorioPedidos.gravarResumo(
                    pedidos, "resumo_teste.txt", true
            );


            // EXERCÍCIO 9

            System.out.println("\n=== EXERCÍCIO 9 ===");

            String[] dias = {
                    "Segunda-feira",
                    "Terça-feira",
                    "Quarta-feira",
                    "Quinta-feira",
                    "Sexta-feira",
                    "Sábado",
                    "Domingo"
            };

            int[] totalPedidos = {
                    20, 25, 30, 28, 40, 18, 12
            };

            int[][] pedidosPorTipo = {
                    {12, 8},
                    {15, 10},
                    {20, 10},
                    {18, 10},
                    {25, 15},
                    {10, 8},
                    {7, 5}
            };

            for (int i = 0; i < pedidosPorTipo.length; i++) {

                int soma = 0;

                for (int j = 0; j < pedidosPorTipo[i].length; j++) {
                    soma += pedidosPorTipo[i][j];
                }

                System.out.println(
                        dias[i]
                                + " | Padrão: " + pedidosPorTipo[i][0]
                                + " | Expresso: " + pedidosPorTipo[i][1]
                                + " | Total: " + totalPedidos[i]
                );

                // Ele verifica se a soma dos pedidos por tipo
                // seria ao total do dia.
                // Nos dados simulados, nenhum dia apresenta divergência.

                if (soma != totalPedidos[i]) {
                    System.out.println(
                            "Divergência encontrada em " + dias[i]
                    );
                }
            }

        } catch (DestinoInvalidoException e) {

            System.out.println("Erro de destino: " + e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("Erro de peso: " + e.getMessage());
        }
    }
}