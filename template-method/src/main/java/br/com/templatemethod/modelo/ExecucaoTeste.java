package br.com.templatemethod.modelo;

public abstract class ExecucaoTeste {

    public final void executar() {
        configurarAmbiente();
        inicializar();
        executarTeste();
        coletarResultado();
        if (deveGerarLog()) {
            gerarLog();
        }
        limparAmbiente();
    }

    protected abstract void configurarAmbiente();

    protected abstract void inicializar();

    protected abstract void executarTeste();

    protected abstract void coletarResultado();

    protected abstract void limparAmbiente();

    protected boolean deveGerarLog() {
        return true;
    }

    protected void gerarLog() {
        System.out.println("[LOG] Execução registrada para: " + getClass().getSimpleName());
    }

    public void exibirTipoTeste() {
        System.out.println("=== Tipo de Teste: " + getNomeTeste() + " ===");
    }

    public abstract String getNomeTeste();
}
