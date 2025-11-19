public abstract class RelatorioFactory {
    public abstract Relatorio criarRelatorio();

    public void emitirRelatorio() {
        Relatorio relatorio = criarRelatorio();
        relatorio.gerarCabecalho();
        relatorio.processarDados();
        relatorio.gerarRodape();
    }
}