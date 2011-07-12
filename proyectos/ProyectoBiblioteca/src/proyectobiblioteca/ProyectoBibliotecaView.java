/*
 * ProyectoBibliotecaView.java
 * 
 * Copyright (C) 2011 Aliet Exposito <aliet.exposito [at] gmail [dot] com>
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

package proyectobiblioteca;

import org.jdesktop.application.Action;
import org.jdesktop.application.ResourceMap;
import org.jdesktop.application.SingleFrameApplication;
import org.jdesktop.application.FrameView;
import org.jdesktop.application.TaskMonitor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import javax.swing.Icon;
import javax.swing.JDialog;
import javax.swing.JFrame;

/**
 * The application's main frame.
 */
public class ProyectoBibliotecaView extends FrameView {

    public ProyectoBibliotecaView(SingleFrameApplication app) {
        super(app);

        initComponents();

        // status bar initialization - message timeout, idle icon and busy animation, etc
        ResourceMap resourceMap = getResourceMap();
        int messageTimeout = resourceMap.getInteger("StatusBar.messageTimeout");
        messageTimer = new Timer(messageTimeout, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                statusMessageLabel.setText("");
            }
        });
        messageTimer.setRepeats(false);
        int busyAnimationRate = resourceMap.getInteger("StatusBar.busyAnimationRate");
        for (int i = 0; i < busyIcons.length; i++) {
            busyIcons[i] = resourceMap.getIcon("StatusBar.busyIcons[" + i + "]");
        }
        busyIconTimer = new Timer(busyAnimationRate, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                busyIconIndex = (busyIconIndex + 1) % busyIcons.length;
                statusAnimationLabel.setIcon(busyIcons[busyIconIndex]);
            }
        });
        idleIcon = resourceMap.getIcon("StatusBar.idleIcon");
        statusAnimationLabel.setIcon(idleIcon);
        progressBar.setVisible(false);

        // connecting action tasks to status bar via TaskMonitor
        TaskMonitor taskMonitor = new TaskMonitor(getApplication().getContext());
        taskMonitor.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                String propertyName = evt.getPropertyName();
                if ("started".equals(propertyName)) {
                    if (!busyIconTimer.isRunning()) {
                        statusAnimationLabel.setIcon(busyIcons[0]);
                        busyIconIndex = 0;
                        busyIconTimer.start();
                    }
                    progressBar.setVisible(true);
                    progressBar.setIndeterminate(true);
                } else if ("done".equals(propertyName)) {
                    busyIconTimer.stop();
                    statusAnimationLabel.setIcon(idleIcon);
                    progressBar.setVisible(false);
                    progressBar.setValue(0);
                } else if ("message".equals(propertyName)) {
                    String text = (String)(evt.getNewValue());
                    statusMessageLabel.setText((text == null) ? "" : text);
                    messageTimer.restart();
                } else if ("progress".equals(propertyName)) {
                    int value = (Integer)(evt.getNewValue());
                    progressBar.setVisible(true);
                    progressBar.setIndeterminate(false);
                    progressBar.setValue(value);
                }
            }
        });
// a partir de aqui desactivo los elementos del menu hasta el logueo positivo...
        insertarMenu.setEnabled(false);
        actualizarMenu.setEnabled(false);
        infoMenu.setEnabled(false);
        eliminarMenu.setEnabled(false);
        registroMenu.setEnabled(false);
    }

    @Action
    public void showAboutBox() {
        if (aboutBox == null) {
            JFrame mainFrame = ProyectoBibliotecaApp.getApplication().getMainFrame();
            aboutBox = new ProyectoBibliotecaAboutBox(mainFrame);
            aboutBox.setLocationRelativeTo(mainFrame);
        }
        ProyectoBibliotecaApp.getApplication().show(aboutBox);
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        menuBar = new javax.swing.JMenuBar();
        javax.swing.JMenu fileMenu = new javax.swing.JMenu();
        conectarBD = new javax.swing.JMenuItem();
        javax.swing.JMenuItem exitMenuItem = new javax.swing.JMenuItem();
        insertarMenu = new javax.swing.JMenu();
        insertarUsuario = new javax.swing.JMenuItem();
        insertarUsuarioEventual = new javax.swing.JMenuItem();
        insertarMaterial = new javax.swing.JMenuItem();
        insertarLibro = new javax.swing.JMenuItem();
        insertarRevista = new javax.swing.JMenuItem();
        insertarLibroInfantil = new javax.swing.JMenuItem();
        registroMenu = new javax.swing.JMenu();
        prestamoUsuario = new javax.swing.JMenuItem();
        devolucionMaterial = new javax.swing.JMenuItem();
        actualizarMenu = new javax.swing.JMenu();
        archivoHistorico = new javax.swing.JMenuItem();
        pesoMaximo = new javax.swing.JMenuItem();
        infoMenu = new javax.swing.JMenu();
        extraerInfoMaterial = new javax.swing.JMenuItem();
        extraerDatosUsuarioYMaterial = new javax.swing.JMenuItem();
        extraerDatosArchivoHistorico = new javax.swing.JMenuItem();
        eliminarMenu = new javax.swing.JMenu();
        eliminarUsuarioMenu = new javax.swing.JMenuItem();
        eliminarMaterialMenu = new javax.swing.JMenuItem();
        eliminarLibro = new javax.swing.JMenuItem();
        eliminarRevista = new javax.swing.JMenuItem();
        eliminarLibroInfantil = new javax.swing.JMenuItem();
        javax.swing.JMenu helpMenu = new javax.swing.JMenu();
        javax.swing.JMenuItem aboutMenuItem = new javax.swing.JMenuItem();
        statusPanel = new javax.swing.JPanel();
        javax.swing.JSeparator statusPanelSeparator = new javax.swing.JSeparator();
        statusMessageLabel = new javax.swing.JLabel();
        statusAnimationLabel = new javax.swing.JLabel();
        progressBar = new javax.swing.JProgressBar();

        mainPanel.setName("mainPanel"); // NOI18N

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 582, Short.MAX_VALUE)
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 290, Short.MAX_VALUE)
        );

        menuBar.setName("menuBar"); // NOI18N

        org.jdesktop.application.ResourceMap resourceMap = org.jdesktop.application.Application.getInstance(proyectobiblioteca.ProyectoBibliotecaApp.class).getContext().getResourceMap(ProyectoBibliotecaView.class);
        fileMenu.setText(resourceMap.getString("fileMenu.text")); // NOI18N
        fileMenu.setName("fileMenu"); // NOI18N

        conectarBD.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_C, java.awt.event.InputEvent.CTRL_MASK));
        conectarBD.setMnemonic('C');
        conectarBD.setText(resourceMap.getString("conectarBD.text")); // NOI18N
        conectarBD.setToolTipText(resourceMap.getString("conectarBD.toolTipText")); // NOI18N
        conectarBD.setName("conectarBD"); // NOI18N
        conectarBD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                conectarBDActionPerformed(evt);
            }
        });
        fileMenu.add(conectarBD);

        javax.swing.ActionMap actionMap = org.jdesktop.application.Application.getInstance(proyectobiblioteca.ProyectoBibliotecaApp.class).getContext().getActionMap(ProyectoBibliotecaView.class, this);
        exitMenuItem.setAction(actionMap.get("quit")); // NOI18N
        exitMenuItem.setText(resourceMap.getString("exitMenuItem.text")); // NOI18N
        exitMenuItem.setToolTipText(resourceMap.getString("exitMenuItem.toolTipText")); // NOI18N
        exitMenuItem.setName("exitMenuItem"); // NOI18N
        fileMenu.add(exitMenuItem);

        menuBar.add(fileMenu);

        insertarMenu.setText(resourceMap.getString("insertarMenu.text")); // NOI18N
        insertarMenu.setName("insertarMenu"); // NOI18N

        insertarUsuario.setMnemonic('U');
        insertarUsuario.setText(resourceMap.getString("insertarUsuarioMenuItem.text")); // NOI18N
        insertarUsuario.setName("insertarUsuarioMenuItem"); // NOI18N
        insertarUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertarUsuarioActionPerformed(evt);
            }
        });
        insertarMenu.add(insertarUsuario);

        insertarUsuarioEventual.setMnemonic('E');
        insertarUsuarioEventual.setText(resourceMap.getString("insertarUsuarioEventual.text")); // NOI18N
        insertarUsuarioEventual.setName("insertarUsuarioEventual"); // NOI18N
        insertarUsuarioEventual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertarUsuarioEventualActionPerformed(evt);
            }
        });
        insertarMenu.add(insertarUsuarioEventual);

        insertarMaterial.setMnemonic('M');
        insertarMaterial.setText(resourceMap.getString("insertarMaterial.text")); // NOI18N
        insertarMaterial.setName("insertarMaterial"); // NOI18N
        insertarMaterial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertarMaterialActionPerformed(evt);
            }
        });
        insertarMenu.add(insertarMaterial);

        insertarLibro.setMnemonic('L');
        insertarLibro.setText(resourceMap.getString("insertarLibro.text")); // NOI18N
        insertarLibro.setName("insertarLibro"); // NOI18N
        insertarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertarLibroActionPerformed(evt);
            }
        });
        insertarMenu.add(insertarLibro);

        insertarRevista.setMnemonic('R');
        insertarRevista.setText(resourceMap.getString("insertarRevista.text")); // NOI18N
        insertarRevista.setName("insertarRevista"); // NOI18N
        insertarRevista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertarRevistaActionPerformed(evt);
            }
        });
        insertarMenu.add(insertarRevista);

        insertarLibroInfantil.setMnemonic('I');
        insertarLibroInfantil.setText(resourceMap.getString("insertarLibroInfantil.text")); // NOI18N
        insertarLibroInfantil.setName("insertarLibroInfantil"); // NOI18N
        insertarLibroInfantil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertarLibroInfantilActionPerformed(evt);
            }
        });
        insertarMenu.add(insertarLibroInfantil);

        menuBar.add(insertarMenu);

        registroMenu.setText(resourceMap.getString("registroMenu.text")); // NOI18N
        registroMenu.setName("registroMenu"); // NOI18N

        prestamoUsuario.setMnemonic('P');
        prestamoUsuario.setText(resourceMap.getString("prestamoUsuario.text")); // NOI18N
        prestamoUsuario.setName("prestamoUsuario"); // NOI18N
        prestamoUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                prestamoUsuarioActionPerformed(evt);
            }
        });
        registroMenu.add(prestamoUsuario);

        devolucionMaterial.setMnemonic('D');
        devolucionMaterial.setText(resourceMap.getString("devolucionMaterial.text")); // NOI18N
        devolucionMaterial.setName("devolucionMaterial"); // NOI18N
        devolucionMaterial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                devolucionMaterialActionPerformed(evt);
            }
        });
        registroMenu.add(devolucionMaterial);

        menuBar.add(registroMenu);

        actualizarMenu.setText(resourceMap.getString("actualizarMenu.text")); // NOI18N
        actualizarMenu.setName("actualizarMenu"); // NOI18N

        archivoHistorico.setMnemonic('H');
        archivoHistorico.setText(resourceMap.getString("archivoHistorico.text")); // NOI18N
        archivoHistorico.setName("archivoHistorico"); // NOI18N
        archivoHistorico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                archivoHistoricoActionPerformed(evt);
            }
        });
        actualizarMenu.add(archivoHistorico);

        pesoMaximo.setMnemonic('M');
        pesoMaximo.setText(resourceMap.getString("pesoMaximo.text")); // NOI18N
        pesoMaximo.setName("pesoMaximo"); // NOI18N
        pesoMaximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pesoMaximoActionPerformed(evt);
            }
        });
        actualizarMenu.add(pesoMaximo);

        menuBar.add(actualizarMenu);

        infoMenu.setText(resourceMap.getString("infoMenu.text")); // NOI18N
        infoMenu.setName("infoMenu"); // NOI18N

        extraerInfoMaterial.setMnemonic('M');
        extraerInfoMaterial.setText(resourceMap.getString("extraerInfoMaterial.text")); // NOI18N
        extraerInfoMaterial.setName("extraerInfoMaterial"); // NOI18N
        extraerInfoMaterial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                extraerInfoMaterialActionPerformed(evt);
            }
        });
        infoMenu.add(extraerInfoMaterial);

        extraerDatosUsuarioYMaterial.setMnemonic('U');
        extraerDatosUsuarioYMaterial.setText(resourceMap.getString("extraerDatosUsuarioYMaterial.text")); // NOI18N
        extraerDatosUsuarioYMaterial.setName("extraerDatosUsuarioYMaterial"); // NOI18N
        extraerDatosUsuarioYMaterial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                extraerDatosUsuarioYMaterialActionPerformed(evt);
            }
        });
        infoMenu.add(extraerDatosUsuarioYMaterial);

        extraerDatosArchivoHistorico.setMnemonic('H');
        extraerDatosArchivoHistorico.setText(resourceMap.getString("extraerDatosArchivoHistorico.text")); // NOI18N
        extraerDatosArchivoHistorico.setName("extraerDatosArchivoHistorico"); // NOI18N
        extraerDatosArchivoHistorico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                extraerDatosArchivoHistoricoActionPerformed(evt);
            }
        });
        infoMenu.add(extraerDatosArchivoHistorico);

        menuBar.add(infoMenu);

        eliminarMenu.setText(resourceMap.getString("eliminarMenu.text")); // NOI18N
        eliminarMenu.setName("eliminarMenu"); // NOI18N

        eliminarUsuarioMenu.setMnemonic('U');
        eliminarUsuarioMenu.setText(resourceMap.getString("eliminarUsuarioMenu.text")); // NOI18N
        eliminarUsuarioMenu.setName("eliminarUsuarioMenu"); // NOI18N
        eliminarUsuarioMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarUsuarioMenuActionPerformed(evt);
            }
        });
        eliminarMenu.add(eliminarUsuarioMenu);

        eliminarMaterialMenu.setMnemonic('M');
        eliminarMaterialMenu.setText(resourceMap.getString("eliminarMaterialMenu.text")); // NOI18N
        eliminarMaterialMenu.setName("eliminarMaterialMenu"); // NOI18N
        eliminarMaterialMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarMaterialMenuActionPerformed(evt);
            }
        });
        eliminarMenu.add(eliminarMaterialMenu);

        eliminarLibro.setMnemonic('L');
        eliminarLibro.setText(resourceMap.getString("eliminarLibro.text")); // NOI18N
        eliminarLibro.setName("eliminarLibro"); // NOI18N
        eliminarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarLibroActionPerformed(evt);
            }
        });
        eliminarMenu.add(eliminarLibro);

        eliminarRevista.setMnemonic('R');
        eliminarRevista.setText(resourceMap.getString("eliminarRevista.text")); // NOI18N
        eliminarRevista.setName("eliminarRevista"); // NOI18N
        eliminarRevista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarRevistaActionPerformed(evt);
            }
        });
        eliminarMenu.add(eliminarRevista);

        eliminarLibroInfantil.setMnemonic('I');
        eliminarLibroInfantil.setText(resourceMap.getString("eliminarLibroInfantil.text")); // NOI18N
        eliminarLibroInfantil.setName("eliminarLibroInfantil"); // NOI18N
        eliminarLibroInfantil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarLibroInfantilActionPerformed(evt);
            }
        });
        eliminarMenu.add(eliminarLibroInfantil);

        menuBar.add(eliminarMenu);

        helpMenu.setText(resourceMap.getString("helpMenu.text")); // NOI18N
        helpMenu.setName("helpMenu"); // NOI18N

        aboutMenuItem.setAction(actionMap.get("showAboutBox")); // NOI18N
        aboutMenuItem.setText(resourceMap.getString("aboutMenuItem.text")); // NOI18N
        aboutMenuItem.setToolTipText(resourceMap.getString("aboutMenuItem.toolTipText")); // NOI18N
        aboutMenuItem.setName("aboutMenuItem"); // NOI18N
        helpMenu.add(aboutMenuItem);

        menuBar.add(helpMenu);

        statusPanel.setName("statusPanel"); // NOI18N

        statusPanelSeparator.setName("statusPanelSeparator"); // NOI18N

        statusMessageLabel.setName("statusMessageLabel"); // NOI18N

        statusAnimationLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        statusAnimationLabel.setName("statusAnimationLabel"); // NOI18N

        progressBar.setName("progressBar"); // NOI18N

        javax.swing.GroupLayout statusPanelLayout = new javax.swing.GroupLayout(statusPanel);
        statusPanel.setLayout(statusPanelLayout);
        statusPanelLayout.setHorizontalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(statusPanelSeparator, javax.swing.GroupLayout.DEFAULT_SIZE, 582, Short.MAX_VALUE)
            .addGroup(statusPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(statusMessageLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 398, Short.MAX_VALUE)
                .addComponent(progressBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(statusAnimationLabel)
                .addContainerGap())
        );
        statusPanelLayout.setVerticalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusPanelLayout.createSequentialGroup()
                .addComponent(statusPanelSeparator, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(statusMessageLabel)
                    .addComponent(statusAnimationLabel)
                    .addComponent(progressBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3))
        );

        setComponent(mainPanel);
        setMenuBar(menuBar);
        setStatusBar(statusPanel);
    }// </editor-fold>//GEN-END:initComponents

    private void conectarBDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_conectarBDActionPerformed
        // TODO add your handling code here:
     LoginJDialog login = new LoginJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(), true);
     login.setLocationRelativeTo(mainPanel);
//     login.setSize(225, 280);
     login.setVisible(true);
     if (EstadoDeLogueo.loginSuccesfull == true) 
     {
        conectarBD.setEnabled(false);
        insertarMenu.setEnabled(true);
        actualizarMenu.setEnabled(true);
        infoMenu.setEnabled(true);
        eliminarMenu.setEnabled(true);
        registroMenu.setEnabled(true);
     }
    }//GEN-LAST:event_conectarBDActionPerformed

    private void insertarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertarUsuarioActionPerformed
        // TODO add your handling code here:
        InsertarUsuarioJDialog dialogoInsertarUsuario = new InsertarUsuarioJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoInsertarUsuario.setLocationRelativeTo(mainPanel);
        dialogoInsertarUsuario.setVisible(true);
    }//GEN-LAST:event_insertarUsuarioActionPerformed

    private void eliminarUsuarioMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarUsuarioMenuActionPerformed
        // TODO add your handling code here:
        EliminarUsuarioJDialog dialogoEliminarUsuario = new EliminarUsuarioJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoEliminarUsuario.setLocationRelativeTo(mainPanel);
        dialogoEliminarUsuario.setVisible(true);
    }//GEN-LAST:event_eliminarUsuarioMenuActionPerformed

    private void eliminarMaterialMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarMaterialMenuActionPerformed
        // TODO add your handling code here:
        EliminarMaterialJDialog dialogoEliminarMaterial = new EliminarMaterialJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoEliminarMaterial.setLocationRelativeTo(mainPanel);
        dialogoEliminarMaterial.setVisible(true);
    }//GEN-LAST:event_eliminarMaterialMenuActionPerformed

    private void insertarMaterialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertarMaterialActionPerformed
        // TODO add your handling code here:
        InsertarMaterialJDialog dialogoInsertarMaterial = new InsertarMaterialJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoInsertarMaterial.setLocationRelativeTo(mainPanel);
        dialogoInsertarMaterial.setVisible(true);
    }//GEN-LAST:event_insertarMaterialActionPerformed

    private void insertarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertarLibroActionPerformed
        // TODO add your handling code here:
        InsertarLibroJDialog dialogoInsertarLibro = new InsertarLibroJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoInsertarLibro.setLocationRelativeTo(mainPanel);
        dialogoInsertarLibro.setVisible(true);
    }//GEN-LAST:event_insertarLibroActionPerformed

    private void insertarRevistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertarRevistaActionPerformed
        // TODO add your handling code here:
        InsertarRevistasJDialog dialogoInsertarRevistas = new InsertarRevistasJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoInsertarRevistas.setLocationRelativeTo(mainPanel);
        dialogoInsertarRevistas.setVisible(true);
    }//GEN-LAST:event_insertarRevistaActionPerformed

    private void insertarLibroInfantilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertarLibroInfantilActionPerformed
        // TODO add your handling code here:
        InsertarLibroInfantilJDialog dialogoInsertarInfantilLibro = new InsertarLibroInfantilJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoInsertarInfantilLibro.setLocationRelativeTo(mainPanel);
        dialogoInsertarInfantilLibro.setVisible(true);
    }//GEN-LAST:event_insertarLibroInfantilActionPerformed

    private void insertarUsuarioEventualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertarUsuarioEventualActionPerformed
        // TODO add your handling code here:
        InsertarUsuarioEventualJDialog dialogoInsertarUsuarioEventual = new InsertarUsuarioEventualJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoInsertarUsuarioEventual.setLocationRelativeTo(mainPanel);
        dialogoInsertarUsuarioEventual.setVisible(true);
    }//GEN-LAST:event_insertarUsuarioEventualActionPerformed

    private void archivoHistoricoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_archivoHistoricoActionPerformed
        // TODO add your handling code here:
        ArchivoHistorico.ActualizarArchivoHistorico();
    }//GEN-LAST:event_archivoHistoricoActionPerformed

    private void eliminarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarLibroActionPerformed
        // TODO add your handling code here:
        EliminarLibroJDialog dialogoLibroMaterial = new EliminarLibroJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoLibroMaterial.setLocationRelativeTo(mainPanel);
        dialogoLibroMaterial.setVisible(true);
    }//GEN-LAST:event_eliminarLibroActionPerformed

    private void eliminarRevistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarRevistaActionPerformed
        // TODO add your handling code here:
        EliminarRevistaJDialog dialogoRevistaMaterial = new EliminarRevistaJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoRevistaMaterial.setLocationRelativeTo(mainPanel);
        dialogoRevistaMaterial.setVisible(true);
    }//GEN-LAST:event_eliminarRevistaActionPerformed

    private void eliminarLibroInfantilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarLibroInfantilActionPerformed
        // TODO add your handling code here:
        EliminarLibroInfantilJDialog dialogoLibroInfantilMaterial = new EliminarLibroInfantilJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoLibroInfantilMaterial.setLocationRelativeTo(mainPanel);
        dialogoLibroInfantilMaterial.setVisible(true);
    }//GEN-LAST:event_eliminarLibroInfantilActionPerformed

    private void extraerDatosArchivoHistoricoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_extraerDatosArchivoHistoricoActionPerformed
        // TODO add your handling code here:
        ListaArchivoHistoricoJDialog dialogoListaArchivoHistorico = new ListaArchivoHistoricoJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoListaArchivoHistorico.setLocationRelativeTo(mainPanel);
        dialogoListaArchivoHistorico.setVisible(true);
    }//GEN-LAST:event_extraerDatosArchivoHistoricoActionPerformed

    private void devolucionMaterialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_devolucionMaterialActionPerformed
        // TODO add your handling code here:
        DevolucionMaterialJDialog dialogoDevolucionMaterial = new DevolucionMaterialJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoDevolucionMaterial.setLocationRelativeTo(mainPanel);
        dialogoDevolucionMaterial.setVisible(true);
    }//GEN-LAST:event_devolucionMaterialActionPerformed

    private void prestamoUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prestamoUsuarioActionPerformed
        // TODO add your handling code here:
        PrestamoMaterialJDialog dialogoPrestamoMaterial = new PrestamoMaterialJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoPrestamoMaterial.setLocationRelativeTo(mainPanel);
        dialogoPrestamoMaterial.setVisible(true);
    }//GEN-LAST:event_prestamoUsuarioActionPerformed

    private void pesoMaximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesoMaximoActionPerformed
        // TODO add your handling code here:
        ActualizarPesoMaximoJDialog dialogoActualizarPesoMaximo = new ActualizarPesoMaximoJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoActualizarPesoMaximo.setLocationRelativeTo(mainPanel);
        dialogoActualizarPesoMaximo.setVisible(true);
    }//GEN-LAST:event_pesoMaximoActionPerformed

    private void extraerInfoMaterialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_extraerInfoMaterialActionPerformed
        // TODO add your handling code here:
        ListaDatosMaterialJDialog dialogoListaDatosMaterial = new ListaDatosMaterialJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoListaDatosMaterial.setLocationRelativeTo(mainPanel);
        dialogoListaDatosMaterial.setVisible(true);
    }//GEN-LAST:event_extraerInfoMaterialActionPerformed

    private void extraerDatosUsuarioYMaterialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_extraerDatosUsuarioYMaterialActionPerformed
        // TODO add your handling code here:
        ListaPrestamosUsuarioJDialog dialogoListaPrestamosUsuario = new ListaPrestamosUsuarioJDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(),true);
        dialogoListaPrestamosUsuario.setLocationRelativeTo(mainPanel);
        dialogoListaPrestamosUsuario.setVisible(true);
    }//GEN-LAST:event_extraerDatosUsuarioYMaterialActionPerformed

    // Mis declaraciones de variables
    public static ConexionManejoBD conexionEstaticaGlobal;
    // End mis declaraciones de variables
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu actualizarMenu;
    private javax.swing.JMenuItem archivoHistorico;
    private javax.swing.JMenuItem conectarBD;
    private javax.swing.JMenuItem devolucionMaterial;
    private javax.swing.JMenuItem eliminarLibro;
    private javax.swing.JMenuItem eliminarLibroInfantil;
    private javax.swing.JMenuItem eliminarMaterialMenu;
    private javax.swing.JMenu eliminarMenu;
    private javax.swing.JMenuItem eliminarRevista;
    private javax.swing.JMenuItem eliminarUsuarioMenu;
    private javax.swing.JMenuItem extraerDatosArchivoHistorico;
    private javax.swing.JMenuItem extraerDatosUsuarioYMaterial;
    private javax.swing.JMenuItem extraerInfoMaterial;
    private javax.swing.JMenu infoMenu;
    private javax.swing.JMenuItem insertarLibro;
    private javax.swing.JMenuItem insertarLibroInfantil;
    private javax.swing.JMenuItem insertarMaterial;
    private javax.swing.JMenu insertarMenu;
    private javax.swing.JMenuItem insertarRevista;
    private javax.swing.JMenuItem insertarUsuario;
    private javax.swing.JMenuItem insertarUsuarioEventual;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenuItem pesoMaximo;
    private javax.swing.JMenuItem prestamoUsuario;
    private javax.swing.JProgressBar progressBar;
    private javax.swing.JMenu registroMenu;
    private javax.swing.JLabel statusAnimationLabel;
    private javax.swing.JLabel statusMessageLabel;
    private javax.swing.JPanel statusPanel;
    // End of variables declaration//GEN-END:variables

    private final Timer messageTimer;
    private final Timer busyIconTimer;
    private final Icon idleIcon;
    private final Icon[] busyIcons = new Icon[15];
    private int busyIconIndex = 0;

    private JDialog aboutBox;
}
