package questao1;

// Fábrica Concreta 1
class RelatorioDiarioFactory extends RelatorioFactory {
    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}