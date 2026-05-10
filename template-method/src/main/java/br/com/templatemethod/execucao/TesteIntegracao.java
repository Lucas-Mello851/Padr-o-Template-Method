package br.com.templatemethod.execucao;

import br.com.templatemethod.modelo.ExecucaoTeste;

public class TesteIntegracao extends ExecucaoTeste {

    private String resultado;
    private boolean bancoInicializado;

    @Override
    protected void configurarAmbiente() {
        System.out.println("[Integração] Configurando ambiente: subindo banco H2 em memória e contexto Spring.");
        this.bancoInicializado = true;
    }

    @Override
    protected void inicializar() {
        System.out.println("[Integração] Inicializando: populando banco com dados de fixture.");
    }

    @Override
    protected void executarTeste() {
        System.out.println("[Integração] Executando: chamando serviço que acessa repositório e valida fluxo completo.");
        this.resultado = bancoInicializado ? "PASSOU" : "FALHOU";
    }

    @Override
    protected void coletarResultado() {
        System.out.println("[Integração] Resultado coletado: " + resultado);
    }

    @Override
    protected void limparAmbiente() {
        System.out.println("[Integração] Limpando: executando rollback e derrubando banco em memória.");
        this.bancoInicializado = false;
    }

    @Override
    protected boolean deveGerarLog() {
        return true;
    }

    @Override
    public String getNomeTeste() {
        return "Teste de Integração";
    }

    public String getResultado() {
        return resultado;
    }

    public boolean isBancoInicializado() {
        return bancoInicializado;
    }
}
