package questao2;

// Estratégia Concreta: Moderado
class ModeloModerado implements EstrategiaRisco {
    @Override
    public double calcularRisco(double valor) {
        System.out.println("Calculando risco MODERADO (Balanceado)...");
        return valor * 0.10;
    }
}