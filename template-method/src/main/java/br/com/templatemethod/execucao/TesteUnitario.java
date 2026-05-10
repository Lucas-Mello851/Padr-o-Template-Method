package br.com.templatemethod.execucao;

import br.com.templatemethod.modelo.ExecucaoTeste;

public class TesteUnitario extends ExecucaoTeste {

    private String resultado;

    @Override
    protected void configurarAmbiente() {
        System.out.println("[Unitário] Configurando ambiente: isolando dependências com mocks.");
    }

    @Override
    protected void inicializar() {
        System.out.println("[Unitário] Inicializando: instanciando objetos e preparando dados de entrada.");
    }

    @Override
    protected void executarTeste() {
        System.out.println("[Unitário] Executando: chamando método isolado e verificando comportamento.");
        this.resultado = "PASSOU";
    }

    @Override
    protected void coletarResultado() {
        System.out.println("[Unitário] Resultado coletado: " + resultado);
    }

    @Override
    protected void limparAmbiente() {
        System.out.println("[Unitário] Limpando: liberando mocks e resetando estado.");
    }

    @Override
    protected boolean deveGerarLog() {
        return false;
    }

    @Override
    public String getNomeTeste() {
        return "Teste Unitário";
    }

    public String getResultado() {
        return resultado;
    }
}
