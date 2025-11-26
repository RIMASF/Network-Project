import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;
import java.util.Random;

public class Client {
    
    private static final double Error = 0.40;//Probability of an Error is 40%
    public static void main(String[] args) {
        
        String ServerAddress_IP = "172.10.20.6"; // this is IP for Server "local host"
        int portNumper = 222; // this is port Number for Server 
        Socket socket; // this is socket for Client
        
        
        // this is code to connect 'client to server'
        try {
            socket = new Socket(ServerAddress_IP, portNumper);
            
            // stream to write data to server (send data to server)
            DataOutputStream OutToServer = new DataOutputStream(socket.getOutputStream());
    
            // stream to read data from server (receive data from server)
            BufferedReader InFromSerevr = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            
            //Read Commands From User
            Scanner FromUser = new Scanner(System.in);
             
            while (true) {

                // prompt the user for a command
                System.out.print("Enter one command from the list [ENC/DEC/Q]: ");
                String command = FromUser.nextLine().toUpperCase().trim();

                if (command.equals("Q"))
                {
                    OutToServer.writeBytes("Q\n");
                    socket.close();
                    break; // to end the while loop, if the user enter command (Q) mean [quit]
                }
                
                // Not included in the command list
                 if (!command.equals("ENC") && !command.equals("DEC"))
                {
                    System.out.println("Not included in the command list, Please Enter again from the list [ENC/DEC/Q]: ");
                    continue; // return to the beginning of the while loop, "ask the user to enter the correct command"
                }
                 
                // ask the user to enter text and key
                System.out.print("Enter text: ");
                String text = FromUser.nextLine();

                System.out.print("Enter key: ");
                String key = FromUser.nextLine(); 
               
                // this is code if there is an error (Missing text or key)
                if (key.isEmpty() || text.isEmpty()) 
                {
                    System.out.println("Error: Missing key or text.");
                    continue;// return to the beginning of the while loop, "ask the user to enter the command again"
                }
                
                // code if the user enter the key but isn`t an integer value
                try {

                    Integer.parseInt(key);

                } //end try
                catch (NumberFormatException e) {

                    System.out.println("Error: Key must be an integer.");
                    continue;// return to the beginning of the while loop, "ask the user to enter the correct Key again[in Integer]"

                }//end catch
                 
                // send [the command, key, and text ] to the server with random errors (using method "GenerateRandomErrors()")
                String requestUser = GenerateRandomErrors(command, key, text);
                OutToServer.writeBytes(requestUser + "\n"); // send requst to the server
                 
                               
                // Read the response from the server
                String response = InFromSerevr.readLine();

                if (response.startsWith("200 OK"))
                {
                    
                    // Show to the user the result if the response is 200 OK
                    System.out.println("Result: " + response);

                } else {

                    // Show to the user an error message otherwise
                    System.out.println("Error: " + response);

                }
               
               
            }//end while loop
              
              
        }//end try
        
        catch(Exception e) {
            
            System.out.println("Server is down, please try later.");
        
        }//end catch
           
         
    }//end main
     
    
    // Method code to generate random errors in the request with specified probability 40%
    
    private static String GenerateRandomErrors(String command, String key, String text) {

        Random randoms = new Random();

        if (randoms.nextDouble() < Error)//send randoms errors 
        { 
             
            int TypeOfError = randoms.nextInt(3); // Randomly errors type from 0 to 2 
   
               switch (TypeOfError) {

                    case 0: // Error: Missing command (300)
                       return " " + key + " " + text;

                    case 1: // Error: Missing key (301)
                       return command + " " + text;

                    case 2: // Error: Missing text (400)
                       return command + " " + key;

                    default: // No error here
                       return command + " " + key + " " + text;
                }
        } else {
               return command + " " + key + " " + text; // No error also
            }

    }//end GenerateRandomErrors method
     
   
   }//end class Client
