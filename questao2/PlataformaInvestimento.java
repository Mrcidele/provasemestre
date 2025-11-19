public class PlataformaInvestimento {
    public static void main(String[] args) {
        System.out.println(">>> Análise de Perfil de Risco <<<\n");

        AnaliseCliente analise = new AnaliseCliente(new ModeloConservador());
        analise.executarAnalise("Caio", 100000, 15000); 

        System.out.println("--- Mudando cálculo para modelo Moderado ---");
        
        analise.setEstrategia(new ModeloModerado());
        analise.executarAnalise("Caio", 100000, 15000);

        System.out.println("--- Mudando cálculo para modelo Agressivo ---");

        analise.setEstrategia(new ModeloAgressivo());
        analise.executarAnalise("Caio", 100000, 15000);
    }
}