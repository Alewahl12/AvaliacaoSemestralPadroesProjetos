package questao4;

// Execução (Chain)
public class MainQ4 {
    public static void main(String[] args) {
        VerificadorFraude cadeia = new VerificadorValor();
        cadeia.setProximo(new VerificadorGeo());

        System.out.println("Transação 1:");
        Transacao t1 = new Transacao(500, "Brasil", false);
        boolean resultado1 = cadeia.verificar(t1);
        System.out.println("Aprovada? " + resultado1);

        System.out.println("\nTransação 2:");
        Transacao t2 = new Transacao(15000, "Brasil", false);
        boolean resultado2 = cadeia.verificar(t2);
        System.out.println("Aprovada? " + resultado2);
    }
}
