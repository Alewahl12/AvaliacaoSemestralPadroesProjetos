package questao1;

// Execução (Factory)
public class MainQ1 {
    public static void main(String[] args) {
        RelatorioFactory fabrica = new RelatorioDiarioFactory();
        fabrica.processarRelatorio();

        fabrica = new RelatorioSemanalFactory();
        fabrica.processarRelatorio();
    }
}