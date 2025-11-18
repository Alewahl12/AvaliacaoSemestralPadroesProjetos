package questao3;

import java.util.ArrayList;
import java.util.List;

// Sujeito Observado (Publisher)
class SensorAmbiental {
    private List<Observador> observadores = new ArrayList<>();
    private double temperatura;
    private double umidade;

    public void adicionarObservador(Observador obs) {
        observadores.add(obs);
    }

    public void removerObservador(Observador obs) {
        observadores.remove(obs);
    }

    // Notifica todos os inscritos
    private void notificarObservadores() {
        for (Observador obs : observadores) {
            obs.atualizar(temperatura, umidade);
        }
    }

    public void setNovosDados(double temperatura, double umidade) {
        this.temperatura = temperatura;
        this.umidade = umidade;
        System.out.println("\n--- Sensor atualizado: Temp " + temperatura + "°C, Umid " + umidade + "% ---");
        notificarObservadores();
    }
}
