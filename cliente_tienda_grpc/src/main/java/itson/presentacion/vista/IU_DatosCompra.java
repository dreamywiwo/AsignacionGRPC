/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package itson.presentacion.vista;

import itson.entidades.DTOs.CompraDTO;
import itson.entidades.DTOs.ProductoEnCarritoDTO;
import itson.entidades.DTOs.TarjetaDTO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.text.DecimalFormat;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;


public class IU_DatosCompra extends javax.swing.JPanel {

    public interface PagoListener {
        void onPagar();
        void onCancelar();
        void onNuevaCompra();
    }

    private PagoListener listener;

    private JLabel lblTitulo;
    private JPanel panelContenido;
    private JButton btnPagar;
    private JButton btnCancelar;

    private TarjetaDTO tarjetaSeleccionada;
    private CompraDTO ticket;
    private boolean mostrandoTicket = false;

    public IU_DatosCompra() {
        initComponents();
        initCustomComponents();
    }

    public void setListener(PagoListener listener) {
        this.listener = listener;
    }

    private void initCustomComponents() {
        setLayout(new BorderLayout());
        setBackground(new Color(0xEDEDED));

        lblTitulo = new JLabel("Método de pago");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(0x1B1B1B));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 0));

        panelContenido = new JPanel();
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBackground(new Color(0xEDEDED));
        panelContenido.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Botones
        btnPagar = crearBoton("Pagar");
        btnCancelar = crearBoton("Cancelar");

        btnPagar.addActionListener(e -> {
            if (listener != null) {
                if (mostrandoTicket) {
                    listener.onCancelar();
                } else {
                    listener.onPagar();
                }
            }
        });

        btnCancelar.addActionListener(e -> {
            if (listener != null) {
                listener.onCancelar();
            }
            limpiarPanel();
        });

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 30, 20));
        panelBotones.setBackground(new Color(0xEDEDED));
        panelBotones.add(btnPagar);
        panelBotones.add(btnCancelar);

        add(lblTitulo, BorderLayout.NORTH);
        add(panelContenido, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private JButton crearBoton(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(0x5B4B70));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setPreferredSize(new Dimension(150, 45));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /**
     * Actualiza el panel con los datos de la tarjeta o el ticket
     */
    public void actualizar(TarjetaDTO tarjetaSeleccionada, CompraDTO ticket, String mensaje) {
        System.out.println("DEBUG IU_DatosCompra.actualizar: Tarjeta: " + (tarjetaSeleccionada != null ? tarjetaSeleccionada.getId() : "null"));
        System.out.println("DEBUG IU_DatosCompra.actualizar: Ticket: " + (ticket != null ? "SÍ, pagada: " + ticket.isPagada() : "NO"));
        System.out.println("DEBUG IU_DatosCompra.actualizar: Mensaje: " + mensaje);

        this.tarjetaSeleccionada = tarjetaSeleccionada;
        this.ticket = ticket;

        // Si hay mensaje de error
        if (mensaje != null) {
            System.out.println("DEBUG IU_DatosCompra: Mostrando mensaje: " + mensaje);
            mostrarMensaje(mensaje);
            return;
        }

        // Si hay ticket y está pagado, mostrar ticket
        if (ticket != null) {
            System.out.println("DEBUG IU_DatosCompra: Mostrando ticket");
            mostrarTicket(ticket);
            return;
        }

        // Si hay tarjeta seleccionada, mostrar sus datos
        if (tarjetaSeleccionada != null) {
            System.out.println("DEBUG IU_DatosCompra: Mostrando datos de tarjeta");
            mostrarDatosTarjeta(tarjetaSeleccionada);
            return;
        }

        // Si no hay nada, limpiar el panel
        System.out.println("DEBUG IU_DatosCompra: Limpiando panel");
        limpiarPanel();
    }
    
    private void limpiarPanel() {
        panelContenido.removeAll();
        lblTitulo.setText("Método de pago");
        btnPagar.setText("Pagar");
        btnPagar.setVisible(true);
        btnCancelar.setVisible(true);
        revalidate();
        repaint();
    }

    private void mostrarMensaje(String mensaje) {
        panelContenido.removeAll();
        lblTitulo.setText("Información");
        JLabel lblMensaje = crearLabel(mensaje);
        panelContenido.add(lblMensaje);
        
        btnPagar.setText("Pagar");
        btnPagar.setVisible(false); 
        btnCancelar.setVisible(true);
        
        revalidate();
        repaint();
    }

    private void mostrarDatosTarjeta(TarjetaDTO tarjeta) {
        this.mostrandoTicket = false;
        panelContenido.removeAll();
        lblTitulo.setText("Método de pago");

        JLabel lblBanco = crearLabel("Banco: " + tarjeta.getBancoEmisor());
        JLabel lblCiudad = crearLabel("Ciudad: " + tarjeta.getCiudad());
        JLabel lblNumero = crearLabel("Número: " + tarjeta.getNumero());

        panelContenido.add(lblBanco);
        panelContenido.add(Box.createVerticalStrut(10));
        panelContenido.add(lblCiudad);
        panelContenido.add(Box.createVerticalStrut(10));
        panelContenido.add(lblNumero);

        btnPagar.setText("Pagar");
        btnPagar.setVisible(true);
        btnCancelar.setVisible(true);
        
        revalidate();
        repaint();
    }

    private void mostrarTicket(CompraDTO compra) {
        this.mostrandoTicket = true;
        panelContenido.removeAll();
        lblTitulo.setText("Ticket de compra");

        DecimalFormat df = new DecimalFormat("#,##0.00");

        if (compra.getTarjetaUsada() != null) {
            JLabel lblTarjeta = crearLabel("Tarjeta: " + compra.getTarjetaUsada().getNumero());
            JLabel lblBanco = crearLabel("Banco: " + compra.getTarjetaUsada().getBancoEmisor());
            JLabel lblCiudad = crearLabel("Ciudad: " + compra.getTarjetaUsada().getCiudad());

            panelContenido.add(lblTarjeta);
            panelContenido.add(lblBanco);
            panelContenido.add(lblCiudad);
            panelContenido.add(Box.createVerticalStrut(20));
        }

        // Línea divisoria
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(0x5B4B70));
        panelContenido.add(sep);
        panelContenido.add(Box.createVerticalStrut(10));

        for (ProductoEnCarritoDTO item : compra.getProductos()) {
            double subtotal = item.getSubtotal();

            JLabel lblProducto = crearLabel(item.getProducto().getNombre() + 
                " x" + item.getCantidad() + " - $" + df.format(subtotal));
            panelContenido.add(lblProducto);
        }

        panelContenido.add(Box.createVerticalStrut(10));
        JSeparator sep2 = new JSeparator();
        sep2.setForeground(new Color(0x5B4B70));
        panelContenido.add(sep2);

        JLabel lblTotal = crearLabel("Total: $" + df.format(compra.getTotal()));
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTotal.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        panelContenido.add(lblTotal);

        btnPagar.setText("Cerrar");
        btnPagar.setVisible(true);
        btnCancelar.setVisible(false); 

        btnPagar.addActionListener(e -> {
            if (listener != null) {
                listener.onNuevaCompra();
            }
        });

        revalidate();
        repaint();
    }

    private void limpiarTodoParaNuevaCompra() {
        limpiarPanel();

        if (listener != null) {
            listener.onCancelar();
        }
    }

    private JLabel crearLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lbl.setForeground(new Color(0x1B1B1B));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1018, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 328, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
