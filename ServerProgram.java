import java.io.*;
import java.net.*;
import java.util.*;

public class ServerProgram {
    public static void main(String[] args) {
        int port = 1234; // port server
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server berjalan di port " + port + "...");
            System.out.println("Menunggu koneksi client...");

            Socket socket = serverSocket.accept(); // menunggu koneksi client
            System.out.println("Client terhubung: " + socket.getInetAddress());

            // siapkan stream input dan output
            Scanner input = new Scanner(socket.getInputStream());
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            output.println("Selamat datang di server! Ketik 'exit' untuk keluar.");

            // komunikasi dua arah
            String message;
            while (true) {
                message = input.nextLine();
                if (message.equalsIgnoreCase("exit")) {
                    output.println("Koneksi ditutup. Sampai jumpa!");
                    break;
                }
                System.out.println("Pesan dari client: " + message);
                output.println("Server menerima: " + message.toUpperCase());
            }

            // tutup koneksi
            socket.close();
            serverSocket.close();
            System.out.println("Server ditutup.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
