package questao4;

// Verificação 2: Geolocalização
class VerificadorGeo extends VerificadorFraude {
    @Override
    public boolean verificar(Transacao t) {
        if ("PaisDeRisco".equals(t.pais)) {
            System.out.println("Falha: Origem suspeita (" + t.pais + ").");
            return false;
        }
        System.out.println("Passou: Geolocalização ok.");
        return proximo == null || proximo.verificar(t);
    }
}
