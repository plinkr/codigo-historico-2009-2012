/*
 * GSMSMSSender.java
 * 
 * Copyright (C) 2012 Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 * 
 * This file is part of "Proyecto Biblioteca para BD".
 * 
 * "Proyecto Biblioteca para BD" is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * "Proyecto Biblioteca para BD" is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with "Proyecto Biblioteca para BD".  If not, see <http ://www.gnu.org/licenses/>.
 */

package jsendsms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class GSMSMSSender {

    private String number;
    private String device;
    private String baudrate;
    private boolean recievedRequest;
    private String message;
//    private  List<String> sendCommand = new ArrayList<String>(); //esta era la otra version usando arreglos...
    private String sendCommand = "";

    public GSMSMSSender(String device, String baudrate, boolean recievedRequest, String number, String message ) {

//        sendCommand.add("gsmsendsms");//version usando arrays, no sirvio, mete un ' ' delante de cada linea...
        
        if (device.isEmpty()) {
            this.device = "/dev/ttyACM0";
//            sendCommand.add("-d "+ this.device);
            sendCommand = sendCommand + " -d "+ this.device;

        } else {
            this.device = device;
//            sendCommand.add("-d "+ this.device.trim());
            sendCommand = sendCommand + " -d "+ this.device.trim();
        }

        if (!baudrate.isEmpty()) {
            this.baudrate = baudrate;
//            sendCommand.add("-b" + this.baudrate.trim());
            sendCommand = sendCommand + " -b " + this.baudrate.trim();

        }
        if (recievedRequest) {
            this.recievedRequest = recievedRequest;
//            sendCommand.add("-r");
            sendCommand = sendCommand + " -r";

        }
        this.number = number;
//        sendCommand.add(this.number.trim());
        sendCommand = sendCommand + " " + this.number.trim();


        this.message = " " + '"' + message.trim() + '"';
//        sendCommand.add(this.message);
        
    }

        public GSMSMSSender(String sexo) {
            System.out.println(sexo);
        }
    public String sendSMS() {
                try {
//                    String[] sendCommandArray = new String[sendCommand.size()];
//                    sendCommand.toArray(sendCommandArray);
            String commandReady = "gsmsendsms"+sendCommand+message;
            Runtime rt = Runtime.getRuntime();
            Process proc = rt.exec(commandReady);
            proc.waitFor();
            InputStream myis = proc.getErrorStream();
            InputStreamReader myisr = new InputStreamReader(myis);
            BufferedReader br = new BufferedReader(myisr);
            String line = null;
            String errorLog = "";
            while ((line = br.readLine()) != null) {
               errorLog += line;
            }
//                    for (String i : sendCommandArray) { //debuggin
                        System.out.println("gsmsendsms"+sendCommand+message);
//                    } //purposes
            return errorLog;
        } catch (InterruptedException ex) {
            Logger.getLogger(GSMSMSSender.class.getName()).log(Level.SEVERE, null, ex);
            return ex.getMessage();
        } catch (IOException ex) {
            Logger.getLogger(GSMSMSSender.class.getName()).log(Level.SEVERE, null, ex);
            return ex.getMessage();
        }
    }
}
