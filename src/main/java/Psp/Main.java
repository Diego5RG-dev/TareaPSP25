package Psp;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String host = "";

        System.out.println("-------Escaner de Puertos-------");

        while (true){
            System.out.println("Ingrese la Ip/host o escriba salir: ");
            host = scanner.nextLine().trim();

            if (host.equalsIgnoreCase("salir")){
                System.out.println("saliendo");
                break;
            }

            if(host.isEmpty()){
                System.out.println("la direccion no puede estar vacia");
                continue;
            }

            System.out.println("ingrese un puerto o enter para utilizar los famosos ftp,ssh,http p https");
            String puertoInput = scanner.nextLine().trim();

            List<Integer> puertosEscanear = new ArrayList<>();
            if (puertoInput.isEmpty()){
                puertosEscanear.addAll(Puertos.puertos_famosos);

            }else {
                try{
                    int customPort = Integer.parseInt(puertoInput);
                    if (customPort < 1 || customPort> 65535) {
                        System.out.println("ERROR puerto fuera de limites");
                        continue;
                    }
                    puertosEscanear.add(customPort);
                    System.out.printf("\nEscaneando puerto %d en %s...\n", customPort, host);
                }catch (NumberFormatException e ){
                    System.out.println("errir presiona enter o pon numero");
                    continue;
                }
            }
            System.out.println("--------------Resultados--------------");
            for (int port : puertosEscanear){
                boolean abierto = Puertos.puertoAbierto(host, port);
                String status = abierto ? "Abierto": "Cerrado/Filtrado";
                String service = Puertos.getServiceName(port);
                System.out.printf("Puerto %-5d (%-5s): %s\n", port, service, status);
            }
        }
        scanner.close();
    }
}
