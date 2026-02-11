import java.io.*;
import java.net.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;

public class Sender 
{
	
	static Scanner keyboard = new Scanner(System.in);
	
	public static void main(String[] args)
	{
		System.out.println("SENDER:");
		System.out.println();
		
		try 
		{
			//Side thats going to answer the call
			System.out.println("Creating a Server...");
			ServerSocket server = new ServerSocket(9090);
			
			//accept the phonecall. blocking command which means program does not goes pass this untill a connection comes in.
			System.out.println("Waiting for client socket to connect... one moment");
			Socket socket = server.accept();
			
			//use the socket to get a output stream and wrap it in a dataoutput stream , which will let you communicate output
			System.out.println("wrapping OutputStream (0's and 1's) in DataOutputStream (data like string)");
			DataOutputStream output = new DataOutputStream(socket.getOutputStream());
			
			System.out.println("Enter Message");
			String message = keyboard.nextLine();
			
			System.out.println("Sending message to receiver");
			output.writeUTF(message);
			
			System.out.println("Closing Connection");
			server.close();
			
		} 
		catch (IOException e) {}
	}
	
}
