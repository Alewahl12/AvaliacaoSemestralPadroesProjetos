package questao1;

// Classe Abstrata Criadora (Factory)
abstract class RelatorioFactory {
    // O Factory Method
    public abstract Relatorio criarRelatorio();

    public void processarRelatorio() {
        Relatorio relatorio = criarRelatorio();
        System.out.println("Iniciando preparação dos dados...");
        relatorio.gerar();
    }
}
