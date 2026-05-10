package br.com.templatemethod;

import br.com.templatemethod.execucao.TesteIntegracao;
import br.com.templatemethod.execucao.TestePerformance;
import br.com.templatemethod.execucao.TesteUnitario;
import br.com.templatemethod.modelo.ExecucaoTeste;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<ExecucaoTeste> testes = Arrays.asList(
                new TesteUnitario(),
                new TesteIntegracao(),
                new TestePerformance()
        );

        for (ExecucaoTeste teste : testes) {
            System.out.println("\n" + "=".repeat(55));
            teste.exibirTipoTeste();
            System.out.println("=".repeat(55));
            teste.executar();
        }

        System.out.println("\n" + "=".repeat(55));
        System.out.println("Todos os testes foram executados com sucesso!");
    }
}
