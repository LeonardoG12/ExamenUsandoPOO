package jinterfaz;

import javax.swing.JOptionPane;
import jlogica.*;

public class jfrmexamen extends javax.swing.JFrame {

    String respalumno[] = new String[15];
    int i = 0; //Esta variable contiene la pocicion exacta del  numero de pregunta 

    //int k = 0, l=1;
    int a, b, c; //estas variables se modifican en cada pregunta cambiop
    leerpreguntasrespuestas apr = new leerpreguntasrespuestas();
    jfrmregistro v = new jfrmregistro();

    public jfrmexamen(int unidad) {
        initComponents();
        System.out.println(lblunidad.getText());
        archivounidad au = new archivounidad();
        au.array(true);
        lblunidad.setText("Unidad " + (unidad + 1) + ": " + au.datos[unidad + 1]);
        jLabel1.setText("Pregunta " + (i + 1));
        apr.c = unidad;
        setLocationRelativeTo(null);
        apr.array(true);
        apr.separar(i);
        apr.respcorrectas(true);
        cambiop();
        jlblpregunta1.setText(apr.preyresp[1]);
        jlblopc1.setText(apr.preyresp[a]);
        jlblopc2.setText(apr.preyresp[b]);
        jlblopc3.setText(apr.preyresp[c]);
        jbtnanterior.setEnabled(false);
        jbtnfinalizar.setEnabled(false);
    }

    private jfrmexamen() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        lblunidad = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jbtnanterior = new javax.swing.JButton();
        jbtnsiguiente = new javax.swing.JButton();
        jbtnfinalizar = new javax.swing.JButton();
        labelnc = new javax.swing.JLabel();
        labelnom = new javax.swing.JLabel();
        labelap = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jlblopc2 = new javax.swing.JTextArea();
        jlbl = new javax.swing.JRadioButton();
        jlblo = new javax.swing.JRadioButton();
        jlblopcsd = new javax.swing.JRadioButton();
        valor = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jlblpregunta1 = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        jlblopc1 = new javax.swing.JTextArea();
        jScrollPane5 = new javax.swing.JScrollPane();
        jlblopc3 = new javax.swing.JTextArea();

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(204, 204, 255));

        lblunidad.setFont(new java.awt.Font("Roboto Black", 1, 18)); // NOI18N
        lblunidad.setText("jLabel3");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(90, 90, 90)
                .addComponent(lblunidad)
                .addContainerGap(320, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lblunidad)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel1.setText("jLabel1");

        jbtnanterior.setText("Anterior");
        jbtnanterior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnanteriorActionPerformed(evt);
            }
        });

        jbtnsiguiente.setText("Siguiente");
        jbtnsiguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnsiguienteActionPerformed(evt);
            }
        });

        jbtnfinalizar.setText("Terminar y calificar");
        jbtnfinalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnfinalizarActionPerformed(evt);
            }
        });

        labelnc.setText("jLabel2");

        labelnom.setText("jLabel3");

        labelap.setText("jLabel4");

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setBorder(null);

        jlblopc2.setEditable(false);
        jlblopc2.setBackground(new java.awt.Color(255, 255, 255));
        jlblopc2.setColumns(20);
        jlblopc2.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jlblopc2.setLineWrap(true);
        jlblopc2.setRows(5);
        jlblopc2.setWrapStyleWord(true);
        jlblopc2.setBorder(null);
        jlblopc2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jlblopc2MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jlblopc2);

        buttonGroup1.add(jlbl);

        buttonGroup1.add(jlblo);

        buttonGroup1.add(jlblopcsd);

        valor.setText("jLabel2");

        jScrollPane3.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane3.setBorder(null);

        jlblpregunta1.setEditable(false);
        jlblpregunta1.setBackground(new java.awt.Color(255, 255, 255));
        jlblpregunta1.setColumns(20);
        jlblpregunta1.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jlblpregunta1.setLineWrap(true);
        jlblpregunta1.setRows(5);
        jlblpregunta1.setWrapStyleWord(true);
        jlblpregunta1.setBorder(null);
        jScrollPane3.setViewportView(jlblpregunta1);

        jScrollPane4.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane4.setBorder(null);

        jlblopc1.setEditable(false);
        jlblopc1.setBackground(new java.awt.Color(255, 255, 255));
        jlblopc1.setColumns(20);
        jlblopc1.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jlblopc1.setLineWrap(true);
        jlblopc1.setRows(5);
        jlblopc1.setWrapStyleWord(true);
        jlblopc1.setBorder(null);
        jlblopc1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jlblopc1MouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(jlblopc1);

        jScrollPane5.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane5.setBorder(null);

        jlblopc3.setEditable(false);
        jlblopc3.setBackground(new java.awt.Color(255, 255, 255));
        jlblopc3.setColumns(20);
        jlblopc3.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jlblopc3.setLineWrap(true);
        jlblopc3.setRows(5);
        jlblopc3.setWrapStyleWord(true);
        jlblopc3.setBorder(null);
        jlblopc3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jlblopc3MouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(jlblopc3);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(labelnc)
                        .addGap(72, 72, 72)
                        .addComponent(labelnom)
                        .addGap(73, 73, 73)
                        .addComponent(labelap)
                        .addGap(72, 72, 72)
                        .addComponent(valor)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jbtnfinalizar)
                        .addGap(172, 172, 172))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jbtnanterior)
                        .addGap(192, 192, 192)
                        .addComponent(jbtnsiguiente)
                        .addGap(85, 85, 85))
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1026, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jlbl, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlblo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 996, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 996, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jlblopcsd, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 996, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(36, 36, 36))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(116, 116, 116)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(83, 83, 83)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jbtnanterior)
                            .addComponent(jbtnsiguiente))
                        .addGap(47, 47, 47)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(labelnc)
                            .addComponent(labelnom)
                            .addComponent(labelap)
                            .addComponent(valor)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jlbl)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(38, 38, 38)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlblo))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlblopcsd))
                        .addGap(96, 96, 96)
                        .addComponent(jbtnfinalizar)))
                .addGap(19, 19, 19))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtnsiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnsiguienteActionPerformed
        //avanza cada respuesta y suma uno a la variable i
        //respuesta();
        respalumno[i] = (i + 1) + "," + respuesta(); //este arreglo va guardando las respuestas 
        //seleccionadas por el usuario
        System.out.println(respalumno[i]);

        if (i == 13) {
            jbtnsiguiente.setEnabled(false);
            jbtnfinalizar.setEnabled(true);
        }
        if (i < 15) {
            jbtnanterior.setEnabled(true);
            i++;
            jLabel1.setText("Pregunta " + (i + 1));
            cambiop();
            apr.separar(i);
            jlblpregunta1.setText(apr.preyresp[1]);
            jlblopc1.setText(apr.preyresp[a]);
            jlblopc2.setText(apr.preyresp[b]);
            jlblopc3.setText(apr.preyresp[c]);

            buttonGroup1.clearSelection();
        }

    }//GEN-LAST:event_jbtnsiguienteActionPerformed

    private void jbtnanteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnanteriorActionPerformed
        //retrocede cada respuesta y resta uno a la variable i
        if (i < 14) {
            jbtnsiguiente.setEnabled(true);
        }
        if (i == 14) {
            jbtnfinalizar.setEnabled(true);
        } else {
            jbtnfinalizar.setEnabled(false);
        }
        if (i == 1) {
            jbtnanterior.setEnabled(false);
        }
        if (i > 0) {
            i--;
            jLabel1.setText("Pregunta " + (i + 1));
            cambiop();
            buttonGroup1.clearSelection();
            apr.separar(i);
            jlblpregunta1.setText(apr.preyresp[1]);
            jlblopc1.setText(apr.preyresp[a]);
            jlblopc2.setText(apr.preyresp[b]);
            jlblopc3.setText(apr.preyresp[c]);
        }
    }//GEN-LAST:event_jbtnanteriorActionPerformed

    private void jbtnfinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnfinalizarActionPerformed
        // TODO add your handling code here:
        respalumno[i] = (i + 1) + "," + respuesta(); //Se termina de llenar el arreglo  
        System.out.println(respalumno[i]);
        int calificacion = 0;

        for (int j = 0; j < 15; j++) {
            //comparamos el arreglo con las respuestas del usuario y las correctas y establecemis la puntuacion
            if (respalumno[j].equals(apr.calificar[j])) {
                calificacion++;
            }
        }

        clsalumnos alumnos = new clsalumnos();
        alumnos.setNcontrol(labelnc.getText());
        alumnos.setNombre(labelnom.getText());
        alumnos.setApellido(labelap.getText());
        alumnos.setUnidad(lblunidad.getText());
        alumnos.setCalificacion(calificacion + "/15");
        archivoalumnos al = new archivoalumnos();
        al.creararchivo(alumnos);

        //obtenemos  los datos de quen esta realizando el examen y lo guardamos en un registro que podra ver el
        //maestro
        JOptionPane.showMessageDialog(null, "Tu puntuacion es de: " + calificacion + "/15");
        this.dispose();
        jfrminicio inicio = new jfrminicio();
        inicio.setVisible(true);

    }//GEN-LAST:event_jbtnfinalizarActionPerformed

    private void jlblopc1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jlblopc1MouseClicked
        // TODO add your handling code here:
       jlbl.setSelected(true);
    }//GEN-LAST:event_jlblopc1MouseClicked

    private void jlblopc2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jlblopc2MouseClicked
        // TODO add your handling code here:
        jlblo.setSelected(true);
    }//GEN-LAST:event_jlblopc2MouseClicked

    private void jlblopc3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jlblopc3MouseClicked
        // TODO add your handling code here:
        jlblopcsd.setSelected(true);
    }//GEN-LAST:event_jlblopc3MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(jfrmexamen.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(jfrmexamen.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(jfrmexamen.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(jfrmexamen.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new jfrmexamen().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JButton jbtnanterior;
    private javax.swing.JButton jbtnfinalizar;
    private javax.swing.JButton jbtnsiguiente;
    private javax.swing.JRadioButton jlbl;
    private javax.swing.JRadioButton jlblo;
    private javax.swing.JTextArea jlblopc1;
    private javax.swing.JTextArea jlblopc2;
    private javax.swing.JTextArea jlblopc3;
    private javax.swing.JRadioButton jlblopcsd;
    private javax.swing.JTextArea jlblpregunta1;
    public javax.swing.JLabel labelap;
    public javax.swing.JLabel labelnc;
    public javax.swing.JLabel labelnom;
    public javax.swing.JLabel lblunidad;
    public javax.swing.JLabel valor;
    // End of variables declaration//GEN-END:variables

    private String respuesta() {//obtiene las respuesta seleccionada por el usuario y las asigna a una variable
        String resp = null;
        if (jlbl.isSelected()) {
            resp = jlblopc1.getText();
        } else if (jlblo.isSelected()) {
            resp = jlblopc2.getText();
        } else if (jlblopcsd.isSelected()) {
            resp = jlblopc3.getText();
        }
        return resp;
    }

    private void cambiop() {//crea un valor aleatorio que cambia el orden de las respuestas mostradas
        double var;
        var = Math.random() * 100;
        if (var >= 0 && var <= 33) {
            a = 3;
            b = 4;
            c = 2;

        } else if (var > 34 && var <= 66) {
            a = 4;
            b = 2;
            c = 3;
        } else {
            a = 2;
            b = 3;
            c = 4;
        }
//        System.out.println(a+""+b+""+c);
    }

}
