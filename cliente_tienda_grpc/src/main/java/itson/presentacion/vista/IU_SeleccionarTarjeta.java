package itson.presentacion.vista;

import itson.entidades.DTOs.TarjetaDTO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class IU_SeleccionarTarjeta extends JDialog {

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

    public IU_SeleccionarTarjeta(Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    public void setListener(TarjetaListener listener) {
        this.listener = listener;
    }

    private void initComponents() {
        setTitle("Seleccionar Tarjeta");
        setLayout(new BorderLayout());
        setBackground(new Color(0xF3F3F3));
        setPreferredSize(new Dimension(1253, 736));
        setResizable(false);
        
        // Centrar el diálogo
        setLocationRelativeTo(getParent());

        JLabel lblTitulo = new JLabel("Mis tarjetas", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(0x1B1B1B));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Panel central para las tarjetas
        panelTarjetas = new JPanel();
        panelTarjetas.setLayout(new BoxLayout(panelTarjetas, BoxLayout.Y_AXIS));
        panelTarjetas.setBackground(new Color(0xF3F3F3));

        grupoTarjetas = new ButtonGroup();

        JScrollPane scroll = new JScrollPane(panelTarjetas);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        scroll.setBackground(new Color(0xF3F3F3));
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        // Panel botones inferiores
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.X_AXIS));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));
        panelBotones.setBackground(new Color(0xF3F3F3));

        btnCancelar = crearBoton("Cancelar");
        btnConfirmar = crearBoton("Confirmar");

        btnCancelar.addActionListener(e -> {
            if (listener != null) listener.onCancelar();
            dispose(); // Cerrar el diálogo
        });

        btnConfirmar.addActionListener(e -> {
            if (listener != null && tarjetaSeleccionada != null) {
                listener.onConfirmar(tarjetaSeleccionada);
                dispose(); // Cerrar el diálogo después de confirmar
            }
        });

        panelBotones.add(Box.createHorizontalGlue());
        panelBotones.add(btnCancelar);
        panelBotones.add(Box.createHorizontalStrut(20));
        panelBotones.add(btnConfirmar);
        panelBotones.add(Box.createHorizontalGlue());

        add(lblTitulo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Manejar el cierre de la ventana 
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (listener != null) {
                    listener.onCancelar();
                }
            }
        });

        pack();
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
     * Muestra las tarjetas en el diálogo
     */
    public void mostrarTarjetas(List<TarjetaDTO> tarjetas) {
        panelTarjetas.removeAll();
        grupoTarjetas = new ButtonGroup();
        tarjetaSeleccionada = null;

        if (tarjetas != null && !tarjetas.isEmpty()) {
            for (TarjetaDTO t : tarjetas) {
                JPanel tarjetaPanel = crearPanelTarjeta(t);
                panelTarjetas.add(tarjetaPanel);
                panelTarjetas.add(Box.createVerticalStrut(10));
            }
        } else {
            JLabel lblSinTarjetas = new JLabel("No hay tarjetas disponibles", SwingConstants.CENTER);
            lblSinTarjetas.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            lblSinTarjetas.setForeground(Color.GRAY);
            panelTarjetas.add(lblSinTarjetas);
        }

        panelTarjetas.revalidate();
        panelTarjetas.repaint();
        
        // Centrar después de actualizar el contenido y antes de hacer visible
        centrarDialogo();
    }

    private void centrarDialogo() {
        // Esperar a que el diálogo tenga su tamaño final
        SwingUtilities.invokeLater(() -> {
            setLocationRelativeTo(getParent());
        });
    }

    // También sobrescribe setVisible para asegurar el centrado
    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            centrarDialogo();
        }
        super.setVisible(visible);
    }

    private JPanel crearPanelTarjeta(TarjetaDTO tarjeta) {
        String numero = tarjeta.getNumero();
        String ultimos = numero.substring(numero.length() - 4);
        
        JRadioButton radio = new JRadioButton("**** **** **** " + ultimos + " - " + tarjeta.getBancoEmisor());
        radio.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        radio.setForeground(new Color(0x1B1B1B));
        radio.setBackground(new Color(0xF3F3F3));
        radio.setFocusPainted(false);
        radio.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        radio.addActionListener(e -> {
            tarjetaSeleccionada = tarjeta.getId();
            if (listener != null) {
                listener.onSeleccionarTarjeta(tarjetaSeleccionada);
                System.out.println("Tarjeta seleccionada: " + tarjetaSeleccionada);
            }
        });

        grupoTarjetas.add(radio);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setOpaque(false);
        contenedor.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        contenedor.add(radio, BorderLayout.CENTER);

        JSeparator sep = new JSeparator(SwingConstants.HORIZONTAL);
        sep.setForeground(new Color(0xCCCCCC));
        contenedor.add(sep, BorderLayout.SOUTH);

        return contenedor;
    }
}