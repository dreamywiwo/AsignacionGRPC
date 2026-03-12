/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package itson.presentacion.vista;

import itson.entidades.DTOs.TarjetaDTO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

/**
 *
 * @author Dana Chavez
 */
public class IU_Tarjeta extends javax.swing.JPanel {


    public interface TarjetaListener {
        void onSeleccionarTarjeta(String tarjetaId);
        void onCancelar();
        void onConfirmar(String tarjetaId);
    }

    private TarjetaListener listener;
    private ButtonGroup grupoTarjetas;
    private JPanel panelTarjetas;
    private JButton btnCancelar;
    private JButton btnConfirmar;
    private String tarjetaSeleccionada;

    public IU_Tarjeta() {
        initComponents();
        initCustomComponents();
    }

    public void setListener(TarjetaListener listener) {
        this.listener = listener;
    }

    private void initCustomComponents() {
        setLayout(new BorderLayout());
        setBackground(new Color(0xF3F3F3));

        JLabel lblTitulo = new JLabel("Mis tarjetas");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(0x1B1B1B));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 0));

        // Panel central para las tarjetas
        panelTarjetas = new JPanel();
        panelTarjetas.setLayout(new BoxLayout(panelTarjetas, BoxLayout.Y_AXIS));
        panelTarjetas.setBackground(new Color(0xF3F3F3));

        grupoTarjetas = new ButtonGroup();

        JScrollPane scroll = new JScrollPane(panelTarjetas);
        scroll.setBorder(null);
        scroll.setBackground(new Color(0xF3F3F3));
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        // Panel botones inferiores
        JPanel panelBotones = new JPanel(new BorderLayout());
        panelBotones.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelBotones.setBackground(new Color(0xF3F3F3));

        btnCancelar = crearBoton("Cancelar");
        btnConfirmar = crearBoton("Confirmar");

        btnCancelar.addActionListener(e -> {
            if (listener != null) listener.onCancelar();
        });

        btnConfirmar.addActionListener(e -> {
            if (listener != null && tarjetaSeleccionada != null)
                listener.onConfirmar(tarjetaSeleccionada);
        });

        panelBotones.add(btnCancelar, BorderLayout.WEST);
        panelBotones.add(btnConfirmar, BorderLayout.EAST);

        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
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
     * Pinta las tarjetas recibidas 
     */
    public void actualizar(List<TarjetaDTO> tarjetas) {
        panelTarjetas.removeAll();
        grupoTarjetas = new ButtonGroup();

        if (tarjetas != null) {
            for (TarjetaDTO t : tarjetas) {
                JRadioButton radio = crearRadioTarjeta(t);
                panelTarjetas.add(radio);
                panelTarjetas.add(Box.createVerticalStrut(10));
                grupoTarjetas.add(radio);
            }
        }

        revalidate();
        repaint();
    }

    private JRadioButton crearRadioTarjeta(TarjetaDTO tarjeta) {
        String numero = tarjeta.getNumero();
        String ultimos = numero.substring(numero.length() - 4);
        
        JRadioButton radio = new JRadioButton("**** **** **** " + ultimos);
        radio.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        radio.setForeground(new Color(0x1B1B1B));
        radio.setBackground(new Color(0xF3F3F3));
        radio.setFocusPainted(false);
        radio.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        radio.addActionListener(e -> {
            tarjetaSeleccionada = tarjeta.getId();
            System.out.println("Tarjeta seleccionada (internamente): " + tarjetaSeleccionada);
        });

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setOpaque(false);
        contenedor.add(radio, BorderLayout.CENTER);

        JSeparator sep = new JSeparator(SwingConstants.HORIZONTAL);
        sep.setForeground(new Color(0x1B1B1B));
        contenedor.add(sep, BorderLayout.SOUTH);

        return radio; 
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
            .addGap(0, 1253, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 736, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
