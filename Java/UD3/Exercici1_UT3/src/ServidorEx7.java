import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServidorEx7 {
    public static void main(String[] args) {
        final int PORT = 2222;
        final int MAX_FILS = 10;


        PartidaCompartidaEx7 partida = new PartidaCompartidaEx7();
        
        ExecutorService pool = Executors.newFixedThreadPool(MAX_FILS);

        try (ServerSocket servidor = new ServerSocket(PORT)) {
            System.out.println("Servidor Multifil TCP escoltant al port " + PORT + "...");


            while (true) {
                Socket clientSocket = servidor.accept();
                pool.execute(new GestorJugadorEx7(clientSocket, partida));
            }

        } catch (IOException e) {
            System.err.println("Error de xarxa al servidor: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }
}
