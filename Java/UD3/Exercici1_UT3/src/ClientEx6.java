import java.net.*;

public class ClientEx6 {
    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket()) {
            // Establim un temps màxim d'espera de 3 segons (en UDP la resposta es pot perdre!)
            socket.setSoTimeout(3000);

            InetAddress ipServidor = InetAddress.getByName("127.0.0.1");
            String ciutat = IO.readln("Digues el nom de la ciutat de la uqe vols saber el temps: ");
            byte[] missatge = ciutat.getBytes();

            DatagramPacket paquetEnviament = new DatagramPacket(missatge, missatge.length, ipServidor, 6000);
            socket.send(paquetEnviament);

            byte[] bufferResposta = new byte[1024];
            DatagramPacket paquetResposta = new DatagramPacket(bufferResposta, bufferResposta.length);
            socket.receive(paquetResposta);

            String resposta = new String(paquetResposta.getData(), 0, paquetResposta.getLength());
            System.out.println("Resposta rebuda: " + resposta);

        } catch (SocketTimeoutException e) {
            System.err.println("Temps esgotat: el paquet UDP s'ha perdut o el servidor no respon.");
        } catch (Exception e) {
            System.err.println("Error al client UDP: " + e.getMessage());
        }
    }
}