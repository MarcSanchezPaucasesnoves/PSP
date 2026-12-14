import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GestorJugadorEx7 implements Runnable{
    private final Socket socket;

    public GestorJugadorEx7(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        String filNom = Thread.currentThread().getName();
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            out.println("BENVINGUT|Atès pel fil " + filNom);
            String linia;

            // Protocol d'aplicació senzill basat en comandes separades per '|'
            while ((linia = in.readLine()) != null) {
                String[] parts = linia.split("\\|", 2);
                String comanda = parts[0].toUpperCase();

                switch (comanda) {
                    case "PING" -> out.println("PONG");
                    case "ECHO" -> out.println(parts.length > 1 ? parts[1] : "ERROR|Falta text");
                    case "EXIT" -> {
                        out.println("BYE");
                        return;
                    }
                    default -> out.println("ERROR|Comanda desconeguda");
                }
            }
        } catch (IOException e) {
            System.out.println("Client desconnectat abruptament (" + filNom + ")");
        }
    }
}
