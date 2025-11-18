package questao5;

// Execução (Singleton)
public class MainQ5 {
    public static void main(String[] args) {
        // Thread 1 tentando acessar o logger
        Thread t1 = new Thread(() -> {
            Logger logger1 = Logger.getInstance();
            logger1.log("Evento da Thread 1");
        });

        // Thread 2 tentando acessar o logger
        Thread t2 = new Thread(() -> {
            Logger logger2 = Logger.getInstance();
            logger2.log("Evento da Thread 2");
        });

        t1.start();
        t2.start();

    }
}