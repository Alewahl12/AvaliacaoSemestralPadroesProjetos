package questao4;

// Handler Abstrato
abstract class VerificadorFraude {
    protected VerificadorFraude proximo;

    public VerificadorFraude setProximo(VerificadorFraude proximo) {
        this.proximo = proximo;
        return proximo; // Retorna o próximo para permitir encadeamento fluente
    }

    public abstract boolean verificar(Transacao t);
}