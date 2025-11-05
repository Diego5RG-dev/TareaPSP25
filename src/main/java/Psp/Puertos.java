package Psp;
import java.net.Socket;
import java.net.InetSocketAddress;
import java.io.IOException;
import java.util.List;
import java.util.Arrays;

public class Puertos {

    public static final int timeout = 300;

    public static final List<Integer> puertos_famosos = Arrays.asList(
            21,//Ftp
            22, //SSh
            80, //HTTP
            443 // Https
    );

    public static boolean puertoAbierto(String host, int puerto){
        try(Socket socket = new Socket()){
            socket.connect(new InetSocketAddress(host, puerto), timeout);
            return true;
        }catch (IOException e) {
            return false;
        }
    }
    protected static String getServiceName(int port) {
        switch (port) {
            case 21: return "FTP";
            case 22: return "SSH";
            case 80: return "HTTP";
            case 443: return "HTTPS";
            default: return "N/A";
        }
    }
}

