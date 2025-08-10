package banco;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Date;
import java.util.Scanner;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;


public class Home extends javax.swing.JFrame {
    
    private String usuario;

   
    public Home() {
        initComponents();
        this.setLocationRelativeTo(null);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnIngresarCuenta = new javax.swing.JButton();
        txtFecha = new javax.swing.JLabel();
        txtNombreUsuario = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaDeCuentas = new javax.swing.JTable();
        btnSalir = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        txtAviso = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaDeTarjetas = new javax.swing.JTable();
        btnPagoTarjeta = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel1.setText("Última sesión:");

        jLabel2.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel2.setText("Usuario:");

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel3.setText("Cuenta/s:");

        btnIngresarCuenta.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnIngresarCuenta.setText("Ingresar a la cuenta");
        btnIngresarCuenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarCuentaActionPerformed(evt);
            }
        });

        txtFecha.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        txtFecha.setEnabled(false);

        txtNombreUsuario.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N

        tablaDeCuentas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Número", "Saldo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tablaDeCuentas);
        if (tablaDeCuentas.getColumnModel().getColumnCount() > 0) {
            tablaDeCuentas.getColumnModel().getColumn(1).setResizable(false);
        }

        btnSalir.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        btnRegresar.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel7.setText("Tarjeta/s");

        tablaDeTarjetas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Número", "Saldo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tablaDeTarjetas);
        if (tablaDeTarjetas.getColumnModel().getColumnCount() > 0) {
            tablaDeTarjetas.getColumnModel().getColumn(1).setResizable(false);
        }

        btnPagoTarjeta.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        btnPagoTarjeta.setText("Pagar tarjeta");
        btnPagoTarjeta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPagoTarjetaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtAviso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel3))
                        .addGap(333, 333, 333))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnIngresarCuenta)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtFecha, javax.swing.GroupLayout.DEFAULT_SIZE, 236, Short.MAX_VALUE)
                                    .addComponent(txtNombreUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnPagoTarjeta, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnRegresar)
                                .addGap(18, 18, 18)
                                .addComponent(btnSalir)))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombreUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(42, 42, 42)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnIngresarCuenta)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(46, 46, 46))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnPagoTarjeta)
                        .addComponent(btnRegresar)
                        .addComponent(btnSalir)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtAviso, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnIngresarCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarCuentaActionPerformed
        
        int cuenta_seleccionada = tablaDeCuentas.getSelectedRow();//getSelectedRow() , este nos regresará el índice de la fila seleccionada
        if (cuenta_seleccionada != -1){
            String num_cuenta = tablaDeCuentas.getValueAt(cuenta_seleccionada, 0).toString();
            //puede obtener el valor de cualquier celda a través del método getValueAt 
            //este método le pedirá de argumento las cordenadas de la celda de la que desea obtener el valor y le regresara un Objec
            String saldo = tablaDeCuentas.getValueAt(cuenta_seleccionada, 1).toString();
            OpcTransferencias transferencias = new OpcTransferencias();
            transferencias.recibir_cuenta(this.usuario, num_cuenta, saldo);
            transferencias.imprimir_cuenta();
            transferencias.setVisible(true);
            dispose();
        } else {
            txtAviso.setText("Seleccione una cuenta");
        }
    }//GEN-LAST:event_btnIngresarCuentaActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        // TODO add your handling code here:
        Login principal = new Login();
        principal.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnPagoTarjetaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagoTarjetaActionPerformed
        // TODO add your handling code here:
        int cuenta_seleccionada = tablaDeTarjetas.getSelectedRow();
        if (cuenta_seleccionada != -1){
            String tarjeta = tablaDeTarjetas.getValueAt(cuenta_seleccionada, 0).toString();
            String saldo_tarjeta = tablaDeTarjetas.getValueAt(cuenta_seleccionada, 1).toString();
            TransferenciaCR transferencia = new TransferenciaCR();
            transferencia.recibir_cuenta(this.usuario, tarjeta, saldo_tarjeta);
            transferencia.mostrar_cuentas();
            transferencia.setVisible(true);
            dispose();
        } else {
            txtAviso.setText("Seleccione una tarjeta");
        }
    }//GEN-LAST:event_btnPagoTarjetaActionPerformed

    
    public void recibir_usuario(String usuario_recibido){
        this.usuario = usuario_recibido;
    }
    
    public void mostrar_usuario(String usuario_recibido){
        Date date = new Date();
        txtFecha.setText(date.toString());
        txtNombreUsuario.setText(usuario_recibido);
    }
    
    public void mostrar_cuentas(){
        try {
            //los datos en si no se almacenan en el objeto JTable sino en el TableModel del JTable
            DefaultTableModel model = (DefaultTableModel) tablaDeCuentas.getModel();
            //Se usa DefaultTableModel debido a que TableModel no es una clase en si sino una interfaz por lo que no puede instanciarla
            File datos = new File("cuentas.txt");
            //La clase File se usa para obtener información sobre archivos y directorios.
            Scanner myReader = new Scanner(datos);
            // permitirán leer datos de cualquier tipo (String, enteros, reales, etc) con diversas posibilidades de separadores.
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();//comprueba si hay otra línea de texto disponible
                String [] columnas = data.split(",");
                //El método split() divide un objeto de tipo String en un array (vector) de cadenas mediante la separación de la cadena en subcadenas.
                if (this.usuario.equals(columnas[0])){
                    String [] aux = {columnas[1], columnas[2]};
                    model.addRow(aux);
                }
                
            }
            myReader.close();
            tablaDeCuentas.setModel(model);
            
        } catch (FileNotFoundException e) {
            System.out.println("Error encontrado");
        } 
    }

    public Home(JButton btnIngresarCuenta) {
        this.btnIngresarCuenta = btnIngresarCuenta;
    }
    
    public void mostrar_tarjetas(){
        try {
            DefaultTableModel model = (DefaultTableModel) tablaDeTarjetas.getModel();
            
            File datos = new File("tarjetas.txt");
            Scanner myReader = new Scanner(datos);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                String []  columnas = data.split(",");
                if (this.usuario.equals(columnas[0])){
                    String [] aux = {columnas[1], columnas[2]};
                    model.addRow(aux);
                }
                
            }
            myReader.close();
            tablaDeTarjetas.setModel(model);
            
        } catch (FileNotFoundException e) {
            System.out.println("Error encontrado");
        } 
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresarCuenta;
    private javax.swing.JButton btnPagoTarjeta;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tablaDeCuentas;
    private javax.swing.JTable tablaDeTarjetas;
    private javax.swing.JLabel txtAviso;
    private javax.swing.JLabel txtFecha;
    private javax.swing.JLabel txtNombreUsuario;
    // End of variables declaration//GEN-END:variables
}
