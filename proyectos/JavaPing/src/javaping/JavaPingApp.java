/*
 * JavaPingApp.java
 */

package javaping;

import org.jdesktop.application.Action;
import org.jdesktop.application.Application;
import org.jdesktop.application.SingleFrameApplication;
//Mis import
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * The main class of the application.
 */
public class JavaPingApp extends SingleFrameApplication {

    /**
     * At startup create and show the main frame of the application.
     */
    @Override protected void startup() {
        show(new JavaPingView(this));
    }

    /**
     * This method is to initialize the specified window by injecting resources.
     * Windows shown in our application come fully initialized from the GUI
     * builder, so this additional configuration is not needed.
     */
    @Override protected void configureWindow(java.awt.Window root) {
    }

    /**
     * A convenient static getter for the application instance.
     * @return the instance of JavaPingApp
     */
    public static JavaPingApp getApplication() {
        return Application.getInstance(JavaPingApp.class);
    }

    /**
     * Main method launching the application.
     */
    public static void main(String[] args) {
        launch(JavaPingApp.class, args);
    }

    @Action
    public void elPing() {
//        String ip = args[0];
//	int sensitivity = Integer.parseInt(args[1]);
        int sensitivity = 3;
//	String audioFileName = "D:\\programmiJava\\complain.wav";
//	if (args.length == 3) {
//	    audioFileName = args[2];
//	}

	String pingCmd = "ping " + "127.0.0.1"; // + " -t" + "-l" tamanno;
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
