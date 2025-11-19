public class RelatorioSemanal implements Relatorio {
    @Override
    public void gerarCabecalho() {
        System.out.println("=== Relatório Semanal: Consolidado ===");
    }

    @Override
    public void processarDados() {
        System.out.println("Calculando KPIs da semana e performance da frota...");
    }

    @Override
    public void gerarRodape() {
        System.out.println("Assinatura da Gerência: ___________\n");
    }
}