import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.io.IOException;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        
        //create a serverSocket to listen on port 222
        ServerSocket listenSocket;
        
        try {

            listenSocket = new ServerSocket(222);
            System.out.println("Server is listening on port 222");
            
            // Accept an incoming "data" from client connection to server             
            Socket clientSocket = listenSocket.accept();
            
            // call method to handle the client request 
            handleClientRequst(clientSocket);
            
 
        }//end try
        catch(Exception e) {
            System.out.print("Server Error");
        }//end catch
        
    }//end main
   
   
    // Method to handle client requests
    private static void handleClientRequst(Socket clientsocket) throws IOException {

        // Setup input and output streams for communication
        BufferedReader inFromClient = new BufferedReader(new InputStreamReader(clientsocket.getInputStream()));
        DataOutputStream outToClient = new DataOutputStream(clientsocket.getOutputStream());
          
        while (true) {

            // Read the request from the client
            String request = inFromClient.readLine();//read request = which is (Command , key , Text) 
              
            if (request == null || request.equalsIgnoreCase("Q"))
            {
                break; // end the while loop if clint sends "Q" or sends empty requst
            }

            
            // Split the request into 3 parts:[command, key, text]
            String[] parts = request.split(" ", 3);
              
            // Handle errors cases
            if (parts.length < 3) 
            {
                outToClient.writeBytes("500: Request is empty" + '\n');
                continue;
            }

              
            String commandS = parts[0];
            String keyS = parts[1];
            String textS = parts[2];

            // if there is missing command
            if (commandS == null || commandS.isEmpty() || (!commandS.equals("ENC") && !commandS.equals("DEC"))) 
            {
                outToClient.writeBytes("300: Bad request command is missing" + '\n');
                continue;
            }
              
              
            // if there is missing key
            if (keyS == null || keyS.isEmpty()) 
            {
                outToClient.writeBytes("301: Bad request the key is missing" + '\n');
                continue;
            }
              
            // if there is missing text
            if (textS == null || textS.isEmpty()) 
            {
                outToClient.writeBytes("400: The text is missing" + '\n');
                continue;
            }
              
            
            // if the user Parse the key isn`t integer
            
            int key2;
            try {

                key2 = Integer.parseInt(keyS);
               
            } catch (NumberFormatException e) {
                
                outToClient.writeBytes("301: Bad request the key is missing" + '\n');
                continue;
            }

            // Perform method (encryption or decryption) based on user choice of the command
            String response;

            if (commandS.equals("ENC")) 
            {
                response = encrypt(textS, key2);

            } else {
                response = decrypt(textS, key2);
            }

            // Send the response to the client
            outToClient.writeBytes("200: OK " + response +"\n" );

        }//end while
              
        // Close the client connection
        clientsocket.close();
              
    }//end the handle client method
    
    
        // encryption method
        private static String encrypt(String text, int key) {
            
            StringBuilder result = new StringBuilder();
            for (char char1 : text.toCharArray()) 
            {
                if (Character.isLetter(char1)) 
                {
                char base = Character.isLowerCase(char1) ? 'a' : 'A';
                result.append( (char) ((char1 - base + key) % 26 + base) );
                }
                else {
                result.append(char1);
                }
            }//end for loop

            return result.toString();

        }//end encryption method
    
    // decryption method by using 'encryption method' [with 26 - key]

    private static String decrypt(String text, int key) {

        return encrypt(text, 26 - key);

    }//end decryption method   
           
            
            

 

}//end class Server
