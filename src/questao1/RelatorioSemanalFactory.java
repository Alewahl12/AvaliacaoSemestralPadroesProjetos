package questao1;

// Fábrica Concreta 2
class RelatorioSemanalFactory extends RelatorioFactory {
    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioSemanal();
    }
}