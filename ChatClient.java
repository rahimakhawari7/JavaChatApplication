
import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * ChatClient - Java Console Chat Application
 * Connects to the server and sends/receives messages.
 */
public class ChatClient {

    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       JAVA CHAT CLIENT");
        System.out.println("================================");

        try (
            Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in)
        ) {

            System.out.println("Connected to chat server!");

            // Thread for receiving messages
            Thread receiveThread = new Thread(() -> {

                try {
                    String message;

                    while ((message = input.readLine()) != null) {
                        System.out.println("\n" + message);
                        System.out.print("You: ");
                    }

                    System.out.println("\nServer disconnected.");

                } catch (IOException e) {
                    System.out.println("\nConnection closed.");
                }
            });

            receiveThread.setDaemon(true);
            receiveThread.start();

            System.out.println("Type your messages below.");
            System.out.println("Enter /quit to leave the chat.\n");

            // Send messages to server
            while (scanner.hasNextLine()) {

                String message = scanner.nextLine();

                output.println(message);

                if (message.equalsIgnoreCase("/quit")) {
                    break;
                }
            }

            System.out.println("You left the chat.");

        } catch (IOException e) {

            System.out.println("Unable to connect to server.");
            System.out.println("Please make sure the server is running.");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
