public class ModeloAgressivo implements CalculoRiscoStrategy {
    @Override
    public String calcularRisco(double patrimonio, double dividas) {
        double exposicao = (dividas * 0.8) / patrimonio; 
        
        if (exposicao > 0.70) {
            return "ALTO RISCO (Critério Agressivo)";
        }
        return "RISCO ACEITÁVEL (Critério Agressivo)";
    }
}