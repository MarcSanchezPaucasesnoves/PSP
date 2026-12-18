import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GestorJugadorEx7 implements Runnable{
    private final Socket clientSocket;
    private final PartidaCompartidaEx7 partida;

    public GestorJugadorEx7(Socket clientSocket, PartidaCompartidaEx7 partida) {
        this.clientSocket = clientSocket;
        this.partida = partida;
    }

    @Override
    public void run() {
        int nIntents = 0;
        String nomJugador = "Anònim";

        try (Socket socket = this.clientSocket;
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter sortida = new PrintWriter(socket.getOutputStream(), true)) {


            String nomRebut = entrada.readLine();
            if (nomRebut != null && !nomRebut.trim().isEmpty()) {
                nomJugador = nomRebut.trim();
            }
            System.out.println("Jugador '" + nomJugador + "' connectat des de: " + socket.getInetAddress());

            String missatge;
            while ((missatge = entrada.readLine()) != null) {
                if ("ADEU".equalsIgnoreCase(missatge)) {
                    sortida.println("Connexió tancada pel servidor.");
                    break;
                }

                try {
                    int num = Integer.parseInt(missatge);
                    nIntents++;

                    String resposta = partida.provarNumero(nomJugador, num, nIntents);
                    sortida.println(resposta);

                    if (resposta.startsWith("ENCERTAT") || resposta.startsWith("PARTIDA_ACABADA")) {
                        break;
                    }

                } catch (NumberFormatException e) {
                    if (partida.isPartidaAcabada()) {
                        sortida.println("PARTIDA_ACABADA|El guanyador ha estat " + partida.getGuanyador());
                        break;
                    }
                    sortida.println("El que s'ha enviat no és un nombre vàlid");
                }
            }

        } catch (IOException e) {
            System.err.println("Error de comunicació amb el jugador " + nomJugador + ": " + e.getMessage());
        } finally {
            System.out.println("Desconnectat el jugador: " + nomJugador);
        }
    }
}
