public class RelatorioDiario implements Relatorio {
    @Override
    public void gerarCabecalho() {
        System.out.println("--- Relatório Diário: Logística 24h ---");
    }

    @Override
    public void processarDados() {
        System.out.println("Processando movimentação de carga do dia...");
    }

    @Override
    public void gerarRodape() {
        System.out.println("Fim do Relatório Diário.\n");
    }
}