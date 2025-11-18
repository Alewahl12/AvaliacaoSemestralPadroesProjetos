package questao3;

// Observador Concreto 2
class ModuloAlerta implements Observador {
    @Override
    public void atualizar(double t, double u) {
        if (t > 40) System.out.println("[Alerta] PERIGO: Temperatura crítica detectada!");
    }
}
