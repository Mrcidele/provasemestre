public class AnaliseCliente {
    private CalculoRiscoStrategy estrategiaDeCalculo;

    public AnaliseCliente(CalculoRiscoStrategy estrategiaInicial) {
        this.estrategiaDeCalculo = estrategiaInicial;
    }

    public void setEstrategia(CalculoRiscoStrategy novaEstrategia) {
        this.estrategiaDeCalculo = novaEstrategia;
    }

    public void executarAnalise(String nomeCliente, double patrimonio, double dividas) {
        String resultado = estrategiaDeCalculo.calcularRisco(patrimonio, dividas);
        System.out.println("Cliente: " + nomeCliente + " | Resultado: " + resultado);
    }
}