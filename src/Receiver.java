import java.io.*;
import java.net.*;
import java.util.*;

public class Receiver 
{
	
	
	
	public static void main(String[] args)
	{
		System.out.println("Receiver:");
		System.out.println();

		try 
		{
			System.out.println("Creating and Connecting the Socket to a Sender....");
			Socket socket = new Socket("localhost", 9090);
			
			System.out.println("wrapping inputStream (0's and 1's) in DatainputStream (data like string)");
			DataInputStream input =  new DataInputStream(socket.getInputStream());
			
			System.out.println("Reading message from sernder..");
			String message = input.readUTF();
			
			System.out.println("Message : ");
			System.out.println(message);
			
			System.out.println("Press Enter to exit Receiver...");
			new java.util.Scanner(System.in).nextLine();

		} 
		catch (IOException e) {  e.printStackTrace();};
		
		
		
		
	}
}