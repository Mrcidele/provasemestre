public class SistemaLogistica {
    public static void main(String[] args) {
        System.out.println(">>> Iniciando Sistema de Relatórios <<<\n");

        RelatorioFactory factoryDiario = new RelatorioDiarioFactory();
        factoryDiario.emitirRelatorio();

        RelatorioFactory factorySemanal = new RelatorioSemanalFactory();
        factorySemanal.emitirRelatorio();

        RelatorioFactory factoryEmergencial = new RelatorioEmergencialFactory();
        factoryEmergencial.emitirRelatorio();
    }
}