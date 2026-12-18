import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class CientEx7 {
     public static void main(String[] args) {
        final String HOST = "localhost";
        final int PORT = 2222;
        String resposta;

        try (Socket socket = new Socket(HOST, PORT);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter sortida = new PrintWriter(socket.getOutputStream(), true);
             Scanner teclat = new Scanner(System.in)) {


            System.out.print("Introdueix el teu nom de jugador: ");
            String nomJugador = teclat.nextLine();
            sortida.println(nomJugador);

            System.out.println("Connectat al servidor. Endevina el número entre 0 i 100 (ADEU per sortir):");
            String text;
            do {
                System.out.print("> ");
                text = teclat.nextLine();
                sortida.println(text);
                
                resposta = entrada.readLine();
                System.out.println("Servidor respon: " + resposta);

            } while (!"ADEU".equalsIgnoreCase(text)
                    && resposta != null
                    && !resposta.startsWith("ENCERTAT")
                    && !resposta.startsWith("PARTIDA_ACABADA"));

        } catch (IOException e) {
            System.err.println("No s'ha pogut connectar al servidor: " + e.getMessage());
        }
    }
}
