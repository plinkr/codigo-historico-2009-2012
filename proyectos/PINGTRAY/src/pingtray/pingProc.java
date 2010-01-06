package pingtray;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.*;
//import java.awt.*;
/**
 *
 * @author under
 */
  public class pingProc implements Runnable {
        
     static Process process = null;
     String runip;
     int runsensitivity;
     String runtamanno; 
     
        public pingProc(String ip, int sensitivity, String tamanno) {
            
            runip = ip;
            runsensitivity = sensitivity;
            runtamanno = tamanno;
}
      public void run() {
          String pingCmd;
          String os_name = System.getProperty("os.name");
//            if (os_name == null) os_name = "linux";
            os_name = os_name.toLowerCase();
/**
 * metodo ping para Linux, se asume por defecto q
 * estamos corriendo sobre este Sistema Operativo...
 */
            pingCmd = "ping " + runip + " -s " + runtamanno;
/**
 * metodo ping para Windows, se comprueba, y en
 * caso afirmativo, se usa el ping correspondiente...
 */
            if (os_name.startsWith("windows "))  {
          pingCmd = "ping.exe " + runip + " -t " + "-l " + runtamanno;
            }
          
        BufferedReader in = null;
	try {
	    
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
                    if (PINGTRAYApp.outputrunned) {
                     OutPut.cambiatexto(inputLine+"\n");
                    }
                      if (!inputLine.contains("TTL") && !inputLine.contains("ttl=")) {
			consecutiveFailures++;
			if (consecutiveFailures > runsensitivity) {
                        PINGTRAYApp.cambiaimg(1);
                        			
			}
		    } else {
			consecutiveFailures = 0;
                        PINGTRAYApp.cambiaimg(0);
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
	    System.out.println("Programa terminado.");
	}
    }
      public static void tumbantonio() {
          process.destroy();
          try {
          process.waitFor();
          } catch (InterruptedException e) {
              e.printStackTrace();
          }
      }


    }