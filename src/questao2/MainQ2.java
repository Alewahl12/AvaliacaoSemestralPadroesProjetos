package questao2;

// Execução (Strategy)
public class MainQ2 {
    public static void main(String[] args) {
        AnaliseInvestimento analise = new AnaliseInvestimento();
        double investimento = 10000.00;

        // Cliente Conservador
        analise.setEstrategia(new ModeloConservador());
        analise.realizarAnalise(investimento);

        // Mudança dinâmica para Agressivo
        analise.setEstrategia(new ModeloAgressivo());
        analise.realizarAnalise(investimento);
    }
}