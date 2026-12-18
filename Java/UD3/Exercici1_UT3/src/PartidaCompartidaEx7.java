import java.util.Random;

public class PartidaCompartidaEx7 {
    private final int numeroSecret;
    private boolean partidaAcabada;
    private String guanyador;

    public PartidaCompartidaEx7() {
        Random random = new Random();
        this.numeroSecret = random.nextInt(101); 
        this.partidaAcabada = false;
        this.guanyador = null;
        System.out.println("[SERVIDOR - INFO] Número secret generat: " + this.numeroSecret);
    }


    public synchronized String provarNumero(String nomJugador, int numero, int intentsJugador) {
        if (partidaAcabada) {
            return "PARTIDA_ACABADA|El guanyador ha estat " + guanyador;
        }

        if (numero == numeroSecret) {
            partidaAcabada = true;
            guanyador = nomJugador;
            return "ENCERTAT, nIntents: " + intentsJugador;
        } else if (numeroSecret > numero) {
            return "Número secret MAJOR";
        } else {
            return "Número secret MENOR";
        }
    }

    public synchronized boolean isPartidaAcabada() {
        return partidaAcabada;
    }

    public synchronized String getGuanyador() {
        return guanyador;
    }
}
