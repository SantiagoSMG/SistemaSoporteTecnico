package com.mycompany.soportetecnico;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

public class sisSoporteTecnicoJF extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(sisSoporteTecnicoJF.class.getName());
    
    // Archivo donde se almanecan solicitudes registradas
    private final File archivo = new File("solicitudes.txt");
    private boolean consultaEnProceso = false;
    
    public sisSoporteTecnicoJF() {
        initComponents();
        
        try {
            actualizarContador(contarSolicitudesValidas());
        } catch (java.io.IOException e) {
            lblCantidadRegistros.setText("Total de registros: 0");
        }
    }
    
    private void actualizarContador(int total) {
            lblCantidadRegistros.setText("Total de registros: " + total);
    }
    
    private int contarSolicitudesValidas() throws java.io.IOException {
        int total = 0;

        if (!archivo.exists()) {
            return total;
        }

        try (java.io.BufferedReader lector =
                new java.io.BufferedReader(
                new java.io.FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split("\\|", -1);

                if (datos.length == 8) {
                    total++;
                }
            }
        }

        return total;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel20 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtMatricula = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        cmbCategoria = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        btnRegistrarSolicitud = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        cmbPrioridad = new javax.swing.JComboBox<>();
        jPanel6 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        txtBuscarFolio = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        btnMostrar = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel21 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblResultados = new javax.swing.JTable();
        jLabel23 = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox<>();
        btnCambiarEstado = new javax.swing.JButton();
        lblEstadoSistema = new javax.swing.JLabel();
        lblCantidadRegistros = new javax.swing.JLabel();

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Buscar por folio");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        jPanel2.setBackground(new java.awt.Color(0, 0, 102));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Sistema de Soporte Técnico");

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/headphone.png"))); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Gestión y seguimiento de solicitudes");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel1))
                .addContainerGap(674, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(51, 51, 51));
        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.gray, java.awt.Color.gray));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Registrar solicitud");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Nombre del solicitante");

        txtMatricula.setBackground(new java.awt.Color(0, 0, 0));
        txtMatricula.setForeground(new java.awt.Color(255, 255, 255));
        txtMatricula.setText("6 dígitos");
        txtMatricula.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.black));
        txtMatricula.addActionListener(this::txtMatriculaActionPerformed);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Matrícula / Empleado");

        txtNombre.setBackground(new java.awt.Color(0, 0, 0));
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setText("Nombre completo");
        txtNombre.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.black));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Correo electrónico");

        txtCorreo.setBackground(new java.awt.Color(0, 0, 0));
        txtCorreo.setForeground(new java.awt.Color(255, 255, 255));
        txtCorreo.setText("correo@ejemplo.com");
        txtCorreo.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.black));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Categoría");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Prioridad");

        cmbCategoria.setBackground(new java.awt.Color(0, 0, 0));
        cmbCategoria.setForeground(new java.awt.Color(255, 255, 255));
        cmbCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hardware", "Software", "Redes e Internet", "Impresoras y escáneres", "Sistema operativo", "Instalación de programas", "Actualización de software", "Virus y malware", "Seguridad informática", "Correo electrónico", "Cuentas y contraseñas", "Periféricos", "Recuperación de archivos", "Configuración de equipos", "Acceso a sistemas", "Otros" }));
        cmbCategoria.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.black));
        cmbCategoria.addActionListener(this::cmbCategoriaActionPerformed);

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Descripción del problema");

        txtDescripcion.setBackground(new java.awt.Color(0, 0, 0));
        txtDescripcion.setForeground(new java.awt.Color(255, 255, 255));
        txtDescripcion.setText("Describe el problema...");
        txtDescripcion.setToolTipText("");
        txtDescripcion.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.black));
        txtDescripcion.addActionListener(this::txtDescripcionActionPerformed);

        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("De 10 a 200 caracteres");

        btnRegistrarSolicitud.setBackground(new java.awt.Color(51, 51, 255));
        btnRegistrarSolicitud.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRegistrarSolicitud.setForeground(new java.awt.Color(255, 255, 255));
        btnRegistrarSolicitud.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/plus (1).png"))); // NOI18N
        btnRegistrarSolicitud.setText("Registrar solicitud");
        btnRegistrarSolicitud.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnRegistrarSolicitud.addActionListener(this::btnRegistrarSolicitudActionPerformed);

        btnLimpiar.setBackground(new java.awt.Color(51, 51, 51));
        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.gray, java.awt.Color.gray));
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        cmbPrioridad.setBackground(new java.awt.Color(0, 0, 0));
        cmbPrioridad.setForeground(new java.awt.Color(255, 255, 255));
        cmbPrioridad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Baja", "Media", "Alta" }));
        cmbPrioridad.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.black));
        cmbPrioridad.addActionListener(this::cmbPrioridadActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDescripcion, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtMatricula)
                    .addComponent(txtNombre)
                    .addComponent(txtCorreo)
                    .addComponent(cmbCategoria, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbPrioridad, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13)
                            .addComponent(jLabel14)
                            .addComponent(jLabel15)
                            .addComponent(jLabel16))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(btnRegistrarSolicitud, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, 181, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrarSolicitud, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(51, 51, 51));
        jPanel6.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.gray, java.awt.Color.gray));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Consultar solicitudes");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Buscar por folio");

        txtBuscarFolio.setBackground(new java.awt.Color(0, 0, 0));
        txtBuscarFolio.setForeground(new java.awt.Color(255, 255, 255));
        txtBuscarFolio.setText("Ej. ST001");
        txtBuscarFolio.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.black));

        btnBuscar.setBackground(new java.awt.Color(51, 51, 255));
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscar.setText("Buscar");
        btnBuscar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnMostrar.setBackground(new java.awt.Color(51, 51, 51));
        btnMostrar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnMostrar.setForeground(new java.awt.Color(255, 255, 255));
        btnMostrar.setText("Mostrar todas");
        btnMostrar.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.gray, java.awt.Color.gray));
        btnMostrar.addActionListener(this::btnMostrarActionPerformed);

        jSeparator1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Resultados");

        tblResultados.setBackground(new java.awt.Color(0, 0, 0));
        tblResultados.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.black));
        tblResultados.setForeground(new java.awt.Color(255, 255, 255));
        tblResultados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Folio", "Solicitante", "Matrícula", "Correo", "Categoría", "Prioridad", "Descripción", "Estado"
            }
        ));
        tblResultados.setToolTipText("");
        tblResultados.setRowHeight(60);
        jScrollPane1.setViewportView(tblResultados);
        if (tblResultados.getColumnModel().getColumnCount() > 0) {
            tblResultados.getColumnModel().getColumn(0).setMaxWidth(50);
            tblResultados.getColumnModel().getColumn(1).setPreferredWidth(90);
            tblResultados.getColumnModel().getColumn(2).setPreferredWidth(65);
            tblResultados.getColumnModel().getColumn(3).setPreferredWidth(150);
            tblResultados.getColumnModel().getColumn(4).setPreferredWidth(120);
            tblResultados.getColumnModel().getColumn(5).setPreferredWidth(65);
            tblResultados.getColumnModel().getColumn(6).setPreferredWidth(300);
            tblResultados.getColumnModel().getColumn(7).setMaxWidth(70);
        }

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Cambiar estado");

        cmbEstado.setBackground(new java.awt.Color(0, 0, 0));
        cmbEstado.setForeground(new java.awt.Color(255, 255, 255));
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pendiente", "En Proceso", "Resuelto" }));
        cmbEstado.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.black, java.awt.Color.black));
        cmbEstado.addActionListener(this::cmbEstadoActionPerformed);

        btnCambiarEstado.setBackground(new java.awt.Color(0, 102, 102));
        btnCambiarEstado.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCambiarEstado.setForeground(new java.awt.Color(255, 255, 255));
        btnCambiarEstado.setText("Cambiar estado");
        btnCambiarEstado.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnCambiarEstado.addActionListener(this::btnCambiarEstadoActionPerformed);

        lblEstadoSistema.setBackground(new java.awt.Color(0, 0, 0));
        lblEstadoSistema.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEstadoSistema.setForeground(new java.awt.Color(255, 255, 255));
        lblEstadoSistema.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/check.png"))); // NOI18N
        lblEstadoSistema.setText("Estado del sistema: ");
        lblEstadoSistema.setToolTipText("");
        lblEstadoSistema.setOpaque(true);

        lblCantidadRegistros.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCantidadRegistros.setForeground(new java.awt.Color(255, 255, 255));
        lblCantidadRegistros.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCantidadRegistros.setText("Número de Registros: ");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblEstadoSistema, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtBuscarFolio)
                    .addComponent(btnMostrar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSeparator1)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 634, Short.MAX_VALUE)
                    .addComponent(cmbEstado, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel17)
                            .addComponent(jLabel19)
                            .addComponent(jLabel21)
                            .addComponent(jLabel23))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(btnCambiarEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblCantidadRegistros, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBuscarFolio, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnMostrar, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel21)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel23)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCambiarEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCantidadRegistros))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblEstadoSistema, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        cmbEstado.getAccessibleContext().setAccessibleName("");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEstadoActionPerformed

    }//GEN-LAST:event_cmbEstadoActionPerformed

    private void cmbCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCategoriaActionPerformed

    }//GEN-LAST:event_cmbCategoriaActionPerformed

    private void cmbPrioridadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPrioridadActionPerformed

    }//GEN-LAST:event_cmbPrioridadActionPerformed

    private void txtDescripcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDescripcionActionPerformed

    }//GEN-LAST:event_txtDescripcionActionPerformed

    private void btnRegistrarSolicitudActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarSolicitudActionPerformed
        registrarSolicitud();
    }//GEN-LAST:event_btnRegistrarSolicitudActionPerformed

    private void btnMostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarActionPerformed
        mostrar();
    }//GEN-LAST:event_btnMostrarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        buscar();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar(); 
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCambiarEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarEstadoActionPerformed
        cambiarEstado();
    }//GEN-LAST:event_btnCambiarEstadoActionPerformed

    private void txtMatriculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMatriculaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMatriculaActionPerformed
    private void registrarSolicitud(){
        String nombre = txtNombre.getText().trim();
        String matricula = txtMatricula.getText().trim();
        String correo = txtCorreo.getText().trim();
        String categoria = cmbCategoria.getSelectedItem().toString();
        String prioridad = cmbPrioridad.getSelectedItem().toString();
        String descripcion = txtDescripcion.getText().trim();
        
        if(nombre.isEmpty() || matricula.isEmpty() 
           || correo.isEmpty() || descripcion.isEmpty()){
            JOptionPane.showMessageDialog
            (this, "Debes llenar todos los campos", 
                    "Campos vacíos",JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
            JOptionPane.showMessageDialog(this, 
                "El nombre solo debe contener letras y espacios.", 
                "Error de validación", JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return;
        }
        
        try {
            if (matriculaExiste(matricula)) {
                JOptionPane.showMessageDialog(this,
                    "Esta matrícula ya tiene una solicitud registrada.",
                    "Matrícula duplicada",
                    JOptionPane.WARNING_MESSAGE);

                txtMatricula.requestFocus();
                return;
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                "Error al verificar la matrícula: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!matricula.matches("^\\d{6}$")) {
            JOptionPane.showMessageDialog(this, 
                "La matrícula debe contener exactamente 6 dígitos numéricos.", 
                "Error de validación", JOptionPane.ERROR_MESSAGE);
            txtMatricula.requestFocus();
            return;
        }
        
        if (!correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            JOptionPane.showMessageDialog(this, 
                "Ingresa un correo electrónico válido.", 
                "Error de validación", JOptionPane.ERROR_MESSAGE);
            txtCorreo.requestFocus();
            return;
        }
        
        if (descripcion.length() < 10 || descripcion.length() > 200) {
            JOptionPane.showMessageDialog(this,
                "La descripción debe tener entre 10 y 200 caracteres.",
                "Error de validación",JOptionPane.ERROR_MESSAGE);

            txtDescripcion.requestFocus();
            return;
        }
        
        if (descripcion.contains("|")) {
            JOptionPane.showMessageDialog(this,
                "La descripción no puede contener el símbolo |.",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE);

            txtDescripcion.requestFocus();
            return;
        }
        
        int numero = 1;

        try {
            if (archivo.exists()) {
                try (BufferedReader lector =
                        new BufferedReader(new FileReader(archivo))) {

                    String linea;

                    while ((linea = lector.readLine()) != null) {
                        if (linea.trim().isEmpty()) {
                            continue;
                        }

                        String[] datos = linea.split("\\|", -1);

                        if (datos.length >= 1
                                && datos[0].matches("^ST\\d+$")) {
                            int actual = Integer.parseInt(
                                    datos[0].substring(2));

                            if (actual >= numero) {
                                numero = actual + 1;
                            }
                        }
                    }
                }
            }

        } catch (IOException | NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                "Error al generar el folio: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        String folio = String.format("ST%03d", numero);
        String estado = "Pendiente";
        
        try {
            boolean folioExiste = false;

            if (archivo.exists()) {
                try (BufferedReader lector =
                    new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                if (linea.startsWith(folio + "|")) {
                    folioExiste = true;
                    break;
                    }
                }
            }
        }

        if (folioExiste) {
            JOptionPane.showMessageDialog(this,
                    "El folio ya existe. Intenta registrar nuevamente.");
            return;
        }

        java.io.BufferedWriter escritor =
                new java.io.BufferedWriter(
                new java.io.FileWriter(archivo, true));

        escritor.write(folio + "|" + nombre + "|" + matricula
            + "|" + correo + "|" + categoria + "|" + prioridad + "|" 
                + descripcion + "|" + estado);

        escritor.newLine();
        escritor.close();

        JOptionPane.showMessageDialog(this, "Solicitud registrada correctamente.\n"
                + "Folio generado: " + folio,"Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE);
        
        actualizarContador(contarSolicitudesValidas());

        } catch (java.io.IOException e) {

            JOptionPane.showMessageDialog(this,
                    "Error al guardar la solicitud: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void mostrar(){

        if (consultaEnProceso) {
            return;
        }

        DefaultTableModel modelo =
            (DefaultTableModel) tblResultados.getModel();

        modelo.setRowCount(0);

        if (!archivo.exists()) {
            JOptionPane.showMessageDialog(this,
                "No existe el archivo solicitudes.txt");
            actualizarContador(0);
            return;
        }

        consultaEnProceso = true;
        btnMostrar.setEnabled(false);
        btnBuscar.setEnabled(false);
        btnCambiarEstado.setEnabled(false);

        lblEstadoSistema.setText("Estado del sistema: Cargando registros...");

            SwingWorker<ResultadoLectura, Void> trabajador =
                new SwingWorker<ResultadoLectura, Void>() {

                @Override
                protected ResultadoLectura doInBackground() throws Exception {

                    ResultadoLectura resultado = new ResultadoLectura();

                    try (BufferedReader lector =
                            new BufferedReader(new FileReader(archivo))) {

                        String linea;

                        while ((linea = lector.readLine()) != null) {

                            if (linea.trim().isEmpty()) {
                                continue;
                            }

                            String[] datos = linea.split("\\|", -1);

                            if (datos.length == 8) {
                                resultado.registros.add(datos);
                            } else {
                                resultado.registrosInvalidos++;
                            }
                        }
                    }

                    return resultado;
                }

                @Override
                protected void done() {

                    try {

                        ResultadoLectura resultado = get();

                        for (String[] datos : resultado.registros) {
                            modelo.addRow(datos);
                        }

                        actualizarContador(resultado.registros.size());

                        lblEstadoSistema.setText(
                            "Estado del sistema: Consulta completada");

                        String mensaje = "Se encontraron "
                                + resultado.registros.size()
                                + " registros válidos.";

                        if (resultado.registrosInvalidos > 0) {
                            mensaje += "\nSe detectaron "
                                    + resultado.registrosInvalidos
                                    + " registros incompletos.";
                        }

                        JOptionPane.showMessageDialog(
                            sisSoporteTecnicoJF.this,
                            mensaje,
                            "Consulta completada",
                            JOptionPane.INFORMATION_MESSAGE);

                    } catch (Exception e) {

                        lblEstadoSistema.setText(
                            "Estado del sistema: Error de lectura");

                        JOptionPane.showMessageDialog(
                            sisSoporteTecnicoJF.this,
                            "Error al leer los registros: " + e.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);

                    } finally {

                        consultaEnProceso = false;
                        btnMostrar.setEnabled(true);
                        btnBuscar.setEnabled(true);
                        btnCambiarEstado.setEnabled(true);
                    }
                }
            };

            trabajador.execute();
        }
    
    private void buscar(){
        if (consultaEnProceso) {
            return;
        }

        String folioBuscar = txtBuscarFolio.getText().trim();

        if (folioBuscar.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Ingresa un folio para realizar la búsqueda.");

            return;
        }

        DefaultTableModel modelo =
            (DefaultTableModel) tblResultados.getModel();

        modelo.setRowCount(0);

        if (!archivo.exists()) {

            JOptionPane.showMessageDialog(this,
                "No existe el archivo solicitudes.txt.");

            actualizarContador(0);
            return;
        }

        consultaEnProceso = true;
        btnMostrar.setEnabled(false);
        btnBuscar.setEnabled(false);
        btnCambiarEstado.setEnabled(false);

        lblEstadoSistema.setText("Estado del sistema: Buscando...");

        SwingWorker<String[], Void> trabajador =
            new SwingWorker<String[], Void>() {

            @Override
            protected String[] doInBackground() throws Exception {

                // La búsqueda se realiza fuera del hilo de Swing.
                try (BufferedReader lector =
                        new BufferedReader(new FileReader(archivo))) {

                    String linea;

                    while ((linea = lector.readLine()) != null) {

                        if (linea.trim().isEmpty()) {
                            continue;
                        }

                        String[] datos = linea.split("\\|", -1);

                        if (datos.length != 8) {
                            continue;
                        }

                        if (datos[0].trim().equalsIgnoreCase(
                                folioBuscar)) {

                            return datos;
                        }
                    }
                }

                return null;
            }

            @Override
            protected void done() {

                try {

                    String[] datos = get();

                    if (datos != null) {

                        modelo.addRow(datos);

                        lblEstadoSistema.setText(
                            "Estado del sistema: Solicitud encontrada");

                        JOptionPane.showMessageDialog(
                            sisSoporteTecnicoJF.this,
                            "Solicitud encontrada correctamente.",
                            "Búsqueda completada",
                            JOptionPane.INFORMATION_MESSAGE);

                    } else {

                        lblEstadoSistema.setText(
                            "Estado del sistema: Solicitud no encontrada");

                        JOptionPane.showMessageDialog(
                            sisSoporteTecnicoJF.this,
                            "No se encontró ninguna solicitud con el folio: "
                            + folioBuscar,
                            "Solicitud no encontrada",
                            JOptionPane.WARNING_MESSAGE);
                    }

                } catch (Exception e) {

                    lblEstadoSistema.setText(
                        "Estado del sistema: Error de lectura");

                    JOptionPane.showMessageDialog(
                        sisSoporteTecnicoJF.this,
                        "Error al leer el archivo: "
                        + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

                } finally {

                    consultaEnProceso = false;
                    btnMostrar.setEnabled(true);
                    btnBuscar.setEnabled(true);
                    btnCambiarEstado.setEnabled(true);
                }
            }
        };

        trabajador.execute();
    }
    
    private void limpiar(){
        txtNombre.setText("Nombre completo");
        txtMatricula.setText("6 dígitos");
        txtCorreo.setText("correo@ejemplo.com");
        txtDescripcion.setText("Describe el problema...");
        txtBuscarFolio.setText("Ej. ST001");

        cmbCategoria.setSelectedIndex(0);
        cmbPrioridad.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);

        ((DefaultTableModel) tblResultados.getModel()).setRowCount(0);

        lblEstadoSistema.setText("Estado del sistema: ");  
    }
    
    private void cambiarEstado(){
        String folio = txtBuscarFolio.getText().trim();
        if (folio.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe el folio de la solicitud.");
            return;
        }
        String nuevoEstado = cmbEstado.getSelectedItem().toString();

        try {
            String[] reg = buscarRegistro(folio);
            if (reg == null) {
                JOptionPane.showMessageDialog(this,
                        "No existe una solicitud con el folio: " + folio,
                        "Solicitud no encontrada", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (reg[7].equals(nuevoEstado)) {
                JOptionPane.showMessageDialog(this,
                        "La solicitud " + reg[0] + " ya está en estado: " + nuevoEstado);
                return;
            }

            int op = JOptionPane.showConfirmDialog(this,
                    "Folio: " + reg[0] + "\nEstado actual: " + reg[7]
                    + "\nNuevo estado: " + nuevoEstado + "\n\n¿Confirmas el cambio?",
                    "Confirmar cambio", JOptionPane.YES_NO_OPTION);
            if (op != JOptionPane.YES_OPTION) 
                return;

            actualizarEstadoEnArchivo(reg[0], nuevoEstado);
            actualizarFilaEnTabla(reg[0], nuevoEstado);
            
            String estado = cmbEstado.getSelectedItem().toString();
            
            if (estado.equals("Pendiente")){
                lblEstadoSistema.setText("Estado del sistema: Operación sin atender");
            } else if (estado.equals("En Proceso")){
                lblEstadoSistema.setText("Estado del sistema: Operación en proceso");
            } else if (estado.equals("Resuelto")){
                lblEstadoSistema.setText("Estado del sistema: Operación completada");
            }

            JOptionPane.showMessageDialog(this,
                    "La solicitud " + reg[0] + " ahora está en estado: " + nuevoEstado,
                    "Estado actualizado", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al leer o escribir el archivo: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean matriculaExiste(String matricula)
            throws IOException {

        if (!archivo.exists()) {
            return false;
        }

        try (BufferedReader lector =
                new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split("\\|", -1);

                if (datos.length >= 3
                        && datos[2].trim().equals(matricula)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private void actualizarEstadoEnArchivo(String folio, String nuevoEstado) throws IOException {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                String[] c = linea.split("\\|", -1);
                if (c.length >= 8 && c[0].trim().equalsIgnoreCase(folio)) {
                    linea = String.join("|", c[0], c[1], c[2], c[3], c[4], c[5], c[6], nuevoEstado);
                }
                lineas.add(linea); 
            }
        }
        File temporal = new File(archivo.getPath() + ".tmp");
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(temporal))) {
            for (String l : lineas) {
                escritor.write(l);
                escritor.newLine();
            }
        }
        Files.move(temporal.toPath(), archivo.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }
    
    private String[] buscarRegistro(String folio) throws IOException {
        if (!archivo.exists()) return null;
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] c = linea.split("\\|", -1);
                if (c.length != 8) continue; 
                if (c[0].trim().equalsIgnoreCase(folio)) {
                    String[] reg = java.util.Arrays.copyOf(c, 8);
                    if (reg[7] == null || reg[7].trim().isEmpty()) reg[7] = "Pendiente";
                    return reg;
                }
            }
        }
        return null;
    }
    
    private void actualizarFilaEnTabla(String folio, String nuevoEstado) {
        DefaultTableModel modelo = (DefaultTableModel) tblResultados.getModel();
        for (int i = 0; i < modelo.getRowCount(); i++) {
            Object valor = modelo.getValueAt(i, 0);
            if (valor != null && valor.toString().equalsIgnoreCase(folio)) {
                modelo.setValueAt(nuevoEstado, i, 7);
            }
        }
    }
    
    private static class ResultadoLectura {
        List<String[]> registros = new ArrayList<>();
        int registrosInvalidos = 0;
    }
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new sisSoporteTecnicoJF().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCambiarEstado;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnMostrar;
    private javax.swing.JButton btnRegistrarSolicitud;
    private javax.swing.JComboBox<String> cmbCategoria;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JComboBox<String> cmbPrioridad;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblCantidadRegistros;
    private javax.swing.JLabel lblEstadoSistema;
    private javax.swing.JTable tblResultados;
    private javax.swing.JTextField txtBuscarFolio;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtMatricula;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}