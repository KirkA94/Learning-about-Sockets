import java.awt.*;
import java.awt.event.*;
import java.applet.Applet;
import java.awt.event.*;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Receiver extends Applet implements ActionListener, Runnable
{
	
	Scanner keyboard = new Scanner(System.in);
	
	TextArea chatTA;
	TextField messageTF;
	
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
		//add(sendBN);
		sendBN.setLocation(470, 418);
		sendBN.setSize(100, 20);
		sendBN.addActionListener(this);
		
		
		t = new Thread(this);
		t.start();
	}
	
	public void run()
	{
		String message = "";
		
		try
		{
			System.out.println("Creating and Connecting the Socket to the Sender");
			Socket socket = new Socket("localhost", 8080);
			
			System.out.println("Wraps the InputStream in a DataInputStream");
			DataInputStream input = new DataInputStream(socket.getInputStream());
			
			System.out.println("Read message from Sender");
			message = input.readUTF();
			
			System.out.println("Message:" );
			System.out.println(message);
			
		}
		catch(IOException x) {};
		
		chatTA.append(message);		
	}
	
	
	public void actionPerformed(ActionEvent e)
	{
		String message = messageTF.getText();
		
		messageTF.setText("");
		
		chatTA.append(message + "\n");
		
	}
	

}
