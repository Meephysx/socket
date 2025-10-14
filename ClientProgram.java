import java.io.*;
import java.net.*;
import java.util.*;

public class ClientProgram {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 1234;

        try {
            Socket socket = new Socket(host, port);
            System.out.println("Terhubung ke server " + host + " pada port " + port);

            // stream input dan output
            Scanner input = new Scanner(socket.getInputStream());
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            Scanner userInput = new Scanner(System.in);

            // baca pesan awal dari server
            System.out.println("Server: " + input.nextLine());

            // komunikasi dua arah
            String message;
            while (true) {
                System.out.print("Anda: ");
                message = userInput.nextLine();
                output.println(message);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

                // baca balasan dari server
                String response = input.nextLine();
                System.out.println("Server: " + response);
            }

            socket.close();
            System.out.println("Koneksi ditutup.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
