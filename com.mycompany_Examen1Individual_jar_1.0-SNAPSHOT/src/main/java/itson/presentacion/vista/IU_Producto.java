/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package itson.presentacion.vista;

import itson.entidades.DTOs.ProductoDTO;
import itson.entidades.Producto;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class IU_Producto extends JPanel {

    public interface ProductoListener {
        void onAgregarProducto(String productoId); // Cambiado de int a String
    }

    private ProductoListener listener;

    public IU_Producto() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(0x1B1B1B));
    }

    public void setListener(ProductoListener listener) {
        this.listener = listener;
    }

    public void mostrarProductos(List<ProductoDTO> productos) {
        removeAll();

        for (ProductoDTO p : productos) {
            JPanel panelProducto = crearPanelProducto(p);
            add(panelProducto);
            add(Box.createVerticalStrut(10));
        }

        revalidate();
        repaint();
    }

    private JPanel crearPanelProducto(ProductoDTO producto) {
        JPanel panel = new JPanel(new BorderLayout(20, 0));
        panel.setPreferredSize(new Dimension(909, 226));
        panel.setMaximumSize(new Dimension(909, 226));
        panel.setBackground(new Color(0x1B1B1B));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Imagen (placeholder)
        JLabel lblImagen = new JLabel();
        lblImagen.setPreferredSize(new Dimension(140, 200));
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagen.setOpaque(true);
        lblImagen.setBackground(new Color(0x2E2E2E));
        lblImagen.setBorder(BorderFactory.createLineBorder(new Color(0x3C3C3C)));

        // Información
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);

        JLabel lblNombre = new JLabel(producto.getNombre());
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblNombre.setForeground(new Color(0xE4E4E4));

        JLabel lblAutor = new JLabel("Autor: " + producto.getAutor());
        lblAutor.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblAutor.setForeground(new Color(0xE4E4E4));

        JLabel lblPrecio = new JLabel(String.format("$%.2f", producto.getCosto()));
        lblPrecio.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblPrecio.setForeground(new Color(0xE4E4E4));

        infoPanel.add(lblNombre);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(lblAutor);
        infoPanel.add(Box.createVerticalGlue());
        infoPanel.add(lblPrecio);

        // Botón
        JButton btnAgregar = new JButton("Agregar al carrito");
        btnAgregar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAgregar.setBackground(new Color(0x5B4B70));
        btnAgregar.setForeground(new Color(0xE4E4E4));
        btnAgregar.setFocusPainted(false);
        btnAgregar.setBorderPainted(false);
        btnAgregar.setPreferredSize(new Dimension(160, 40));
        btnAgregar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnAgregar.addActionListener(e -> {
            if (listener != null) {
                listener.onAgregarProducto(producto.getId()); 
            }
        });

        JPanel botonPanel = new JPanel(new GridBagLayout());
        botonPanel.setOpaque(false);
        botonPanel.add(btnAgregar);

        panel.add(lblImagen, BorderLayout.WEST);
        panel.add(infoPanel, BorderLayout.CENTER);
        panel.add(botonPanel, BorderLayout.EAST);

        return panel;
    }
}