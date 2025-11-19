public class ModeloConservador implements CalculoRiscoStrategy {
    @Override
    public String calcularRisco(double patrimonio, double dividas) {
        double ratio = dividas / patrimonio;
        if (ratio > 0.10) {
            return "ALTO RISCO (Critério Conservador)";
        }
        return "BAIXO RISCO (Critério Conservador)";
    }
}