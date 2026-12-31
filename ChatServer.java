
import java.io.*;
import java.net.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * ChatServer - Multi-user Java Chat Application
 * Accepts multiple clients and broadcasts messages.
 */
public class ChatServer {

    private static final int PORT = 5000;

    // Stores all connected clients
    private static final ConcurrentHashMap<Integer, ClientHandler>
            clients = new ConcurrentHashMap<>();

    // Generates unique IDs
    private static final AtomicInteger userCounter =
            new AtomicInteger(1);

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       JAVA CHAT SERVER");
        System.out.println("================================");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server started on port " + PORT);
            System.out.println("Waiting for clients...\n");

            while (true) {

                Socket socket = serverSocket.accept();

                int userId = userCounter.getAndIncrement();

                ClientHandler client =
                        new ClientHandler(socket, userId);

                clients.put(userId, client);

                new Thread(client).start();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    // Broadcast a message to every connected client
    public static void broadcast(String message) {

        for (ClientHandler client : clients.values()) {
            client.sendMessage(message);
        }
    }

    // Remove disconnected clients
    public static void removeClient(int userId) {

        clients.remove(userId);

        broadcast("User " + userId + " has left the chat.");

        System.out.println("User " + userId + " disconnected.");
    }

    // Handles an individual client
    static class ClientHandler implements Runnable {

        private final Socket socket;
        private final int userId;
        private PrintWriter output;

        public ClientHandler(Socket socket, int userId) {
            this.socket = socket;
            this.userId = userId;
        }

        @Override
        public void run() {

            try {

                BufferedReader input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                output = new PrintWriter(
                        socket.getOutputStream(), true);

                System.out.println("User " + userId + " connected.");

                output.println(
                        "Welcome! Your User ID is: " + userId);

                broadcast("User " + userId + " joined the chat.");

                String message;

                while ((message = input.readLine()) != null) {

                    if (message.equalsIgnoreCase("/quit")) {
                        break;
                    }

                    if (!message.trim().isEmpty()) {

                        String formattedMessage =
                                "User " + userId + ": " + message;

                        System.out.println(formattedMessage);

                        broadcast(formattedMessage);
                    }
                }

            } catch (IOException e) {

                System.out.println(
                        "Connection error for User " + userId);

            } finally {

                removeClient(userId);

                try {
                    socket.close();
                } catch (IOException e) {
                    System.out.println("Error closing socket.");
                }
            }
        }

        // Sends messages to this client safely
        public synchronized void sendMessage(String message) {

            if (output != null) {
                output.println(message);
            }
        }
    }
}
