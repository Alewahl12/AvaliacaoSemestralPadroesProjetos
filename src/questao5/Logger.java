package questao5;

class Logger {

    private static volatile Logger instanciaUnica;

    private Logger() {
        System.out.println("Instância do Logger inicializada.");
    }

    public static Logger getInstance() {
        if (instanciaUnica == null) {
            synchronized (Logger.class) {
                if (instanciaUnica == null) {
                    instanciaUnica = new Logger();
                }
            }
        }
        return instanciaUnica;
    }

    public void log(String mensagem) {
        System.out.println("[LOG " + System.currentTimeMillis() + "]: " + mensagem);
    }
}