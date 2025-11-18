package questao4;

// Verificação 1: Valor
class VerificadorValor extends VerificadorFraude {
    @Override
    public boolean verificar(Transacao t) {
        if (t.valor > 10000) {
            System.out.println("Falha: Valor muito alto (" + t.valor + ").");
            return false; // Barra a transação
        }
        System.out.println("Passou: Valor ok.");
        return proximo == null || proximo.verificar(t);
    }
}