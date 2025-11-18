package questao2;

// Estratégia Concreta: Conservador
class ModeloConservador implements EstrategiaRisco {
    @Override
    public double calcularRisco(double valor) {
        System.out.println("Calculando risco CONSERVADOR (Segurança)...");
        return valor * 0.02;
    }
}
