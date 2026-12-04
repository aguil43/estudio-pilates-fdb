/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Formularios;

import Clases.DatosAleatorios;
import Manager.Connector;
import Manager.CreateDB;
import Manager.DeleteDB;
import Manager.ReadDB;
import Manager.UpdateDB;
import Tables.OtherTable;
import Tables.StrongTable;
import Utils.Opcion;
import com.formdev.flatlaf.FlatLightLaf;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Herencia de la entidad Persona
 *
 * @author orteg
 */
public class FormPersona_Instructor extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormPersona_Instructor.class.getName());

    private Random azar = new Random();
    private DatosAleatorios datos = new DatosAleatorios();
    private Connector con = new Connector();
    private int modoCert = 0; // 0 = CRUD normal, 1 = Asignar certificacion, 2 = Quitar certificacion
    /**
     * Creates new form FormPersona_Instructor
     */
    public FormPersona_Instructor() {
        initComponents();
        this.jComboBox_Id.addItemListener(this::jComboBox_IdItemStateChanged);
        
        javax.swing.JMenuItem jMenuItemAsignarCert = new javax.swing.JMenuItem();
        jMenuItemAsignarCert.setBackground(new java.awt.Color(204, 163, 191));
        jMenuItemAsignarCert.setFont(new java.awt.Font("Pristina", 1, 18));
        jMenuItemAsignarCert.setForeground(new java.awt.Color(255, 255, 255));
        jMenuItemAsignarCert.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/3.png")));
        jMenuItemAsignarCert.setText("Asignar certificación");
        jMenuItemAsignarCert.setOpaque(true);
        jMenuItemAsignarCert.addActionListener(this::jMenuItemAsignarCertActionPerformed);
        jMenuMetodos.add(jMenuItemAsignarCert);
        
        javax.swing.JMenuItem jMenuItemQuitarCert = new javax.swing.JMenuItem();
        jMenuItemQuitarCert.setBackground(new java.awt.Color(204, 163, 191));
        jMenuItemQuitarCert.setFont(new java.awt.Font("Pristina", 1, 18));
        jMenuItemQuitarCert.setForeground(new java.awt.Color(255, 255, 255));
        jMenuItemQuitarCert.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/6.png")));
        jMenuItemQuitarCert.setText("Quitar certificación");
        jMenuItemQuitarCert.setOpaque(true);
        jMenuItemQuitarCert.addActionListener(this::jMenuItemQuitarCertActionPerformed);
        jMenuMetodos.add(jMenuItemQuitarCert);

        //DATOS PERSONALES
        this.jTextField_Id.putClientProperty("JTextField.placeholderText", "Ej:   #####");
        this.jTextField_Nombre1.putClientProperty("JTextField.placeholderText", "Ej:   Sofia");
        this.jTextField_Nombre2.putClientProperty("JTextField.placeholderText", "Ej:   Valentina");
        this.jTextField_ApPat.putClientProperty("JTextField.placeholderText", "Ej:   Mendoza");
        this.jTextField_ApMat.putClientProperty("JTextField.placeholderText", "Ej:   Ríos");
        this.jTextField_FechaNac.putClientProperty("JTextField.placeholderText", "Ej:   AAAA-MM-DD");
        
        //DATOS ADICIONALES
        this.jTextField_FechaContrato.putClientProperty("JTextField.placeholderText", "Ej:   AAAA-MM-DD");
        this.jTextField_Telefono.putClientProperty("JTextField.placeholderText", "Ej:   +52 871 123 4567");
        this.jTextField_Correo.putClientProperty("JTextField.placeholderText", "Ej:   riosvale@gmail.com");
        this.jTextField_Horario.putClientProperty("JTextField.placeholderText", "Ej:   ##:##-##:##");
        this.jTextField_Validez.putClientProperty("JTextField.placeholderText", "Ej:   ## (años)");
        this.jTextField_FechaCertificacion.putClientProperty("JTextField.placeholderText", "Ej:   AAAA-MM-DD");
        
        jPanelDatosPersonales.addMouseListener(new java.awt.event.MouseAdapter() {});
        jPanelDatosPersonales.setVisible(false);
        jPanelDatosAdicionales.addMouseListener(new java.awt.event.MouseAdapter() {});
        jPanelDatosAdicionales.setVisible(false);
        
        java.awt.Font fuenteMenu = new java.awt.Font("Rockwell Condensed", java.awt.Font.BOLD | java.awt.Font.ITALIC, 24);
        for (javax.swing.JMenu m : new javax.swing.JMenu[]{jMenuInicio, jMenuMetodos}) {
            m.setFont(fuenteMenu);
            m.setForeground(java.awt.Color.WHITE);
        }
        
        this.jComboBox_Id.setSelectedIndex(-1);
        jComboBox_IdSpervisor.setSelectedIndex(-1);
        jComboBox_IdCertificado.setSelectedIndex(-1);
        this.pack();
        this.setLocationRelativeTo(null);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel_Logo = new javax.swing.JLabel();
        jLabel_Titulo = new javax.swing.JLabel();
        jButtonSiguiente = new javax.swing.JButton();
        jLayeredPaneDatos = new javax.swing.JLayeredPane();
        jPanelDatosPersonales = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel_Id = new javax.swing.JLabel();
        jTextField_Id = new javax.swing.JTextField();
        jComboBox_Id = new javax.swing.JComboBox<>();
        jLabel_Nombre1 = new javax.swing.JLabel();
        jTextField_Nombre1 = new javax.swing.JTextField();
        jLabel_Nombre2 = new javax.swing.JLabel();
        jTextField_Nombre2 = new javax.swing.JTextField();
        jLabel_ApPat = new javax.swing.JLabel();
        jTextField_ApPat = new javax.swing.JTextField();
        jLabel_ApMat = new javax.swing.JLabel();
        jTextField_ApMat = new javax.swing.JTextField();
        jLabel_FechaNac = new javax.swing.JLabel();
        jTextField_FechaNac = new javax.swing.JTextField();
        jButton_Siguiente = new javax.swing.JButton();
        jButton_Aleatorios1 = new javax.swing.JButton();
        jPanelDatosAdicionales = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel_FechaContrato = new javax.swing.JLabel();
        jTextField_FechaContrato = new javax.swing.JTextField();
        jLabel_IdSup = new javax.swing.JLabel();
        jComboBox_IdSpervisor = new javax.swing.JComboBox<>();
        jLabel_Telefono = new javax.swing.JLabel();
        jTextField_Telefono = new javax.swing.JTextField();
        jLabel_Correo = new javax.swing.JLabel();
        jTextField_Correo = new javax.swing.JTextField();
        jLabel_Horario = new javax.swing.JLabel();
        jTextField_Horario = new javax.swing.JTextField();
        jLabel_IdCertificado = new javax.swing.JLabel();
        jComboBox_IdCertificado = new javax.swing.JComboBox<>();
        jLabel_Validez = new javax.swing.JLabel();
        jLabel_FechaCertificado = new javax.swing.JLabel();
        jTextField_FechaCertificacion = new javax.swing.JTextField();
        jButton_Aleatorios2 = new javax.swing.JButton();
        jButton_Guardar = new javax.swing.JButton();
        jButton_Actualizar = new javax.swing.JButton();
        jButton_Mostrar = new javax.swing.JButton();
        jButton_Eliminar = new javax.swing.JButton();
        jTextField_Validez = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable = new javax.swing.JTable();
        jPanel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jMenuBar = new javax.swing.JMenuBar();
        jMenuInicio = new javax.swing.JMenu();
        jMenuItemRegresar = new javax.swing.JMenuItem();
        jMenuItemCerrar = new javax.swing.JMenuItem();
        jMenuMetodos = new javax.swing.JMenu();
        jMenuItemInsertar = new javax.swing.JMenuItem();
        jMenuItemModificar = new javax.swing.JMenuItem();
        jMenuItemMostrar = new javax.swing.JMenuItem();
        jMenuItemEliminar = new javax.swing.JMenuItem();
        jMenuItemMostrarTodo = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 216, 244));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel_Logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/logoMar.png"))); // NOI18N
        jPanel1.add(jLabel_Logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 20, 110, 110));

        jLabel_Titulo.setFont(new java.awt.Font("Script MT Bold", 3, 100)); // NOI18N
        jLabel_Titulo.setForeground(new java.awt.Color(183, 53, 150));
        jLabel_Titulo.setText("Instructor");
        jPanel1.add(jLabel_Titulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 40, 470, 80));

        jButtonSiguiente.setBackground(new java.awt.Color(253, 195, 253));
        jButtonSiguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/next.png"))); // NOI18N
        jButtonSiguiente.addActionListener(this::jButtonSiguienteActionPerformed);
        jPanel1.add(jButtonSiguiente, new org.netbeans.lib.awtextra.AbsoluteConstraints(1330, 590, 60, 50));

        jLayeredPaneDatos.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanelDatosPersonales.setBackground(new java.awt.Color(233, 191, 220));
        jPanelDatosPersonales.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Cooper Black", 3, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Datos Personales");
        jPanelDatosPersonales.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 227, 50));

        jLabel_Id.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_Id.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_Id.setText("Identificación:");
        jPanelDatosPersonales.add(jLabel_Id, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, -1, 30));

        jTextField_Id.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_Id.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_Id.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosPersonales.add(jTextField_Id, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 210, -1));

        jComboBox_Id.setBackground(new java.awt.Color(197, 143, 180));
        jComboBox_Id.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jComboBox_Id.setForeground(new java.awt.Color(255, 255, 255));
        jComboBox_Id.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanelDatosPersonales.add(jComboBox_Id, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 210, -1));

        jLabel_Nombre1.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_Nombre1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_Nombre1.setText("Primer nombre:");
        jPanelDatosPersonales.add(jLabel_Nombre1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, -1, 30));

        jTextField_Nombre1.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_Nombre1.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_Nombre1.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosPersonales.add(jTextField_Nombre1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 210, -1));

        jLabel_Nombre2.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_Nombre2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_Nombre2.setText("Segundo nombre:");
        jPanelDatosPersonales.add(jLabel_Nombre2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, -1, 30));

        jTextField_Nombre2.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_Nombre2.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_Nombre2.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosPersonales.add(jTextField_Nombre2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, 210, -1));

        jLabel_ApPat.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_ApPat.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_ApPat.setText("Apellido paterno:");
        jPanelDatosPersonales.add(jLabel_ApPat, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, -1, 30));

        jTextField_ApPat.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_ApPat.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_ApPat.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosPersonales.add(jTextField_ApPat, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, 210, -1));

        jLabel_ApMat.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_ApMat.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_ApMat.setText("Apellido materno:");
        jPanelDatosPersonales.add(jLabel_ApMat, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 400, -1, 30));

        jTextField_ApMat.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_ApMat.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_ApMat.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosPersonales.add(jTextField_ApMat, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, 210, -1));

        jLabel_FechaNac.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_FechaNac.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_FechaNac.setText("Fecha de Nacimiento:");
        jPanelDatosPersonales.add(jLabel_FechaNac, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 470, -1, 30));

        jTextField_FechaNac.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_FechaNac.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_FechaNac.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosPersonales.add(jTextField_FechaNac, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 500, 210, -1));

        jButton_Siguiente.setBackground(new java.awt.Color(196, 137, 177));
        jButton_Siguiente.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        jButton_Siguiente.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Siguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/siguiente_form.png"))); // NOI18N
        jButton_Siguiente.addActionListener(this::jButton_SiguienteActionPerformed);
        jPanelDatosPersonales.add(jButton_Siguiente, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 590, 50, 50));

        jButton_Aleatorios1.setBackground(new java.awt.Color(207, 154, 190));
        jButton_Aleatorios1.setForeground(new java.awt.Color(212, 167, 212));
        jButton_Aleatorios1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/BotonAleatorio.png"))); // NOI18N
        jButton_Aleatorios1.setOpaque(true);
        jButton_Aleatorios1.addActionListener(this::jButton_Aleatorios1ActionPerformed);
        jPanelDatosPersonales.add(jButton_Aleatorios1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 590, 50, 50));

        jLayeredPaneDatos.add(jPanelDatosPersonales, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 260, 700));

        jPanelDatosAdicionales.setBackground(new java.awt.Color(233, 191, 220));
        jPanelDatosAdicionales.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Cooper Black", 3, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Datos Adicionales");
        jPanelDatosAdicionales.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 240, 50));

        jLabel_FechaContrato.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_FechaContrato.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_FechaContrato.setText("Fecha de Contrato:");
        jPanelDatosAdicionales.add(jLabel_FechaContrato, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, 30));

        jTextField_FechaContrato.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_FechaContrato.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_FechaContrato.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosAdicionales.add(jTextField_FechaContrato, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 210, -1));

        jLabel_IdSup.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_IdSup.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_IdSup.setText("Identificación del Supervisor:");
        jPanelDatosAdicionales.add(jLabel_IdSup, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, -1, 30));

        jComboBox_IdSpervisor.setBackground(new java.awt.Color(197, 143, 180));
        jComboBox_IdSpervisor.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jComboBox_IdSpervisor.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosAdicionales.add(jComboBox_IdSpervisor, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 210, 31));

        jLabel_Telefono.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_Telefono.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_Telefono.setText("Teléfono:");
        jPanelDatosAdicionales.add(jLabel_Telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, -1, 30));

        jTextField_Telefono.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_Telefono.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_Telefono.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosAdicionales.add(jTextField_Telefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 210, -1));

        jLabel_Correo.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_Correo.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_Correo.setText("Correo electronico:");
        jPanelDatosAdicionales.add(jLabel_Correo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, -1, 30));

        jTextField_Correo.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_Correo.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_Correo.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosAdicionales.add(jTextField_Correo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 210, -1));

        jLabel_Horario.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_Horario.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_Horario.setText("Horario:");
        jPanelDatosAdicionales.add(jLabel_Horario, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, -1, 30));

        jTextField_Horario.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_Horario.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_Horario.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosAdicionales.add(jTextField_Horario, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, 210, -1));

        jLabel_IdCertificado.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_IdCertificado.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_IdCertificado.setText("Identificación del Certificado:");
        jPanelDatosAdicionales.add(jLabel_IdCertificado, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, -1, 30));

        jComboBox_IdCertificado.setBackground(new java.awt.Color(197, 143, 180));
        jComboBox_IdCertificado.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jComboBox_IdCertificado.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosAdicionales.add(jComboBox_IdCertificado, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 420, 210, 31));

        jLabel_Validez.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_Validez.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_Validez.setText("Validez:");
        jPanelDatosAdicionales.add(jLabel_Validez, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 450, -1, 30));

        jLabel_FechaCertificado.setFont(new java.awt.Font("Rockwell", 2, 16)); // NOI18N
        jLabel_FechaCertificado.setForeground(new java.awt.Color(0, 0, 0));
        jLabel_FechaCertificado.setText("Fecha de Certificación:");
        jPanelDatosAdicionales.add(jLabel_FechaCertificado, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 510, -1, 30));

        jTextField_FechaCertificacion.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_FechaCertificacion.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_FechaCertificacion.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosAdicionales.add(jTextField_FechaCertificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 540, 210, -1));

        jButton_Aleatorios2.setBackground(new java.awt.Color(207, 154, 190));
        jButton_Aleatorios2.setForeground(new java.awt.Color(212, 167, 212));
        jButton_Aleatorios2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/BotonAleatorio.png"))); // NOI18N
        jButton_Aleatorios2.setOpaque(true);
        jButton_Aleatorios2.addActionListener(this::jButton_Aleatorios2ActionPerformed);
        jPanelDatosAdicionales.add(jButton_Aleatorios2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 620, 50, 50));

        jButton_Guardar.setBackground(new java.awt.Color(196, 137, 177));
        jButton_Guardar.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        jButton_Guardar.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Guardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/3.png"))); // NOI18N
        jButton_Guardar.setText("Guardar");
        jButton_Guardar.addActionListener(this::jButton_GuardarActionPerformed);
        jPanelDatosAdicionales.add(jButton_Guardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 620, 150, -1));

        jButton_Actualizar.setBackground(new java.awt.Color(196, 137, 177));
        jButton_Actualizar.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        jButton_Actualizar.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Actualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/4.png"))); // NOI18N
        jButton_Actualizar.setText("Actualizar");
        jButton_Actualizar.addActionListener(this::jButton_ActualizarActionPerformed);
        jPanelDatosAdicionales.add(jButton_Actualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 620, 150, -1));

        jButton_Mostrar.setBackground(new java.awt.Color(196, 137, 177));
        jButton_Mostrar.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        jButton_Mostrar.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Mostrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/5.png"))); // NOI18N
        jButton_Mostrar.setText("Mostrar");
        jButton_Mostrar.addActionListener(this::jButton_MostrarActionPerformed);
        jPanelDatosAdicionales.add(jButton_Mostrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 620, 150, -1));

        jButton_Eliminar.setBackground(new java.awt.Color(196, 137, 177));
        jButton_Eliminar.setFont(new java.awt.Font("Leelawadee UI", 1, 14)); // NOI18N
        jButton_Eliminar.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Eliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/6.png"))); // NOI18N
        jButton_Eliminar.setText("Eliminar");
        jButton_Eliminar.addActionListener(this::jButton_EliminarActionPerformed);
        jPanelDatosAdicionales.add(jButton_Eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 620, 150, -1));

        jTextField_Validez.setBackground(new java.awt.Color(197, 143, 180));
        jTextField_Validez.setFont(new java.awt.Font("Gadugi", 1, 14)); // NOI18N
        jTextField_Validez.setForeground(new java.awt.Color(255, 255, 255));
        jPanelDatosAdicionales.add(jTextField_Validez, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 480, 210, -1));

        jLayeredPaneDatos.add(jPanelDatosAdicionales, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 260, 700));

        jPanel1.add(jLayeredPaneDatos, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 260, 700));

        jTable.setBackground(new java.awt.Color(236, 202, 218));
        jTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Identificación", "Primer Nombre", "Segundo Nombre", "Apellido Paterno", "Apellido Materno", "Fecha de Nac", "Fecha de Contrato", "Id del Supervisor", "Teléfono", "Correo Electrónico", "Horario", "Id Certificación", "Validez", "Fecha Certificación"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable);
        if (jTable.getColumnModel().getColumnCount() > 0) {
            jTable.getColumnModel().getColumn(0).setPreferredWidth(35);
            jTable.getColumnModel().getColumn(5).setPreferredWidth(45);
            jTable.getColumnModel().getColumn(8).setPreferredWidth(25);
            jTable.getColumnModel().getColumn(10).setPreferredWidth(30);
            jTable.getColumnModel().getColumn(12).setPreferredWidth(25);
        }

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 1390, -1));

        jPanel.setBackground(new java.awt.Color(224, 186, 212));
        jPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setBackground(new java.awt.Color(204, 204, 204));
        jLabel3.setFont(new java.awt.Font("High Tower Text", 0, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 0, 51));
        jLabel3.setText("Estudio de Pilates");
        jPanel.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(639, 5, -1, -1));

        jLabel4.setFont(new java.awt.Font("High Tower Text", 0, 16)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 0, 51));
        jLabel4.setText("Dulce María Ayala Ortega & Pedro Alejandro Garza Águilar");
        jPanel.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 20, -1, -1));

        jPanel1.add(jPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 660, 1410, 40));

        jLabel5.setBackground(new java.awt.Color(233, 191, 220));
        jLabel5.setFont(new java.awt.Font("Garamond", 1, 16)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 0, 51));
        jLabel5.setText("                             Nombre completo del Instructor");
        jLabel5.setOpaque(true);
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, 460, 20));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1410, 700));

        jMenuBar.setBackground(new java.awt.Color(216, 166, 200));
        jMenuBar.setForeground(new java.awt.Color(255, 255, 255));
        jMenuBar.setFont(new java.awt.Font("Rockwell Condensed", 3, 24)); // NOI18N
        jMenuBar.setOpaque(true);

        jMenuInicio.setText("INICIO");
        jMenuInicio.addActionListener(this::jMenuInicioActionPerformed);

        jMenuItemRegresar.setBackground(new java.awt.Color(204, 163, 191));
        jMenuItemRegresar.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jMenuItemRegresar.setForeground(new java.awt.Color(255, 255, 255));
        jMenuItemRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/1.png"))); // NOI18N
        jMenuItemRegresar.setText("Regresar al menú");
        jMenuItemRegresar.setOpaque(true);
        jMenuItemRegresar.addActionListener(this::jMenuItemRegresarActionPerformed);
        jMenuInicio.add(jMenuItemRegresar);

        jMenuItemCerrar.setBackground(new java.awt.Color(204, 163, 191));
        jMenuItemCerrar.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jMenuItemCerrar.setForeground(new java.awt.Color(255, 255, 255));
        jMenuItemCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/2.png"))); // NOI18N
        jMenuItemCerrar.setText("Cerrar");
        jMenuItemCerrar.setOpaque(true);
        jMenuItemCerrar.addActionListener(this::jMenuItemCerrarActionPerformed);
        jMenuInicio.add(jMenuItemCerrar);

        jMenuBar.add(jMenuInicio);

        jMenuMetodos.setText("MÉTODOS");

        jMenuItemInsertar.setBackground(new java.awt.Color(204, 163, 191));
        jMenuItemInsertar.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jMenuItemInsertar.setForeground(new java.awt.Color(255, 255, 255));
        jMenuItemInsertar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/3.png"))); // NOI18N
        jMenuItemInsertar.setText("Insertar");
        jMenuItemInsertar.setOpaque(true);
        jMenuItemInsertar.addActionListener(this::jMenuItemInsertarActionPerformed);
        jMenuMetodos.add(jMenuItemInsertar);

        jMenuItemModificar.setBackground(new java.awt.Color(204, 163, 191));
        jMenuItemModificar.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jMenuItemModificar.setForeground(new java.awt.Color(255, 255, 255));
        jMenuItemModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/4.png"))); // NOI18N
        jMenuItemModificar.setText("Modificar");
        jMenuItemModificar.setOpaque(true);
        jMenuItemModificar.addActionListener(this::jMenuItemModificarActionPerformed);
        jMenuMetodos.add(jMenuItemModificar);

        jMenuItemMostrar.setBackground(new java.awt.Color(204, 163, 191));
        jMenuItemMostrar.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jMenuItemMostrar.setForeground(new java.awt.Color(255, 255, 255));
        jMenuItemMostrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/5.png"))); // NOI18N
        jMenuItemMostrar.setText("Mostrar");
        jMenuItemMostrar.setOpaque(true);
        jMenuItemMostrar.addActionListener(this::jMenuItemMostrarActionPerformed);
        jMenuMetodos.add(jMenuItemMostrar);

        jMenuItemEliminar.setBackground(new java.awt.Color(204, 163, 191));
        jMenuItemEliminar.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jMenuItemEliminar.setForeground(new java.awt.Color(255, 255, 255));
        jMenuItemEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/6.png"))); // NOI18N
        jMenuItemEliminar.setText("Eliminar");
        jMenuItemEliminar.setOpaque(true);
        jMenuItemEliminar.addActionListener(this::jMenuItemEliminarActionPerformed);
        jMenuMetodos.add(jMenuItemEliminar);

        jMenuItemMostrarTodo.setBackground(new java.awt.Color(204, 163, 191));
        jMenuItemMostrarTodo.setFont(new java.awt.Font("Pristina", 1, 18)); // NOI18N
        jMenuItemMostrarTodo.setForeground(new java.awt.Color(255, 255, 255));
        jMenuItemMostrarTodo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Formularios/7.png"))); // NOI18N
        jMenuItemMostrarTodo.setText("Mostrar todos los registros");
        jMenuItemMostrarTodo.setOpaque(true);
        jMenuItemMostrarTodo.addActionListener(this::jMenuItemMostrarTodoActionPerformed);
        jMenuMetodos.add(jMenuItemMostrarTodo);

        jMenuBar.add(jMenuMetodos);

        setJMenuBar(jMenuBar);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuInicioActionPerformed
    }//GEN-LAST:event_jMenuInicioActionPerformed

    private void jMenuItemRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemRegresarActionPerformed
        FormMenu menu = new FormMenu();
        menu.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_jMenuItemRegresarActionPerformed

    private void jMenuItemCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemCerrarActionPerformed
        this.dispose();
    }//GEN-LAST:event_jMenuItemCerrarActionPerformed

    private void jMenuItemInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemInsertarActionPerformed
        limpiarCampos();
        modoCert = 0;
        
        jPanelDatosPersonales.setVisible(true);
        jPanelDatosAdicionales.setVisible(false);
        jComboBox_Id.setVisible(false);
        jTextField_Id.setVisible(true);
        jButton_Guardar.setVisible(true);
        jButton_Actualizar.setVisible(false);
        jButton_Mostrar.setVisible(false);
        jButton_Eliminar.setVisible(false);
        
        ReadDB rd = new ReadDB(con);
        llenarComboBox(jComboBox_IdSpervisor, rd.readTableJoin(StrongTable.empleado.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
        ((JComboBox) jComboBox_IdSpervisor).addItem(new Opcion(null, "null"));
        jComboBox_IdSpervisor.setSelectedIndex(-1);
        llenarComboBox(jComboBox_IdCertificado, rd.readTable(StrongTable.certificacion.class, new int[]{0, 1}));
        ((JComboBox) jComboBox_IdCertificado).addItem(new Opcion(null, "null"));
        jComboBox_IdCertificado.setSelectedIndex(-1);
    }//GEN-LAST:event_jMenuItemInsertarActionPerformed

    private void jMenuItemModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemModificarActionPerformed
        limpiarCampos();
        modoCert = 0;
        
        jPanelDatosPersonales.setVisible(true);
        jPanelDatosAdicionales.setVisible(false);
        jTextField_Id.setVisible(false);
        jComboBox_Id.setVisible(true);
        jButton_Guardar.setVisible(false);
        jButton_Actualizar.setVisible(true);
        jButton_Mostrar.setVisible(false);
        jButton_Eliminar.setVisible(false);
        
        ReadDB rd = new ReadDB(con);
        llenarComboBox(jComboBox_IdSpervisor, rd.readTableJoin(StrongTable.empleado.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
        ((JComboBox) jComboBox_IdSpervisor).addItem(new Opcion(null, "null"));
        llenarComboBox(jComboBox_IdCertificado, rd.readTable(StrongTable.certificacion.class, new int[]{0, 1}));
        ((JComboBox) jComboBox_IdCertificado).addItem(new Opcion(null, "null"));
        llenarComboBox(jComboBox_Id, rd.readTableJoin(StrongTable.instructor.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
    }//GEN-LAST:event_jMenuItemModificarActionPerformed

    private void jMenuItemMostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemMostrarActionPerformed
        limpiarCampos();
        modoCert = 0;
        
        jPanelDatosPersonales.setVisible(true);
        jPanelDatosAdicionales.setVisible(false);
        jTextField_Id.setVisible(false);
        jComboBox_Id.setVisible(true);
        jButton_Guardar.setVisible(false);
        jButton_Actualizar.setVisible(false);
        jButton_Mostrar.setVisible(true);
        jButton_Eliminar.setVisible(false);
        
        ReadDB rd = new ReadDB(con);
        llenarComboBox(jComboBox_IdSpervisor, rd.readTableJoin(StrongTable.empleado.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
        ((JComboBox) jComboBox_IdSpervisor).addItem(new Opcion(null, "null"));
        llenarComboBox(jComboBox_IdCertificado, rd.readTable(StrongTable.certificacion.class, new int[]{0, 1}));
        ((JComboBox) jComboBox_IdCertificado).addItem(new Opcion(null, "null"));
        llenarComboBox(jComboBox_Id, rd.readTableJoin(StrongTable.instructor.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
    }//GEN-LAST:event_jMenuItemMostrarActionPerformed

    private void jMenuItemEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemEliminarActionPerformed
        limpiarCampos();
        modoCert = 0;
        
        jPanelDatosPersonales.setVisible(true);
        jPanelDatosAdicionales.setVisible(false);
        jTextField_Id.setVisible(false);
        jComboBox_Id.setVisible(true);
        jButton_Guardar.setVisible(false);
        jButton_Actualizar.setVisible(false);
        jButton_Mostrar.setVisible(false);
        jButton_Eliminar.setVisible(true);
        
        ReadDB rd = new ReadDB(con);
        llenarComboBox(jComboBox_IdSpervisor, rd.readTableJoin(StrongTable.empleado.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
        ((JComboBox) jComboBox_IdSpervisor).addItem(new Opcion(null, "null"));
        llenarComboBox(jComboBox_IdCertificado, rd.readTable(StrongTable.certificacion.class, new int[]{0, 1}));
        ((JComboBox) jComboBox_IdCertificado).addItem(new Opcion(null, "null"));
        llenarComboBox(jComboBox_Id, rd.readTableJoin(StrongTable.instructor.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
    }//GEN-LAST:event_jMenuItemEliminarActionPerformed

    private void jMenuItemAsignarCertActionPerformed(java.awt.event.ActionEvent evt) {
        limpiarCampos();
        modoCert = 1;
        
        jPanelDatosPersonales.setVisible(true);
        jPanelDatosAdicionales.setVisible(false);
        jTextField_Id.setVisible(false);
        jComboBox_Id.setVisible(true);
        jButton_Guardar.setVisible(true);
        jButton_Actualizar.setVisible(false);
        jButton_Mostrar.setVisible(false);
        jButton_Eliminar.setVisible(false);
        
        ReadDB rd = new ReadDB(con);
        llenarComboBox(jComboBox_IdSpervisor, rd.readTableJoin(StrongTable.empleado.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
        ((JComboBox) jComboBox_IdSpervisor).addItem(new Opcion(null, "null"));
        llenarComboBox(jComboBox_IdCertificado, rd.readTable(StrongTable.certificacion.class, new int[]{0, 1}));
        llenarComboBox(jComboBox_Id, rd.readTableJoin(StrongTable.instructor.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
    }

    private void jMenuItemQuitarCertActionPerformed(java.awt.event.ActionEvent evt) {
        limpiarCampos();
        modoCert = 2;
        
        jPanelDatosPersonales.setVisible(true);
        jPanelDatosAdicionales.setVisible(false);
        jTextField_Id.setVisible(false);
        jComboBox_Id.setVisible(true);
        jButton_Guardar.setVisible(false);
        jButton_Actualizar.setVisible(false);
        jButton_Mostrar.setVisible(false);
        jButton_Eliminar.setVisible(true);
        
        ReadDB rd = new ReadDB(con);
        llenarComboBox(jComboBox_IdSpervisor, rd.readTableJoin(StrongTable.empleado.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
        ((JComboBox) jComboBox_IdSpervisor).addItem(new Opcion(null, "null"));
        llenarComboBox(jComboBox_Id, rd.readTableJoin(StrongTable.instructor.class, new int[]{0}, StrongTable.persona.class, new int[]{1}, new int[]{0, 0}));
    }

    private void jMenuItemMostrarTodoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemMostrarTodoActionPerformed
        limpiarCampos();
        jPanelDatosPersonales.setVisible(false);
        jPanelDatosAdicionales.setVisible(false);
        //Mostrar todos los registros
        ReadDB rd = new ReadDB(con);
        ArrayList<Object[]> info = rd.readTableJoin(StrongTable.persona.class, new int[]{0, 1, 2, 3, 4, 5}, StrongTable.instructor.class, new int[]{1, 2, 3}, new int[]{0, 0});
        mostrarTabla(info);
    }//GEN-LAST:event_jMenuItemMostrarTodoActionPerformed

    private void jButtonSiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSiguienteActionPerformed
        FormPersona_Recepcionista recepcionista = new FormPersona_Recepcionista();
        recepcionista.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_jButtonSiguienteActionPerformed

    private void jButton_Aleatorios1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Aleatorios1ActionPerformed
        limpiarCampos();
        // Aleatorios del Panel de datos personales
        jTextField_Id.setText(""+datos.idInstructor());
        jTextField_Nombre1.setText(""+datos.nombresPropios());
        jTextField_Nombre2.setText(""+datos.nombresPropios());
        jTextField_ApPat.setText(""+datos.apellidosPatMat());
        jTextField_ApMat.setText(""+datos.apellidosPatMat());
        jTextField_FechaNac.setText(""+datos.fechaNacimiento());
    }//GEN-LAST:event_jButton_Aleatorios1ActionPerformed

    private void jButton_SiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_SiguienteActionPerformed
        jPanelDatosPersonales.setVisible(false);
        jPanelDatosAdicionales.setVisible(true);
    }//GEN-LAST:event_jButton_SiguienteActionPerformed

    private void jButton_Aleatorios2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Aleatorios2ActionPerformed
        //Aleatorios del Panel de datos Adicionales
        jTextField_FechaContrato.setText(""+datos.fechaC_FechaR_FechaA());
        jTextField_Telefono.setText(""+datos.telefono());
        jTextField_Correo.setText(""+datos.servicioCorreo(jTextField_Nombre1.getText(), jTextField_ApPat.getText()));
        jTextField_Horario.setText(""+ datos.horario());
        jTextField_Validez.setText(""+datos.validez_duracio());
        jTextField_FechaCertificacion.setText(""+datos.fechaC_FechaR_FechaA());
    }//GEN-LAST:event_jButton_Aleatorios2ActionPerformed

    private void jButton_GuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_GuardarActionPerformed
        CreateDB cr = new CreateDB(con);
        if (modoCert == 1) {
            int id = ((Opcion) this.jComboBox_Id.getSelectedItem()).getValor();
            int idCertificacion = ((Opcion) this.jComboBox_IdCertificado.getSelectedItem()).getValor();
            int validez = Integer.parseInt(this.jTextField_Validez.getText());
            String fechaCertificacion = this.jTextField_FechaCertificacion.getText();
            cr.insertAllValues(OtherTable.instructor_certificacion.class, new Object[]{id, idCertificacion, validez, fechaCertificacion});
            this.jPanelDatosAdicionales.setVisible(false);
            return;
        }
        // Se guardan los datos de persona
        int id = Integer.parseInt(this.jTextField_Id.getText());
        String primNombre = this.jTextField_Nombre1.getText();
        String segNombre = this.jTextField_Nombre2.getText();
        String apPat = this.jTextField_ApPat.getText();
        String apMat = this.jTextField_ApMat.getText();
        String fechaNac = this.jTextField_FechaNac.getText();
        // Se guardan los elementos de la tabla empleado, la herencia empleado, la herencia instructor y la relacion instructor_certificacion
        String fechaCont = this.jTextField_FechaContrato.getText();
        Integer idSupervisor = this.jComboBox_IdSpervisor.getSelectedItem() != null ? ((Opcion) this.jComboBox_IdSpervisor.getSelectedItem()).getValor() : null;
        String telefono = this.jTextField_Telefono.getText();
        String correo = this.jTextField_Correo.getText();
        String horario = this.jTextField_Horario.getText();
        Integer idCertificacion = this.jComboBox_IdCertificado.getSelectedItem() != null ? ((Opcion) this.jComboBox_IdCertificado.getSelectedItem()).getValor() : null;
        
        cr.insertAllValues(StrongTable.persona.class, new Object[]{id, primNombre, segNombre, apPat, apMat, fechaNac});
        cr.insertAllValues(StrongTable.empleado.class, new Object[]{id, fechaCont, idSupervisor});
        cr.insertAllValues(StrongTable.instructor.class, new Object[]{id, telefono, correo, horario});
        
        if (idCertificacion != null) {
            int validez = Integer.parseInt(this.jTextField_Validez.getText());
            String fechaCertificacion = this.jTextField_FechaCertificacion.getText();
            cr.insertAllValues(OtherTable.instructor_certificacion.class, new Object[]{id, idCertificacion, validez, fechaCertificacion});
        }
        
        ReadDB rd = new ReadDB(con);
        ArrayList<Object[]> info = rd.readTableJoin(StrongTable.persona.class, new int[]{0, 1, 2, 3, 4, 5}, StrongTable.instructor.class, new int[]{1, 2, 3}, new int[]{0, 0});
        mostrarTabla(info);
        
        this.jPanelDatosAdicionales.setVisible(false);
    }//GEN-LAST:event_jButton_GuardarActionPerformed

    private void jButton_ActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_ActualizarActionPerformed
        // Se actualizan los elementos de persona, empleado e instructor (sin sobrescribir las certificaciones M:N)
        int id = ((Opcion) this.jComboBox_Id.getSelectedItem()).getValor();
        String primNombre = this.jTextField_Nombre1.getText();
        String segNombre = this.jTextField_Nombre2.getText();
        String apPat = this.jTextField_ApPat.getText();
        String apMat = this.jTextField_ApMat.getText();
        String fechaNac = this.jTextField_FechaNac.getText();
        String fechaCont = this.jTextField_FechaContrato.getText();
        Integer idSupervisor = this.jComboBox_IdSpervisor.getSelectedItem() != null ? ((Opcion) this.jComboBox_IdSpervisor.getSelectedItem()).getValor() : null;
        String telefono = this.jTextField_Telefono.getText();
        String correo = this.jTextField_Correo.getText();
        String horario = this.jTextField_Horario.getText();
        
        Object[] persona = {id, primNombre, segNombre, apPat, apMat, fechaNac};
        Object[] empleado = {id, fechaCont, idSupervisor};
        Object[] instructor = {id, telefono, correo, horario};
        
        UpdateDB up = new UpdateDB(con);
        
        for(int i = 1; i < persona.length; i++){
            up.updateTable(StrongTable.persona.class, i, persona[i] != null ? persona[i].toString() : null, 0, id);
        }
        for(int i = 1; i < empleado.length; i++){
            up.updateTable(StrongTable.empleado.class, i, empleado[i] != null ? empleado[i].toString() : null, 0, id);
        }
        for(int i = 1; i < instructor.length; i++){
            up.updateTable(StrongTable.instructor.class, i, instructor[i] != null ? instructor[i].toString() : null, 0, id);
        }
        
        ReadDB rd = new ReadDB(con);
        ArrayList<Object[]> info = rd.readTableJoin(StrongTable.persona.class, new int[]{0, 1, 2, 3, 4, 5}, StrongTable.instructor.class, new int[]{1, 2, 3}, new int[]{0, 0});
        mostrarTabla(info);
        
        this.jPanelDatosAdicionales.setVisible(false);
    }//GEN-LAST:event_jButton_ActualizarActionPerformed

    private void jButton_MostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_MostrarActionPerformed
        // Se muestran los elementos de persona
        this.jPanelDatosAdicionales.setVisible(false);
    }//GEN-LAST:event_jButton_MostrarActionPerformed

    private void jButton_EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_EliminarActionPerformed
        int id = ((Opcion) this.jComboBox_Id.getSelectedItem()).getValor();
        
        if (modoCert == 2) {
            int idCertificacion = ((Opcion) this.jComboBox_IdCertificado.getSelectedItem()).getValor();
            int opc = JOptionPane.showConfirmDialog(rootPane, "¿Estás seguro que quieres quitar esta certificación del instructor?");
            if (opc == 0) {
                DeleteDB dl = new DeleteDB(con);
                dl.deleteValueWithAnd(OtherTable.instructor_certificacion.class, 0, id, 1, idCertificacion);
            }
            this.jPanelDatosAdicionales.setVisible(false);
            return;
        }
        
        // Se eliminan los elementos de persona
        int opc = JOptionPane.showConfirmDialog(rootPane, "¿Estás seguro que quieres eliminar este registro?");
        if (opc == 0) 
        {
            int op = JOptionPane.showConfirmDialog(rootPane, "¿De verdad estás seguro de querer eliminar el registro?");
            if(op == 0)
            {
                DeleteDB dl = new DeleteDB(con);
                dl.deleteValue(OtherTable.instructor_certificacion.class, 0, id);
                dl.deleteValue(StrongTable.persona.class, 0, id);
            }
        }
        
        ReadDB rd = new ReadDB(con);
        ArrayList<Object[]> info = rd.readTableJoin(StrongTable.persona.class, new int[]{0, 1, 2, 3, 4, 5}, StrongTable.instructor.class, new int[]{1, 2, 3}, new int[]{0, 0});
        mostrarTabla(info);
        
        this.jPanelDatosAdicionales.setVisible(false);
    }//GEN-LAST:event_jButton_EliminarActionPerformed

    private void jComboBox_IdItemStateChanged(java.awt.event.ItemEvent evt) {
        try{
            Opcion sel = (Opcion) this.jComboBox_Id.getSelectedItem();
            if(sel != null){
                cargarDatos(sel.getValor());
            }
        }catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void cargarDatos(int id){
        ReadDB rd = new ReadDB(con);
        ArrayList<Object[]> pRows = rd.readRowTable(StrongTable.persona.class, 0, id+"");
        ArrayList<Object[]> eRows = rd.readRowTable(StrongTable.empleado.class, 0, id+"");
        ArrayList<Object[]> iRows = rd.readRowTable(StrongTable.instructor.class, 0, id+"");
        if(pRows.isEmpty() || eRows.isEmpty() || iRows.isEmpty()) return;
        
        Object[] p = pRows.get(0);
        Object[] e = eRows.get(0);
        Object[] ins = iRows.get(0);
        
        this.jTextField_Nombre1.setText(p[1] != null ? p[1].toString() : "");
        this.jTextField_Nombre2.setText(p[2] != null ? p[2].toString() : "");
        this.jTextField_ApPat.setText(p[3] != null ? p[3].toString() : "");
        this.jTextField_ApMat.setText(p[4] != null ? p[4].toString() : "");
        this.jTextField_FechaNac.setText(p[5] != null ? p[5].toString() : "");
        
        this.jTextField_FechaContrato.setText(e[1] != null ? e[1].toString() : "");
        if(e[2] != null){
            this.jComboBox_IdSpervisor.setSelectedItem(new Opcion(Integer.valueOf(e[2].toString()), null));
        }else{
            this.jComboBox_IdSpervisor.setSelectedItem(new Opcion(null, "null"));
        }
        
        this.jTextField_Telefono.setText(ins[1] != null ? ins[1].toString() : "");
        this.jTextField_Correo.setText(ins[2] != null ? ins[2].toString() : "");
        this.jTextField_Horario.setText(ins[3] != null ? ins[3].toString() : "");
        
        if(modoCert == 1){
            this.jComboBox_IdCertificado.setSelectedIndex(-1);
            this.jTextField_Validez.setText("");
            this.jTextField_FechaCertificacion.setText("");
            return;
        }
        
        ArrayList<Object[]> ic = rd.readRowTable(OtherTable.instructor_certificacion.class, 0, id+"");
        if(modoCert == 2){
            this.jComboBox_IdCertificado.removeAllItems();
            for(int k = 0; k < ic.size(); k++){
                String idCert = ic.get(k)[1].toString();
                ArrayList<Object[]> cRows = rd.readRowTable(StrongTable.certificacion.class, 0, idCert);
                String nomCert = !cRows.isEmpty() ? cRows.get(0)[1].toString() : idCert;
                ((JComboBox) this.jComboBox_IdCertificado).addItem(new Opcion(Integer.valueOf(idCert), nomCert));
            }
            if(!ic.isEmpty()){
                this.jTextField_Validez.setText(ic.get(0)[2].toString());
                this.jTextField_FechaCertificacion.setText(ic.get(0)[3].toString());
            }else{
                this.jTextField_Validez.setText("");
                this.jTextField_FechaCertificacion.setText("");
            }
            return;
        }
        
        if(!ic.isEmpty()){
            this.jComboBox_IdCertificado.setSelectedItem(new Opcion(Integer.valueOf(ic.get(0)[1].toString()), null));
            this.jTextField_Validez.setText(ic.get(0)[2].toString());
            this.jTextField_FechaCertificacion.setText(ic.get(0)[3].toString());
        }else{
            this.jComboBox_IdCertificado.setSelectedItem(new Opcion(null, "null"));
            this.jTextField_Validez.setText("");
            this.jTextField_FechaCertificacion.setText("");
        }
    }
    
    private void mostrarTabla(ArrayList<Object[]> info){
        ReadDB rd = new ReadDB(con);
        DefaultTableModel model = (DefaultTableModel) jTable.getModel();
        model.setRowCount(0);
        for(int i = 0; i < info.size(); i++){
            String id = info.get(i)[0].toString();
            ArrayList<Object[]> empRows = rd.readRowTable(StrongTable.empleado.class, 0, id);
            Object fechaCont = !empRows.isEmpty() ? empRows.get(0)[1] : "";
            Object idSup = !empRows.isEmpty() ? empRows.get(0)[2] : "";
            ArrayList<Object[]> ic = rd.readRowTable(OtherTable.instructor_certificacion.class, 0, id);
            if(ic.isEmpty()){
                model.addRow(new Object[]{info.get(i)[0], info.get(i)[1], info.get(i)[2], info.get(i)[3], info.get(i)[4], info.get(i)[5], fechaCont, idSup, info.get(i)[6], info.get(i)[7], info.get(i)[8], "", "", ""});
            }else{
                for(int k = 0; k < ic.size(); k++){
                    model.addRow(new Object[]{info.get(i)[0], info.get(i)[1], info.get(i)[2], info.get(i)[3], info.get(i)[4], info.get(i)[5], fechaCont, idSup, info.get(i)[6], info.get(i)[7], info.get(i)[8], ic.get(k)[1], ic.get(k)[2], ic.get(k)[3]});
                }
            }
        }
        jTable.setModel(model);
    }
    
    private void llenarComboBox(JComboBox combo, ArrayList<Object[]> info){
        combo.removeAllItems();
        for(int i = 0; i < info.size(); i++){
            combo.addItem(new Opcion(Integer.parseInt(info.get(i)[0].toString()), info.get(i)[1].toString()));
        }
    }

    /**
     * @param args the command line arguments
     */
    
    private void limpiarCampos() 
    {
        // Datos personales
        jTextField_Id.setText("");
        jTextField_Nombre1.setText("");
        jTextField_Nombre2.setText("");
        jTextField_ApPat.setText("");
        jTextField_ApMat.setText("");
        jTextField_FechaNac.setText("");

        // Datos adicionales
        jTextField_FechaContrato.setText("");
        jTextField_Telefono.setText("");
        jTextField_Correo.setText("");
        jTextField_Horario.setText("");
        jTextField_Validez.setText("");
        jTextField_FechaCertificacion.setText("");

        // ComboBox sin selección
        jComboBox_Id.setSelectedIndex(-1);
        jComboBox_IdSpervisor.setSelectedIndex(-1);
        jComboBox_IdCertificado.setSelectedIndex(-1);

    }
    public static void main(String args[]) {
        FlatLightLaf.setup();
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FormPersona_Instructor().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonSiguiente;
    private javax.swing.JButton jButton_Actualizar;
    private javax.swing.JButton jButton_Aleatorios1;
    private javax.swing.JButton jButton_Aleatorios2;
    private javax.swing.JButton jButton_Eliminar;
    private javax.swing.JButton jButton_Guardar;
    private javax.swing.JButton jButton_Mostrar;
    private javax.swing.JButton jButton_Siguiente;
    private javax.swing.JComboBox<String> jComboBox_Id;
    private javax.swing.JComboBox<String> jComboBox_IdCertificado;
    private javax.swing.JComboBox<String> jComboBox_IdSpervisor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel_ApMat;
    private javax.swing.JLabel jLabel_ApPat;
    private javax.swing.JLabel jLabel_Correo;
    private javax.swing.JLabel jLabel_FechaCertificado;
    private javax.swing.JLabel jLabel_FechaContrato;
    private javax.swing.JLabel jLabel_FechaNac;
    private javax.swing.JLabel jLabel_Horario;
    private javax.swing.JLabel jLabel_Id;
    private javax.swing.JLabel jLabel_IdCertificado;
    private javax.swing.JLabel jLabel_IdSup;
    private javax.swing.JLabel jLabel_Logo;
    private javax.swing.JLabel jLabel_Nombre1;
    private javax.swing.JLabel jLabel_Nombre2;
    private javax.swing.JLabel jLabel_Telefono;
    private javax.swing.JLabel jLabel_Titulo;
    private javax.swing.JLabel jLabel_Validez;
    private javax.swing.JLayeredPane jLayeredPaneDatos;
    private javax.swing.JMenuBar jMenuBar;
    private javax.swing.JMenu jMenuInicio;
    private javax.swing.JMenuItem jMenuItemCerrar;
    private javax.swing.JMenuItem jMenuItemEliminar;
    private javax.swing.JMenuItem jMenuItemInsertar;
    private javax.swing.JMenuItem jMenuItemModificar;
    private javax.swing.JMenuItem jMenuItemMostrar;
    private javax.swing.JMenuItem jMenuItemMostrarTodo;
    private javax.swing.JMenuItem jMenuItemRegresar;
    private javax.swing.JMenu jMenuMetodos;
    private javax.swing.JPanel jPanel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelDatosAdicionales;
    private javax.swing.JPanel jPanelDatosPersonales;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable;
    private javax.swing.JTextField jTextField_ApMat;
    private javax.swing.JTextField jTextField_ApPat;
    private javax.swing.JTextField jTextField_Correo;
    private javax.swing.JTextField jTextField_FechaCertificacion;
    private javax.swing.JTextField jTextField_FechaContrato;
    private javax.swing.JTextField jTextField_FechaNac;
    private javax.swing.JTextField jTextField_Horario;
    private javax.swing.JTextField jTextField_Id;
    private javax.swing.JTextField jTextField_Nombre1;
    private javax.swing.JTextField jTextField_Nombre2;
    private javax.swing.JTextField jTextField_Telefono;
    private javax.swing.JTextField jTextField_Validez;
    // End of variables declaration//GEN-END:variables
}
