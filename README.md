My Java Chat Application.
Java Online Chat Application
Introduction
This project is a simple online chat application developed using Java socket programming.

Features
Multiple users can connect to a central server.
Every user receives a unique ID.
Users can send and receive messages.
The server broadcasts messages to all connected clients.
Multithreading allows simultaneous communication.
Technologies Used
Java 25
Socket Programming
ServerSocket
Socket
Multithreading
BufferedReader
PrintWriter
Project Files
ChatServer.java: Handles client connections and broadcasts messages.
ChatClient.java: Connects users and handles messaging.
README.md: Project documentation

4. Project Files
ChatServer.java: Handles client connections and broadcasts messages.
ChatClient.java: Connects users and handles messaging.
README.md: Contains project documentation.
5. How to Run the Application
Step 1: Compile the Java File
javac ChatServer.java ChatClient.java
Step 2: Start the Server
java ChatServer
step 3: Start the Clients
Open two additional terminals and run:
java ChatClient
Step 4: Send Messages
Type a message and press Enter. All connected clients receive the message.
To leave the chat, type:
/quit
6. Implementation Details
Server Implementation
The server uses ServerSocket to accept multiple client connections. Each client receives a unique ID and is handled by a separate thread.
Client Implementation
The client uses Socket to connect to the server. It uses PrintWriter to send messages and BufferedReader to receive messages.
Message Broadcasting
The server maintains a collection of connected clients and broadcasts messages to all connected users.
User Interface
The application provides a simple text-based console interface for sending and receiving messages.
7. Conclusion
This project demonstrates Java socket programming, multithreading, client-server communication, and real-time message broadcasting.
It provides a basic foundation for developing more advanced online chat applications.