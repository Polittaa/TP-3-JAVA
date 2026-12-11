package servicos;

import modelo.Pedido;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class RelatorioPedidos {

    public static void gravarResumo(List<Pedido> pedidos,
                                    String caminho,
                                    boolean simularErro) {

        BufferedWriter recurso = null;

        try (BufferedWriter writer =
                     Files.newBufferedWriter(Paths.get(caminho))) {

            recurso = writer;

            for (Pedido pedido : pedidos) {

                writer.write(pedido.getDescricao());
                writer.newLine();

                if (simularErro) {
                    throw new IOException(
                            "Erro simulado durante a gravação."
                    );
                }
            }

            System.out.println("Relatório gravado com sucesso.");

        } catch (IOException e) {

            System.out.println("Erro na gravação: " + e.getMessage());

            if (simularErro && recurso != null) {

                try {
                    recurso.write("Teste de escrita");

                } catch (IOException erro) {
                    System.out.println(
                            "Recurso fechado automaticamente."
                    );
                }
            }
        }
    }
}