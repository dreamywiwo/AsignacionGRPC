package itson.presentacion.vista;

import itson.entidades.DTOs.CarritoDTO;
import itson.entidades.DTOs.ItemCarritoDTO;
import itson.entidades.DTOs.ProductoDTO;
import itson.presentacion.control.ControlCliente;
import itson.presentacion.modelo.IObserver;
import itson.presentacion.modelo.ModeloCliente;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Ventana principal del cliente.
 * Panel izquierdo: catálogo de productos (obtenido del servidor via gRPC)
 * Panel derecho:   carrito de compras
 * Panel inferior:  mensajes de éxito/error con color
 */
public class IU_Cliente extends JFrame implements IObserver {

    // ── Colores ───────────────────────────────────────────────────────────────
    private static final Color BG_DARK   = new Color(0x1B1B1B);
    private static final Color BG_PANEL  = new Color(0x2C2C2C);
    private static final Color ACCENT    = new Color(0x5B4B70);
    private static final Color TEXT      = new Color(0xE4E4E4);
    private static final Color SUCCESS   = new Color(0x2E7D32);
    private static final Color ERROR_CLR = new Color(0xB71C1C);

    // ── Componentes ───────────────────────────────────────────────────────────
    private JPanel panelCatalogo;
    private JPanel panelCarrito;
    private JPanel panelMensaje;
    private JLabel lblMensaje;
    private JLabel lblTotal;
    private JButton btnEnviar;
    private JButton btnCargar;
    private JLabel lblCargando;

    private final ControlCliente control;
    private final String nombreCliente;

    public IU_Cliente(ControlCliente control, String nombreCliente) {
        this.control = control;
        this.nombreCliente = nombreCliente;
        initUI();
    }

    // ── Construcción UI ───────────────────────────────────────────────────────

    private void initUI() {
        setTitle("🛒 Cliente: " + nombreCliente + " – Tienda de Libros");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout(0, 0));

        add(crearHeader(),   BorderLayout.NORTH);
        add(crearCentro(),   BorderLayout.CENTER);
        add(crearFooter(),   BorderLayout.SOUTH);
    }

    private JPanel crearHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(ACCENT);
        p.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel titulo = new JLabel("📚 Tienda de Libros  –  " + nombreCliente);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);

        btnCargar = estilizarBoton(new JButton("↻ Cargar catálogo"), new Color(0x4A3B60));
        btnCargar.addActionListener(e -> control.clickCargarCatalogo());

        p.add(titulo,    BorderLayout.WEST);
        p.add(btnCargar, BorderLayout.EAST);
        return p;
    }

    private JSplitPane crearCentro() {
        // Panel catálogo (izquierda)
        JPanel wrapCatalogo = new JPanel(new BorderLayout(0, 6));
        wrapCatalogo.setBackground(BG_DARK);
        wrapCatalogo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 5));

        JLabel lblCat = new JLabel("Catálogo de productos");
        lblCat.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblCat.setForeground(TEXT);

        lblCargando = new JLabel("Haz clic en 'Cargar catálogo' para comenzar.");
        lblCargando.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblCargando.setForeground(new Color(0x999999));

        panelCatalogo = new JPanel();
        panelCatalogo.setLayout(new BoxLayout(panelCatalogo, BoxLayout.Y_AXIS));
        panelCatalogo.setBackground(BG_DARK);

        JScrollPane scrollCat = new JScrollPane(panelCatalogo);
        scrollCat.setBorder(null);
        scrollCat.getViewport().setBackground(BG_DARK);
        scrollCat.getVerticalScrollBar().setUnitIncrement(16);

        JPanel topCat = new JPanel(new BorderLayout());
        topCat.setBackground(BG_DARK);
        topCat.add(lblCat,      BorderLayout.WEST);
        topCat.add(lblCargando, BorderLayout.EAST);

        wrapCatalogo.add(topCat,    BorderLayout.NORTH);
        wrapCatalogo.add(scrollCat, BorderLayout.CENTER);

        // Panel carrito (derecha)
        JPanel wrapCarrito = new JPanel(new BorderLayout(0, 6));
        wrapCarrito.setBackground(BG_DARK);
        wrapCarrito.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 10));

        JLabel lblCart = new JLabel("🛒 Carrito");
        lblCart.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblCart.setForeground(TEXT);

        panelCarrito = new JPanel();
        panelCarrito.setLayout(new BoxLayout(panelCarrito, BoxLayout.Y_AXIS));
        panelCarrito.setBackground(BG_PANEL);
        panelCarrito.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollCart = new JScrollPane(panelCarrito);
        scrollCart.setBorder(BorderFactory.createLineBorder(new Color(0x3A3A3A)));
        scrollCart.getViewport().setBackground(BG_PANEL);
        scrollCart.getVerticalScrollBar().setUnitIncrement(16);

        lblTotal = new JLabel("Total: $0.00");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTotal.setForeground(TEXT);

        btnEnviar = estilizarBoton(new JButton("Enviar pedido al servidor"), ACCENT);
        btnEnviar.setEnabled(false);
        btnEnviar.addActionListener(e -> control.clickEnviarCarrito());

        JPanel footCart = new JPanel(new BorderLayout(10, 0));
        footCart.setBackground(BG_DARK);
        footCart.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        footCart.add(lblTotal, BorderLayout.WEST);
        footCart.add(btnEnviar, BorderLayout.EAST);

        wrapCarrito.add(lblCart,    BorderLayout.NORTH);
        wrapCarrito.add(scrollCart, BorderLayout.CENTER);
        wrapCarrito.add(footCart,   BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, wrapCatalogo, wrapCarrito);
        split.setDividerLocation(620);
        split.setBackground(BG_DARK);
        split.setBorder(null);
        return split;
    }

    private JPanel crearFooter() {
        panelMensaje = new JPanel(new BorderLayout());
        panelMensaje.setBackground(BG_DARK);
        panelMensaje.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        panelMensaje.setVisible(false);

        lblMensaje = new JLabel();
        lblMensaje.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblMensaje.setForeground(Color.WHITE);
        lblMensaje.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));

        JButton btnCerrar = estilizarBoton(new JButton("✕"), new Color(0x444444));
        btnCerrar.setPreferredSize(new Dimension(40, 40));
        btnCerrar.addActionListener(e -> control.clickCerrarMensaje());

        panelMensaje.add(lblMensaje, BorderLayout.CENTER);
        panelMensaje.add(btnCerrar,  BorderLayout.EAST);
        return panelMensaje;
    }

    // ── Observer update ───────────────────────────────────────────────────────

    @Override
    public void update(ModeloCliente modelo) {
        // Catálogo
        if (modelo.isCargando()) {
            lblCargando.setText("⏳ Cargando…");
            panelCatalogo.removeAll();
        } else {
            List<ProductoDTO> cat = modelo.getCatalogo();
            if (cat.isEmpty()) {
                lblCargando.setText("Sin productos");
            } else {
                lblCargando.setText(cat.size() + " productos");
                renderCatalogo(cat);
            }
        }

        // Carrito
        renderCarrito(modelo.getCarrito());

        // Botón enviar
        btnEnviar.setEnabled(!modelo.getCarrito().isEmpty() && !modelo.isCargando());

        // Mensaje
        String msg = modelo.getMensaje();
        if (msg != null) {
            mostrarMensaje(msg, modelo.isExito());
        } else {
            panelMensaje.setVisible(false);
        }

        revalidate();
        repaint();
    }

    // ── Render catálogo ───────────────────────────────────────────────────────

    private void renderCatalogo(List<ProductoDTO> productos) {
        panelCatalogo.removeAll();
        for (ProductoDTO p : productos) {
            panelCatalogo.add(crearFilaProducto(p));
            panelCatalogo.add(Box.createVerticalStrut(8));
        }
    }

    private JPanel crearFilaProducto(ProductoDTO p) {
        JPanel row = new JPanel(new BorderLayout(15, 0));
        row.setBackground(BG_PANEL);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0x3C3C3C)),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        // Icono libro
        JLabel ico = new JLabel("📖");
        ico.setFont(new Font("Segoe UI", Font.PLAIN, 32));

        // Info
        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

        JLabel lblN = new JLabel(p.getNombre());
        lblN.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblN.setForeground(TEXT);

        JLabel lblA = new JLabel(p.getAutor());
        lblA.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblA.setForeground(new Color(0xAAAAAA));

        JLabel lblP = new JLabel(String.format("$%.2f", p.getPrecio()));
        lblP.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblP.setForeground(new Color(0xA7C7FF));

        info.add(lblN);
        info.add(Box.createVerticalStrut(3));
        info.add(lblA);
        info.add(Box.createVerticalStrut(3));
        info.add(lblP);

        // Botón
        JButton btn = estilizarBoton(new JButton("+ Agregar"), ACCENT);
        btn.setPreferredSize(new Dimension(120, 38));
        btn.addActionListener(e -> control.clickAgregarAlCarrito(p.getId()));

        row.add(ico,  BorderLayout.WEST);
        row.add(info, BorderLayout.CENTER);
        row.add(btn,  BorderLayout.EAST);
        return row;
    }

    // ── Render carrito ────────────────────────────────────────────────────────

    private void renderCarrito(CarritoDTO carrito) {
        panelCarrito.removeAll();

        if (carrito.isEmpty()) {
            JLabel vacio = new JLabel("El carrito está vacío.");
            vacio.setFont(new Font("Segoe UI", Font.ITALIC, 14));
            vacio.setForeground(new Color(0x888888));
            vacio.setAlignmentX(Component.CENTER_ALIGNMENT);
            panelCarrito.add(Box.createVerticalStrut(20));
            panelCarrito.add(vacio);
        } else {
            for (ItemCarritoDTO item : carrito.getItems()) {
                panelCarrito.add(crearFilaCarrito(item));
                panelCarrito.add(Box.createVerticalStrut(6));
            }
        }

        lblTotal.setText(String.format("Total: $%.2f", carrito.getTotal()));
        panelCarrito.revalidate();
        panelCarrito.repaint();
    }

    private JPanel crearFilaCarrito(ItemCarritoDTO item) {
        JPanel row = new JPanel(new BorderLayout(8, 0));
        row.setBackground(new Color(0x363636));
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0x444444)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        JLabel lblN = new JLabel(item.getProducto().getNombre());
        lblN.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblN.setForeground(TEXT);

        JLabel lblSub = new JLabel(String.format("$%.2f", item.getSubtotal()));
        lblSub.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSub.setForeground(new Color(0xA7C7FF));

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.add(lblN);
        info.add(Box.createVerticalStrut(4));
        info.add(lblSub);

        // Controles de cantidad
        JButton btnM = miniBoton("−");
        JButton btnP = miniBoton("+");
        JLabel  lblC = new JLabel(String.valueOf(item.getCantidad()), SwingConstants.CENTER);
        lblC.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblC.setForeground(TEXT);
        lblC.setPreferredSize(new Dimension(30, 25));

        btnM.addActionListener(e -> control.clickDecrementar(item.getProducto().getId()));
        btnP.addActionListener(e -> control.clickIncrementar(item.getProducto().getId()));

        JPanel ctrl = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        ctrl.setOpaque(false);
        ctrl.add(btnM);
        ctrl.add(lblC);
        ctrl.add(btnP);

        row.add(info, BorderLayout.CENTER);
        row.add(ctrl, BorderLayout.EAST);
        return row;
    }

    // ── Mensaje éxito/error ───────────────────────────────────────────────────

    private void mostrarMensaje(String texto, boolean exito) {
        panelMensaje.setBackground(exito ? SUCCESS : ERROR_CLR);
        lblMensaje.setText("<html>" + texto.replace("\n", "<br>") + "</html>");
        panelMensaje.setVisible(true);
    }

    // ── Utilidades ────────────────────────────────────────────────────────────

    private JButton estilizarBoton(JButton b, Color bg) {
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton miniBoton(String txt) {
        JButton b = new JButton(txt);
        b.setBackground(ACCENT);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setPreferredSize(new Dimension(30, 25));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
}
