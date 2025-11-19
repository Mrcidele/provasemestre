public class RelatorioEmergencial implements Relatorio {
    @Override
    public void gerarCabecalho() {
        System.out.println("!!! RELATÓRIO EMERGENCIAL - ALTA PRIORIDADE !!!");
    }

    @Override
    public void processarDados() {
        System.out.println("Analisando incidentes críticos e rotas alternativas...");
        System.out.println("Status de entregas urgentes: EM ANDAMENTO");
    }

    @Override
    public void gerarRodape() {
        System.out.println("Ação imediata requerida - Central de Operações\n");
    }
}
