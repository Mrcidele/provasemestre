public class ModeloModerado implements CalculoRiscoStrategy {
    @Override
    public String calcularRisco(double patrimonio, double dividas) {
        double ratio = dividas / patrimonio;
        if (ratio > 0.40) {
            return "ALTO RISCO (Critério Moderado)";
        } else if (ratio > 0.20) {
            return "MÉDIO RISCO (Critério Moderado)";
        }
        return "BAIXO RISCO (Critério Moderado)";
    }
}