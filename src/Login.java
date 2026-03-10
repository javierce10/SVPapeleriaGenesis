import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;  
     
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Login extends javax.swing.JFrame {
    public static int idEmpleado; // Variable estática para almacenar el ID
    public Login() {
        initComponents();
        this.setLocationRelativeTo(null); 
    }
    private int intentosFallidos = 0;
    private javax.swing.Timer timerBloqueo;
    private int segundosRestantes = 30;
    private int numeroIntentosMax = 3;
        
    private static final String URL = "jdbc:mysql://localhost:3306/papeleriia?useSSL=false&serverTimezone=UTC";
    private static final String USERNAME = "root";   
    private static final String PASSWORD = ""; 
    private static int intentos = 0;
    private static boolean bloqueo = false;
    @SuppressWarnings("unchecked")
        
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        user = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        contraseña = new javax.swing.JPasswordField();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel5.setText("USUARIO:");

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel4.setText("CONTRASEÑA:");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, -1, -1));

        jLabel6.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel6.setText("USUARIO:");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 310, -1, -1));

        user.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        user.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 0), 3));
        jPanel2.add(user, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 300, 250, 40));

        jLabel3.setFont(new java.awt.Font("Dialog", 3, 48)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 153, 0));
        jLabel3.setText("INICIAR SESIÓN");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, -1, -1));

        jButton1.setBackground(new java.awt.Color(102, 255, 102));
        jButton1.setForeground(new java.awt.Color(51, 255, 51));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/iconosesion.png"))); // NOI18N
        jButton1.setBorder(null);
        jButton1.setBorderPainted(false);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jButton1.setSelected(true);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 440, 70, 70));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/iconoUser.jpg"))); // NOI18N
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 110, 230, 150));

        contraseña.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        contraseña.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 0), 3));
        jPanel2.add(contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 360, 250, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 0, 520, 540));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/LogoPapeleria.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 480, 270));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/FONDOVERDE.jpg"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -60, 480, 600));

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
    
    private void bloquearLogin() {
    jButton1.setEnabled(false);
    user.setEnabled(false);
    contraseña.setEnabled(false);
    segundosRestantes = 30;

    timerBloqueo = new javax.swing.Timer(1000, new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent e) {
            segundosRestantes--;

            if (segundosRestantes <= 0) {
                timerBloqueo.stop();
                jButton1.setEnabled(true);
                user.setEnabled(true);
                contraseña.setEnabled(true);
                intentosFallidos = 0;
            }
        }
    });

    timerBloqueo.start();
}

    
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (bloqueo) {
        JOptionPane.showMessageDialog(this, "Por favor, espera 30 segundos antes de intentar nuevamente.");
        return;
    }
 
    // Obtener datos
    String Nombre = user.getText().trim();
    String contrasena = String.valueOf(contraseña.getPassword());

    // Validar campos vacíos
    if (Nombre.isEmpty() || contrasena.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos.");
        return;
    }
  
    // Verificar credenciales
    if (validarUsuario(Nombre, contrasena)) {
    JOptionPane.showMessageDialog(this, "Inicio de sesión exitoso.");
    intentos = 0;

    // Pasar el `idEmpleado` a `MenuPrincipal`
    MenuPrincipal menu = new MenuPrincipal();
    menu.setVisible(true);
    menu.setLocationRelativeTo(null);

    this.dispose(); // Cerrar ventana de Login
} else {
        intentosFallidos++;
        int intentosRestantes = numeroIntentosMax - intentosFallidos;

        if (intentosFallidos >= numeroIntentosMax) {
            JOptionPane.showMessageDialog(this, "Demasiados intentos fallidos. Debes esperar 30 segundos.");
            bloquearLogin();
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas. Te queda" + 
                (intentosRestantes == 1 ? " 1 intento." : "n " + intentosRestantes + " intentos."));    } 
    }
}

// Método para validar usuario y contraseña
private boolean validarUsuario(String usuario, String contrasena) {  
    boolean valido = false;

    try {
        Connection conexion = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        // Primero verificamos si el usuario existe
        String consultaUsuario = "SELECT idEmpleado, contraseña FROM usuarios WHERE Nombre = ?";
        PreparedStatement stmtUsuario = conexion.prepareStatement(consultaUsuario);
        stmtUsuario.setString(1, usuario);
        ResultSet rsUsuario = stmtUsuario.executeQuery();

        if (rsUsuario.next()) {
            // El usuario existe, ahora verificamos la contraseña
             String contraseñaReal = rsUsuario.getString("contraseña");

            if (contraseñaReal.equals(contrasena)) {
                valido = true;
                Login.idEmpleado = rsUsuario.getInt("idEmpleado"); // Guardar el ID
            }
        }

        rsUsuario.close();
        stmtUsuario.close();
        conexion.close();

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al conectar con la base de datos.");
    }

    return valido;
    }//GEN-LAST:event_jButton1ActionPerformed
    
    public static int getIdEmpleado() {
        return idEmpleado;
    }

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
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });     
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField contraseña;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField user;
    // End of variables declaration//GEN-END:variables
} 
