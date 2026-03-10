
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.properties.TextAlignment;
import java.awt.Desktop;
import java.awt.List;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Javie
 */
public class VenVentReg extends javax.swing.JFrame {
    int idEmpleado = Login.idEmpleado; // Obtiene el ID desde la variable global
    /**
     * Creates new form VenVentReg
     */
    public VenVentReg() {
        
        initComponents();
        cargarProductos();
        
        TablaProductos.addMouseListener(new MouseAdapter() {
        public void mouseClicked(MouseEvent e) {
            int fila = TablaProductos.rowAtPoint(e.getPoint());
            int columna = TablaProductos.columnAtPoint(e.getPoint());

            // Verifica si se hizo clic en la columna "Acción"
            if (columna == 6) { // Suponiendo que la columna "Acción" es la 6
                int confirmacion = JOptionPane.showConfirmDialog(
                    null, 
                    "¿Deseas eliminar este producto?", 
                    "Confirmar", 
                    JOptionPane.YES_NO_OPTION
                );

                if (confirmacion == JOptionPane.YES_OPTION) {
                    DefaultTableModel model = (DefaultTableModel) TablaProductos.getModel();
                    model.removeRow(fila);

                    actualizarTotal(); // Vuelve a calcular el total

                    if (model.getRowCount() == 0) {
                        // Si ya no hay productos, limpia todos los campos
                        txtTotalPagar.setText("");
                        EfectivoTField.setText("");
                        CambioTField.setText("");
                    }
                }
            }
        }
    });

    }

    @SuppressWarnings("unchecked")
    
    
    private void cargarProductos() {
    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/papeleriia", "root", "");
         Statement stmt = con.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT Nombre FROM productos")) {

        while (rs.next()) {
            CBProductos.addItem(rs.getString("Nombre"));
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al cargar productos: " + e.getMessage());
        e.printStackTrace();
    }
}
    
    private Connection conectar() {
        Connection con = null;
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/papeleriia", "root", "");
        } catch (SQLException e) {
           JOptionPane.showMessageDialog(this,"Error al cargar ventas: " + e.getMessage());
        }
        return con;
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        AñadirBttn = new javax.swing.JButton();
        CantidadTField = new javax.swing.JTextField();
        CBProductos = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        BttnCerrar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaProductos = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txtTotalPagar = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        EfectivoTField = new javax.swing.JTextField();
        CambioTField = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        BttnCalCambios = new javax.swing.JButton();
        RegistrarVenta = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        BuscarProducto = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Punto de venta");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 10, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Cantidad:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 105, 90, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Nombre:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, 80, 30));

        AñadirBttn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        AñadirBttn.setText("Añadir");
        AñadirBttn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AñadirBttnActionPerformed(evt);
            }
        });
        jPanel1.add(AñadirBttn, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 100, 90, 30));

        CantidadTField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CantidadTFieldActionPerformed(evt);
            }
        });
        jPanel1.add(CantidadTField, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 100, 90, 30));

        CBProductos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CBProductosActionPerformed(evt);
            }
        });
        jPanel1.add(CBProductos, new org.netbeans.lib.awtextra.AbsoluteConstraints(132, 100, 210, 30));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/logito papeleria 2.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, 250, 170));

        BttnCerrar.setBackground(new java.awt.Color(255, 102, 102));
        BttnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        BttnCerrar.setText("Cerrar");
        BttnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BttnCerrarActionPerformed(evt);
            }
        });
        jPanel1.add(BttnCerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 480, 120, 30));

        jPanel2.setBackground(new java.awt.Color(153, 255, 153));

        TablaProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Descripción", "Cantidad", "Precio Unitario", "Subtotal", "Acción"
            }
        ));
        jScrollPane1.setViewportView(TablaProductos);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 730, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 718, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 170, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(11, Short.MAX_VALUE)))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 730, 170));

        jPanel4.setBackground(new java.awt.Color(153, 255, 153));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 102, 0));
        jLabel6.setText("Registrar venta");
        jPanel4.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 100, 130, 30));

        txtTotalPagar.setEditable(false);
        jPanel4.add(txtTotalPagar, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, 106, 30));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 102, 0));
        jLabel7.setText("Efectivo:");
        jPanel4.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 60, 80, -1));
        jPanel4.add(EfectivoTField, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, 106, 30));

        CambioTField.setEditable(false);
        jPanel4.add(CambioTField, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 100, 106, 30));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 102, 0));
        jLabel8.setText("Cambio:");
        jPanel4.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 100, 80, -1));

        BttnCalCambios.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BttnCalCambios.setText("Calcular Cambio");
        BttnCalCambios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BttnCalCambiosActionPerformed(evt);
            }
        });
        jPanel4.add(BttnCalCambios, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 140, 130, -1));

        RegistrarVenta.setBackground(new java.awt.Color(102, 255, 102));
        RegistrarVenta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/venta.png"))); // NOI18N
        RegistrarVenta.setAlignmentY(0.0F);
        RegistrarVenta.setBorderPainted(false);
        RegistrarVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        RegistrarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegistrarVentaActionPerformed(evt);
            }
        });
        jPanel4.add(RegistrarVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 30, 130, -1));

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(51, 102, 0));
        jLabel9.setText("Total a pagar:");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 130, -1));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 330, 450, 180));

        BuscarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BuscarProductoActionPerformed(evt);
            }
        });
        jPanel1.add(BuscarProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(131, 62, 210, 30));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Producto:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 90, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/FONDOVERDE.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 530));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 768, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CBProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CBProductosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CBProductosActionPerformed

    private void CantidadTFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CantidadTFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CantidadTFieldActionPerformed

    private void RegistrarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegistrarVentaActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) TablaProductos.getModel();

    if (modelo.getRowCount() == 0) {
        JOptionPane.showMessageDialog(this, "Agrega productos antes de registrar la venta.");
        return; 
    }

    String textoEfectivo = EfectivoTField.getText().trim().replace(",", ".");
    if (textoEfectivo.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Ingresa efectivo para realizar la venta.");
        return;
    }

    double efectivo = Double.parseDouble(textoEfectivo);
    double totalVenta = Double.parseDouble(txtTotalPagar.getText().replace(",", "."));

    if (efectivo < totalVenta) {
        JOptionPane.showMessageDialog(this, "El efectivo ingresado es menor al total a pagar.");
        return;
    }

    if (CambioTField.getText().trim().isEmpty()) {
        double cambio = efectivo - totalVenta;
        CambioTField.setText(String.format("%.2f", cambio));
    }

    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/papeleriia", "root", "")) {
        
        LocalDateTime now = LocalDateTime.now();
        String fechaActual = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String horaActual = now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        String sqlVenta = "INSERT INTO ventas (fecha, hora, total, idEmpleado) VALUES (?, ?, ?, ?)";
        PreparedStatement psVenta = con.prepareStatement(sqlVenta, Statement.RETURN_GENERATED_KEYS);
        psVenta.setString(1, fechaActual);
        psVenta.setString(2, horaActual);
        psVenta.setDouble(3, totalVenta);
        psVenta.setInt(4, idEmpleado);
        psVenta.executeUpdate();

        ResultSet rsVenta = psVenta.getGeneratedKeys();
        int idVenta = 0;
        if (rsVenta.next()) {
            idVenta = rsVenta.getInt(1);
        }
        rsVenta.close();
        psVenta.close();

        if (idVenta > 0) {
            registrarDetalleVenta(con, idVenta);
            actualizarStock(con);

            // 🔹 Generar el ticket automáticamente
            String rutaTicket = generarTicketPDF(idVenta);

            // 🔹 Abrir el ticket PDF al finalizar la venta
            if (rutaTicket != null) {
                Desktop.getDesktop().open(new File(rutaTicket));
            }

            JOptionPane.showMessageDialog(this, "Venta registrada correctamente. Cambio: $" + CambioTField.getText());
        }
    } catch (SQLException | IOException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al registrar la venta: " + e.getMessage());
    }
   


    }//GEN-LAST:event_RegistrarVentaActionPerformed
     
    private String generarTicketPDF(int idVenta) {
    double total = 0;
    String carpetaDestino = "C:/TicketsSVPGenesis/";
    String rutaArchivo = carpetaDestino + "ticket_venta_" + idVenta + ".pdf";

    try {
        File carpeta = new File(carpetaDestino);
        if (!carpeta.exists()) {
            carpeta.mkdirs(); // Crea la carpeta
        }
        
        
        com.itextpdf.kernel.pdf.PdfWriter writer = new com.itextpdf.kernel.pdf.PdfWriter(new FileOutputStream(rutaArchivo));
        
        // Tamaño tipo ticket: ancho 220, alto 600 (en puntos)
        PdfDocument pdf = new PdfDocument(writer);
        PageSize ticketSize = new PageSize(220, 600);
        Document document = new Document(pdf, ticketSize);
        
        document.setMargins(10, 10, 10, 10);  // Márgenes pequeños

        // Encabezado centrado
        Paragraph encabezado = new Paragraph("Papelería Génesis")
                .setBold()
                .setFontSize(14)
                .setTextAlignment(TextAlignment.CENTER);
        document.add(encabezado);

        document.add(new Paragraph("Venta #" + idVenta)
                .setTextAlignment(TextAlignment.CENTER));
        document.add(new Paragraph("------------------------------")
                .setTextAlignment(TextAlignment.CENTER));

        // 🔹 Obtener fecha y hora
        String fecha = "";
        String hora = "";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT fecha, hora FROM ventas WHERE idVenta = ?")) {
            ps.setInt(1, idVenta);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                fecha = rs.getString("fecha");
                hora = rs.getString("hora");
            }
        }

        document.add(new Paragraph("Fecha: " + fecha)
                .setTextAlignment(TextAlignment.CENTER));
        document.add(new Paragraph("Hora: " + hora)
                .setTextAlignment(TextAlignment.CENTER));
        document.add(new Paragraph("------------------------------")
                .setTextAlignment(TextAlignment.CENTER));
        document.add(new Paragraph("Detalles de la venta:")
                .setBold()
                .setTextAlignment(TextAlignment.CENTER));

        // 🔹 Obtener productos con nombre
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT p.nombre, dv.cantidad, dv.precioUnitario " +
                     "FROM detalleventas dv " +
                     "JOIN productos p ON dv.idProducto = p.idProducto " +
                     "WHERE dv.idVenta = ?")) {
            ps.setInt(1, idVenta);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
             
                String nombreProducto = rs.getString("nombre");
                int cantidad = rs.getInt("cantidad");
                double precioUnitario = rs.getDouble("precioUnitario");
                double Subtotal = cantidad*precioUnitario;
                
                document.add(new Paragraph(
                        nombreProducto + "\n" +
                        "Cantidad: " + cantidad + " | Precio: $" + precioUnitario + "\n" +
                        "Subtotal: $" + Subtotal)
                        .setTextAlignment(TextAlignment.CENTER));               
                total = Subtotal + total;
            }
            
        }
        document.add(new Paragraph("Total: $" + total)
                .setBold()
                .setTextAlignment(TextAlignment.CENTER));

        document.add(new Paragraph("------------------------------")
        .setTextAlignment(TextAlignment.CENTER));

// 🔹 Agregar dirección al final del ticket
            document.add(new Paragraph("Colonia Tierra y Libertas, Calle Emiliano Zapata #8")
                    .setTextAlignment(TextAlignment.CENTER));
            document.add(new Paragraph("Iguala de la Independencia, Guerrero")
                    .setTextAlignment(TextAlignment.CENTER));

        document.close();
        return rutaArchivo;

    } catch (IOException | SQLException e) {
        e.printStackTrace();
        return null;
    }
}
    
    private void registrarDetalleVenta(Connection con, int idVenta) throws SQLException {
    String sqlDetalle = "INSERT INTO detalleventas (cantidad, idProducto, idVenta, precioUnitario, subtotal) VALUES (?, ?, ?, ?, ?)";
    PreparedStatement psDetalle = con.prepareStatement(sqlDetalle);
    DefaultTableModel modelo = (DefaultTableModel) TablaProductos.getModel();

    for (int i = 0; i < modelo.getRowCount(); i++) {
        int idProducto = Integer.parseInt(modelo.getValueAt(i, 0).toString());
        int cantidad = Integer.parseInt(modelo.getValueAt(i, 3).toString());
        String precioText = modelo.getValueAt(i, 4).toString().replace(",", ".");
        double precioUnitario = Double.parseDouble(precioText);
        
        String subtotalText = modelo.getValueAt(i, 5).toString().replace(",", ".");
        double subtotal = Double.parseDouble(subtotalText);

        psDetalle.setInt(3, idVenta);
        psDetalle.setInt(2, idProducto);
        psDetalle.setInt(1, cantidad);
        psDetalle.setDouble(4, precioUnitario);
        psDetalle.setDouble(5, subtotal);
        psDetalle.addBatch();
    }

    psDetalle.executeBatch();
    psDetalle.close();
}

private void actualizarStock(Connection con) throws SQLException {
    String sqlUpdateStock = "UPDATE productos SET StockDis = StockDis - ? WHERE idProducto = ?";
    PreparedStatement psUpdate = con.prepareStatement(sqlUpdateStock);
    DefaultTableModel modelo = (DefaultTableModel) TablaProductos.getModel();

    for (int i = 0; i < modelo.getRowCount(); i++) {
        int idProducto = Integer.parseInt(modelo.getValueAt(i, 0).toString());
        int cantidad = Integer.parseInt(modelo.getValueAt(i, 3).toString());

        psUpdate.setInt(1, cantidad);
        psUpdate.setInt(2, idProducto);
        psUpdate.addBatch();
    }

    psUpdate.executeBatch();
    psUpdate.close();
}    
    
    private void AñadirBttnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AñadirBttnActionPerformed
        String nombreProducto = (String) CBProductos.getSelectedItem();
    int cantidadSeleccionada = Integer.parseInt(CantidadTField.getText());

    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/papeleriia", "root", "");
         PreparedStatement ps = con.prepareStatement("SELECT * FROM productos WHERE Nombre = ?")) {

        ps.setString(1, nombreProducto);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int stockDisponible = rs.getInt("StockDis");
            double precio = rs.getDouble("Precio");
            int id = rs.getInt("idProducto");
            String descripcion = rs.getString("Descripcion");

            // 🔹 Contar cuántas unidades de este producto ya están en la tabla
            int cantidadTotalEnTabla = 0;
            DefaultTableModel modelo = (DefaultTableModel) TablaProductos.getModel();
            for (int i = 0; i < modelo.getRowCount(); i++) {
                if (modelo.getValueAt(i, 1).toString().equals(nombreProducto)) { // Verifica si ya está agregado
                    cantidadTotalEnTabla += Integer.parseInt(modelo.getValueAt(i, 3).toString());
                }
            }

            // 🔹 Verificar si al agregar la nueva cantidad supera el stock disponible
            if (cantidadTotalEnTabla + cantidadSeleccionada > stockDisponible) {
                JOptionPane.showMessageDialog(this, "No puedes agregar más de " + stockDisponible + " unidades de " + nombreProducto + ".");
                return;
            }

            // 🔹 Agregar el producto si está dentro del límite permitido
            double subtotal = precio * cantidadSeleccionada;
            modelo.addRow(new Object[]{id, nombreProducto, descripcion, cantidadSeleccionada, precio, subtotal, "Eliminar"});
            actualizarTotal();
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    }//GEN-LAST:event_AñadirBttnActionPerformed

    private void BttnCalCambiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BttnCalCambiosActionPerformed
    try {
        String textoEfectivo = EfectivoTField.getText().trim().replace(",", ".");
        String textoTotal = txtTotalPagar.getText().trim().replace(",", ".");

        if (textoEfectivo.isEmpty() || textoTotal.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar el efectivo y tener un total a pagar.");
            return;
        }

        double efectivo = Double.parseDouble(textoEfectivo);
        double total = Double.parseDouble(textoTotal);

        if (efectivo < total) {
            JOptionPane.showMessageDialog(this, "El efectivo ingresado es menor al total a pagar.");
        } else {
            double cambio = efectivo - total;
            CambioTField.setText(String.format("%.2f", cambio));
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Por favor ingrese una cantidad válida en el campo Efectivo.");
    }
    }//GEN-LAST:event_BttnCalCambiosActionPerformed

    private void BttnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BttnCerrarActionPerformed
        // TODO add your handling code here:
        this.setVisible(false); // Cierra esta ventana
        MenuPrincipal menuprincipal = new MenuPrincipal();
        menuprincipal.setVisible(true);
        menuprincipal.setLocationRelativeTo(null);
    }//GEN-LAST:event_BttnCerrarActionPerformed

    private void BuscarProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BuscarProductoActionPerformed
        String textoBusqueda = BuscarProducto.getText().trim();
    String cantidadTexto = CantidadTField.getText().trim();

    if (cantidadTexto.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Debes ingresar la cantidad antes de agregar un producto.");
        return;
    }

    int cantidadSeleccionada;
    try {
        cantidadSeleccionada = Integer.parseInt(cantidadTexto);
        if (cantidadSeleccionada <= 0) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor que 0.");
            return;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Cantidad no válida.");
        return;
    }

    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/papeleriia", "root", "");
         PreparedStatement ps = con.prepareStatement("SELECT * FROM productos WHERE Nombre LIKE ?")) {

        ps.setString(1, "%" + textoBusqueda + "%"); // Búsqueda parcial
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int idProducto = rs.getInt("idProducto");
            String nombreProducto = rs.getString("Nombre");
            String descripcion = rs.getString("Descripcion");
            double precio = rs.getDouble("Precio");
            int stockDisponible = rs.getInt("StockDis");

            if (cantidadSeleccionada > stockDisponible) {
                JOptionPane.showMessageDialog(this, "Stock insuficiente. Solo hay " + stockDisponible + " unidades disponibles.");
                return;
            }

            // Verificar si ya está en la tabla
            DefaultTableModel modelo = (DefaultTableModel) TablaProductos.getModel();
            boolean yaExiste = false;

            for (int i = 0; i < modelo.getRowCount(); i++) {
                int idExistente = Integer.parseInt(modelo.getValueAt(i, 0).toString());
                if (idExistente == idProducto) {
                    int cantidadExistente = Integer.parseInt(modelo.getValueAt(i, 3).toString());
                    int nuevaCantidad = cantidadExistente + cantidadSeleccionada;

                    if (nuevaCantidad > stockDisponible) {
                        JOptionPane.showMessageDialog(this, "No puedes añadir más de " + stockDisponible + " unidades en total.");
                        return;
                    }

                    modelo.setValueAt(nuevaCantidad, i, 3);
                    double nuevoSubtotal = nuevaCantidad * precio;
                    modelo.setValueAt(String.format("%.2f", nuevoSubtotal), i, 5);
                    yaExiste = true;
                    break;
                }
            }

            if (!yaExiste) {
                double subtotal = cantidadSeleccionada * precio;
                modelo.addRow(new Object[]{
                    idProducto, nombreProducto, descripcion, cantidadSeleccionada,
                    String.format("%.2f", precio), String.format("%.2f", subtotal), "Eliminar"
                });
            }

            actualizarTotal();
        } else {
            JOptionPane.showMessageDialog(this, "Producto no encontrado.");
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error en la búsqueda: " + e.getMessage());
    }

    }//GEN-LAST:event_BuscarProductoActionPerformed
    
private void actualizarTotal() {
    double total = 0.0;
    DefaultTableModel modelo = (DefaultTableModel) TablaProductos.getModel();

    for (int i = 0; i < modelo.getRowCount(); i++) {
        String subtotalText = modelo.getValueAt(i, 5).toString().replace(",", ".");
        double subtotal = Double.parseDouble(subtotalText);
        total += subtotal;
    }

    txtTotalPagar.setText(String.format("%.2f", total));
}

    
  
    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AñadirBttn;
    private javax.swing.JButton BttnCalCambios;
    private javax.swing.JButton BttnCerrar;
    private javax.swing.JTextField BuscarProducto;
    private javax.swing.JComboBox<String> CBProductos;
    private javax.swing.JTextField CambioTField;
    private javax.swing.JTextField CantidadTField;
    private javax.swing.JTextField EfectivoTField;
    private javax.swing.JButton RegistrarVenta;
    private javax.swing.JTable TablaProductos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtTotalPagar;
    // End of variables declaration//GEN-END:variables
}
