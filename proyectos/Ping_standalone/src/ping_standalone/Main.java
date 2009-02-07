/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package ping_standalone;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 *
 * @author under
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        	if (args.length < 2) {
	    System.out
		    .println("Usage: java -jar " +
		    		"PingAndComplain <address> <sensitivity>");
	    return;
	}

	String ip = args[0];
	int sensitivity = Integer.parseInt(args[1]);
//	String audioFileName = "D:\\programmiJava\\complain.wav";
//	if (args.length == 3) {
//	    audioFileName = args[2];
//	}

	String pingCmd = "ping " + ip; // + " -t";
	Process process = null;

	BufferedReader in = null;
	try {
	    System.out.println("Ping and Complain starting...");

	    Runtime runtime = Runtime.getRuntime();
	    process = runtime.exec(pingCmd);

	    in = new BufferedReader(new InputStreamReader(process
		    .getInputStream()));

	    String inputLine = in.readLine();

	    int i = 0;
	    int consecutiveFailures = 0;
	    while ((inputLine != null)) {
		if (inputLine.length() > 0) {
		    System.out.println(i++ + " '" + inputLine + "'");
		    if (!inputLine.contains("TTL")) {
			consecutiveFailures++;
			if (consecutiveFailures > sensitivity) {
                            
			System.out.println("thiz iz some fuckeup zhit\n");
                        
			  consecutiveFailures = 0;
			}
		    } else {
			consecutiveFailures = 0;
		    }
		}
		inputLine = in.readLine();
	    }

	} catch (IOException e) {
	    // TODO Auto-generated catch block
	    e.printStackTrace();
	} 
	  finally {
	    process.destroy();
	    try {
		in.close();
	    } catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	    }
	    System.out.println("program exiting");
	}

    }

}
