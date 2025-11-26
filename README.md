# 🔌 TCP Client-Server Java Project

A simple Java application demonstrating TCP socket programming through a basic server-client model. The server listens for incoming connections, and the client sends commands for encryption/decryption operations.

## ✨ Features
- **TCP Connection** - Reliable client-server communication
- **Command Handling** - Support for ENC, DEC, and Q commands
- **Input Validation** - Comprehensive client-side validation
- **Error Handling** - Robust error detection and reporting
- **Random Error Generation** - Testing robustness with simulated errors

## 🛠️ Technologies
- Java
- TCP Sockets
- I/O Streams
- Multi-threading

## 📁 Files
- `Server.java` - Server application handling client requests
- `Client.java` - Client application for user interaction

## 🚀 How It Works
**Server:**
- Waits for client connections on port 222
- Processes encryption/decryption requests
- Returns formatted responses

**Client:**
- Connects to server and sends commands
- Handles user input and validation
- Displays server responses

## 📋 Available Commands
- `ENC` - Encrypt text with provided key
- `DEC` - Decrypt text with provided key
- `Q` - Quit application
