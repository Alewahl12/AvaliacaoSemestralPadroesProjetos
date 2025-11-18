package questao3;

// Execução (Observer)
public class MainQ3 {
    public static void main(String[] args) {
        SensorAmbiental sensor = new SensorAmbiental();

        PainelControle painel = new PainelControle();
        ModuloAlerta alerta = new ModuloAlerta();

        // Inscrição
        sensor.adicionarObservador(painel);
        sensor.adicionarObservador(alerta);

        // Atualizações
        sensor.setNovosDados(25.0, 60.0);
        sensor.setNovosDados(42.5, 55.0); // Dispara alerta
    }
}