import java.net.*;
public class ServidorEx6 {
    public static void main(String[] args) {
        final int PORT = 6000;

        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("Servidor UDP actiu al port " + PORT);
            byte[] bufferRecepcio = new byte[1024];

            while (true) {
                // 1. Preparem el paquet buit per rebre dades
                DatagramPacket paquetRebut = new DatagramPacket(bufferRecepcio, bufferRecepcio.length);
                socket.receive(paquetRebut); // Bloquejant fins que arriba un datagrama

                // Important: utilitzar paquetRebut.getLength() per no llegir bytes residuals!
                String peticio = new String(paquetRebut.getData(), 0, paquetRebut.getLength());
                System.out.println("Petició UDP de " + paquetRebut.getAddress() + ": " + peticio);

                // 2. Preparem la resposta adreçada al remitent del paquet rebut
                String textResposta = "Temps a " + peticio + ": ";

                switch (peticio.toUpperCase()) {
                    case "BARCELONA":
                        textResposta += "Ennuvolat";
                        break;

                    case "GIRONA":
                        textResposta += "Sol";
                        break;

                    case "LLEIDA":
                        textResposta += "Pluja";
                        break;

                    case "TARRAGONA":
                        textResposta += "Tormenta elèctrica";
                        break;
                
                    default:
                        textResposta = "No s'ha trobat aquesta ciutat al mapa.";
                        break;
                }

                
                byte[] dadesResposta = textResposta.getBytes();

                DatagramPacket paquetEnviament = new DatagramPacket(
                        dadesResposta,
                        dadesResposta.length,
                        paquetRebut.getAddress(),
                        paquetRebut.getPort()
                );
                socket.send(paquetEnviament);
            }
        } catch (Exception e) {
            System.err.println("Error UDP: " + e.getMessage());
        }
    }
}
