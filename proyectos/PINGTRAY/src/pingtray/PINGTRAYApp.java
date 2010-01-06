/*
 * PINGTRAYApp.java
 */

package pingtray;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
/**
 *
 * @author  under
 */

public class PINGTRAYApp
{
   static TrayIcon trayIcon;
   static boolean outputrunned = false;
   
    public PINGTRAYApp()
    {
        
        if (SystemTray.isSupported()) {

            SystemTray tray = SystemTray.getSystemTray();
            Image image = Toolkit.getDefaultToolkit().getImage("ok_icon.png");

           
//              ActionListener rehashListener = new ActionListener(){
//                public void actionPerformed(ActionEvent e) {  
//                    pingProc.tumbantonio();
//                    new pingProc(rehaship, rehashsensitivity, rehashtamanno);
//                    trayIcon.displayMessage("Ejecut� un rehash.", 
//                        "Recarg� el archivo de configuraci�n",
//                        TrayIcon.MessageType.INFO);
//                    (new Thread(new pingProc("192.168.1.1", 3, "1"))).start(); 
//                }
//            };
            
            ActionListener opcionListener = new ActionListener(){
                public void actionPerformed(ActionEvent e) {  
              java.awt.EventQueue.invokeLater(new Runnable() {
                 public void run() {
                    new PingOldGUI().setVisible(true);}});
                }
            };
            
            ActionListener outputListener = new ActionListener(){
                public void actionPerformed(ActionEvent e) {  
              java.awt.EventQueue.invokeLater(new Runnable() {
                 public void run() {
                    new OutPut().setVisible(true);}});
                    outputrunned = true;
                }
            };
            
            ActionListener exitListener = new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Saliendo...");
                    pingProc.tumbantonio();
                    System.exit(0);
                }
            };
            
            PopupMenu popup = new PopupMenu();
            
//            MenuItem rehashItem = new MenuItem("Rehash");
//            rehashItem.addActionListener(rehashListener);
//            popup.add(rehashItem);
            
            MenuItem OpcionesItem = new MenuItem("Opciones");
            OpcionesItem.addActionListener(opcionListener);
            popup.add(OpcionesItem);
                                  
            MenuItem OutputItem = new MenuItem("Output");
            OutputItem.addActionListener(outputListener);
            popup.add(OutputItem);
            
            popup.addSeparator();
            
            MenuItem defaultItem = new MenuItem("Salir");
            defaultItem.addActionListener(exitListener);
            popup.add(defaultItem);
                        

            trayIcon = new TrayIcon(image, "PING Tray", popup);

            ActionListener actionListener = new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    java.awt.EventQueue.invokeLater(new Runnable() {
                 public void run() {
                    new PingOldGUI().setVisible(true);}});
                } 
            };
            
            trayIcon.setImageAutoSize(true);
            trayIcon.addActionListener(actionListener);
                      
               try {
                      tray.add(trayIcon);
               } catch (AWTException e) {
                    System.err.println("El TrayIcon no se pudo adicionar.");
               }

        } else {
            System.err.println("El System Tray no esta soportado en este SO.");
        }
    }
    
 
    public static void cambiaimg(int cual) {
        if (cual == 1) {
        Image image1 = Toolkit.getDefaultToolkit().getImage("ko_icon.png");
        trayIcon.setImage(image1);
        } else {
        Image image1 = Toolkit.getDefaultToolkit().getImage("ok_icon.png");
        trayIcon.setImage(image1);    
        } 
            
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        PINGTRAYApp main = new PINGTRAYApp();
        String ip = ConfIO.doRead();
        (new Thread(new pingProc(ip, 3, "1"))).start();        
    }

    
}
