package questao2;

// Estratégia Concreta: Agressivo
class ModeloAgressivo implements EstrategiaRisco {
    @Override
    public double calcularRisco(double valor) {
        System.out.println("Calculando risco AGRESSIVO (Alta volatilidade)...");
        return valor * 0.25; // Exemplo: 25% de exposição ao risco
    }
}
