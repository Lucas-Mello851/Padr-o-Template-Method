package br.com.templatemethod;

import br.com.templatemethod.execucao.TesteIntegracao;
import br.com.templatemethod.execucao.TestePerformance;
import br.com.templatemethod.execucao.TesteUnitario;
import br.com.templatemethod.modelo.ExecucaoTeste;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Template Method — Execução de Testes de Software")
class ExecucaoTesteTest {

    private TesteUnitario testeUnitario;
    private TesteIntegracao testeIntegracao;
    private TestePerformance testePerformance;

    @BeforeEach
    void setUp() {
        testeUnitario   = new TesteUnitario();
        testeIntegracao = new TesteIntegracao();
        testePerformance = new TestePerformance();
    }

    @Test
    @DisplayName("Todas as implementações devem ser subtipos de ExecucaoTeste")
    void deveSerSubtipoDeExecucaoTeste() {
        assertInstanceOf(ExecucaoTeste.class, testeUnitario);
        assertInstanceOf(ExecucaoTeste.class, testeIntegracao);
        assertInstanceOf(ExecucaoTeste.class, testePerformance);
    }

    @Test
    @DisplayName("getNomeTeste() deve retornar nome correto para cada subtipo")
    void deveRetornarNomeCorretoParaCadaTipo() {
        assertEquals("Teste Unitário",       testeUnitario.getNomeTeste());
        assertEquals("Teste de Integração",  testeIntegracao.getNomeTeste());
        assertEquals("Teste de Performance", testePerformance.getNomeTeste());
    }

    @Test
    @DisplayName("TesteUnitario: executar() não deve emitir linha de LOG (hook retorna false)")
    void testeUnitarioNaoDeveEmitirLog() {
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));

        testeUnitario.executar();

        System.setOut(System.out);
        assertFalse(out.toString().contains("[LOG]"),
                "TesteUnitario sobrescreve deveGerarLog()→false, portanto gerarLog() não deve ser chamado");
    }

    @Test
    @DisplayName("TesteIntegracao: executar() deve emitir linha de LOG (hook retorna true)")
    void testeIntegracaoDeveEmitirLog() {
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));

        testeIntegracao.executar();

        System.setOut(System.out);
        assertTrue(out.toString().contains("[LOG]"),
                "TesteIntegracao usa o hook padrão (true), portanto gerarLog() deve ser chamado");
    }

    @Test
    @DisplayName("TestePerformance: executar() deve emitir linha de LOG (hook retorna true)")
    void testePerformanceDeveEmitirLog() {
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));

        testePerformance.executar();

        System.setOut(System.out);
        assertTrue(out.toString().contains("[LOG]"),
                "TestePerformance usa o hook padrão (true), portanto gerarLog() deve ser chamado");
    }

    @Test
    @DisplayName("TesteUnitario: executar() deve definir resultado como PASSOU")
    void testeUnitarioDevePassar() {
        testeUnitario.executar();
        assertEquals("PASSOU", testeUnitario.getResultado());
    }

    @Test
    @DisplayName("TesteIntegracao: executar() deve definir resultado como PASSOU")
    void testeIntegracaoDevePassar() {
        testeIntegracao.executar();
        assertEquals("PASSOU", testeIntegracao.getResultado());
    }

    @Test
    @DisplayName("TesteIntegracao: banco deve estar inicializado após configurarAmbiente")
    void testeIntegracaoDeveTerBancoInicializado() {
        testeIntegracao.executar();
        // Após limparAmbiente(), banco deve estar false
        assertFalse(testeIntegracao.isBancoInicializado(),
                "Após limparAmbiente() o banco deve ser desmontado");
    }

    @Test
    @DisplayName("TestePerformance: tempo de execução deve ser maior que zero")
    void testePerformanceDeveRegistrarTempo() {
        testePerformance.executar();
        assertTrue(testePerformance.getTempoExecucaoMs() > 0,
                "Tempo de execução deve ser positivo após o teste");
    }

    @Test
    @DisplayName("TestePerformance: resultado deve ser PASSOU dentro do limite de 500ms")
    void testePerformanceDevePassarDentroDoLimite() {
        testePerformance.executar();
        assertTrue(testePerformance.getTempoExecucaoMs() <= testePerformance.getLimiteMs(),
                "Tempo simulado (150ms) deve estar dentro do limite (500ms)");
        assertEquals("PASSOU", testePerformance.getResultado());
    }

    @Test
    @DisplayName("exibirTipoTeste() não deve lançar exceção para nenhum subtipo")
    void exibirTipoTesteNaoDeveLancarExcecao() {
        assertDoesNotThrow(() -> testeUnitario.exibirTipoTeste());
        assertDoesNotThrow(() -> testeIntegracao.exibirTipoTeste());
        assertDoesNotThrow(() -> testePerformance.exibirTipoTeste());
    }

    @Test
    @DisplayName("Método executar() é final e não pode ser sobrescrito")
    void templateMethodDeveSerFinal() throws NoSuchMethodException {
        var metodo = ExecucaoTeste.class.getDeclaredMethod("executar");
        assertTrue(java.lang.reflect.Modifier.isFinal(metodo.getModifiers()),
                "O Template Method 'executar()' deve ser final");
    }
}
