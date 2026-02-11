import java.io.*;
import java.net.*;
import java.util.*;

import java.awt.*;
import java.awt.event.*;
import java.applet.Applet;


public class Sender extends Applet implements ActionListener, Runnable
{
	
	Scanner keyboard = new Scanner(System.in);
	
	TextArea chatTA;
	TextField messageTF;
	
	DataOutputStream output;
	
	Thread t;
	
	
	public void init()
	{
		setLayout(null);
		
		chatTA = new TextArea();
		add(chatTA);
		chatTA.setLocation(10, 10);
		chatTA.setSize(560, 400);
		
		messageTF = new TextField();
		add(messageTF);
		messageTF.setLocation(10, 420);
		messageTF.setSize(450, 20);
		
		Button sendBN = new Button("Send");
		add(sendBN);
		sendBN.setLocation(470, 418);
		sendBN.setSize(100, 20);
		sendBN.addActionListener(this);
		
		t = new Thread(this);
		t.start();
	}
	
	public void run()
	{
		try
		{
			System.out.println("Create a Server");
			ServerSocket server = new ServerSocket(8080);
			
			System.out.println("Wait for a Client Socket to connect");
			Socket socket = server.accept();
			
			output = new DataOutputStream(socket.getOutputStream());
		}
		catch(IOException x) {};
		
	}
	
	
	public void actionPerformed(ActionEvent e)
	{
		String message = messageTF.getText();
		
		messageTF.setText("");
		
		chatTA.append(message + "\n");
		
		try
		{
			System.out.println("Sending Message to Receiver");
			output.writeUTF(message);
		}
		catch(IOException x) {};
	}
	
		
/*		
		
		
		System.out.println("SENDER:");
		System.out.println();
		
		try
		{
			System.out.println("Create a Server");
			ServerSocket server = new ServerSocket(8080);
			
			System.out.println("Wait for a Client Socket to connect");
			Socket socket = server.accept();
			
			System.out.println("Wraps the OutputStream in a DataOutputStream");
			DataOutputStream output = new DataOutputStream(socket.getOutputStream());
			
			
			System.out.println("Enter the message you want to send to the Receive:");
			String message = keyboard.nextLine();
						
			
			System.out.println("Sending Message to Receiver");
			output.writeUTF(message);
			
			System.out.println("Close Connection");
			server.close();			
		}
		catch(IOException x) {};
	}
*/	

}
