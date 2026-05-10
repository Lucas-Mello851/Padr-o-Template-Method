package br.com.templatemethod.execucao;

import br.com.templatemethod.modelo.ExecucaoTeste;

public class TestePerformance extends ExecucaoTeste {

    private long tempoExecucaoMs;
    private String resultado;
    private static final long LIMITE_MS = 500;

    @Override
    protected void configurarAmbiente() {
        System.out.println("[Performance] Configurando ambiente: ajustando JVM, threads e ferramentas de monitoramento.");
    }

    @Override
    protected void inicializar() {
        System.out.println("[Performance] Inicializando: preparando carga de requisições e warm-up da JVM.");
        this.tempoExecucaoMs = 0;
    }

    @Override
    protected void executarTeste() {
        System.out.println("[Performance] Executando: disparando carga e medindo tempo de resposta...");
        long inicio = System.currentTimeMillis();

        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        this.tempoExecucaoMs = System.currentTimeMillis() - inicio;
        this.resultado = tempoExecucaoMs <= LIMITE_MS ? "PASSOU" : "FALHOU";
        System.out.println("[Performance] Tempo medido: " + tempoExecucaoMs + "ms (limite: " + LIMITE_MS + "ms)");
    }

    @Override
    protected void coletarResultado() {
        System.out.println("[Performance] Resultado coletado: " + resultado +
                " | Tempo: " + tempoExecucaoMs + "ms");
    }

    @Override
    protected void limparAmbiente() {
        System.out.println("[Performance] Limpando: encerrando threads de carga e liberando recursos de monitoramento.");

    }

    @Override
    protected boolean deveGerarLog() {
        return true;
    }

    @Override
    public String getNomeTeste() {
        return "Teste de Performance";
    }

    public long getTempoExecucaoMs() {
        return tempoExecucaoMs;
    }

    public String getResultado() {
        return resultado;
    }

    public long getLimiteMs() {
        return LIMITE_MS;
    }
}
