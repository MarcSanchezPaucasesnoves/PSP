import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServidorEx7 {
    public static void main(String[] args) {
        final int PORT = 5000;
        // Limitem a 10 clients simultanis per protegir la memòria del servidor
        ExecutorService pool = Executors.newFixedThreadPool(10);

        try (ServerSocket servidor = new ServerSocket(PORT)) {
            System.out.println("Servidor Multifil escoltant al port " + PORT);

            while (true) {
                Socket clientSocket = servidor.accept();
                // Deleguem l'atenció del client a un fil del pool i tornem a escoltar
                pool.execute(new GestorJugadorEx7(clientSocket));
            }
        } catch (IOException e) {
            System.err.println("Error crític al servidor: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }
}
