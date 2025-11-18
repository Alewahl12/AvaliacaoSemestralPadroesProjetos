package questao2;

// Contexto
class AnaliseInvestimento {
    private EstrategiaRisco estrategia;

    public void setEstrategia(EstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    public void realizarAnalise(double valor) {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia não definida.");
        }
        double risco = estrategia.calcularRisco(valor);
        System.out.println("Risco calculado: " + risco);
    }
}