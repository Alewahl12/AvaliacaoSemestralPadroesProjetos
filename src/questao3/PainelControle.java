package questao3;

// Observador Concreto 1
class PainelControle implements Observador {
    @Override
    public void atualizar(double t, double u) {
        System.out.println("[Painel] Exibindo novos valores no display.");
    }
}
