package itson.vista;

import itson.entidades.Inventario;
import itson.entidades.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class IU_Servidor extends JFrame {

    private static final Color BG_DARK = new Color(0x1E1E2E);
    private static final Color BG_PANEL = new Color(0x2A2A3E);
    private static final Color ACCENT = new Color(0x7C5CBF);
    private static final Color TEXT_LIGHT = new Color(0xE4E4E4);
    private static final Color TEXT_GRAY = new Color(0x9999AA);
    private static final Color SUCCESS = new Color(0x4CAF50);
    private static final Color ERROR = new Color(0xF44336);
    private static final Color WARNING = new Color(0xFF9800);

    private DefaultTableModel modeloTabla;
    private JTextArea areaLog;
    private JLabel lblEstado;
    private JButton btnReset;

    private final Inventario inventario = Inventario.get();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");

    public IU_Servidor() {
        initUI();
    }

    private void initUI() {
        setTitle("Servidor – Tienda de Libros");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout(10, 10));

        add(crearHeader(), BorderLayout.NORTH);
        add(crearCentro(), BorderLayout.CENTER);
        add(crearFooter(), BorderLayout.SOUTH);
    }

    private JPanel crearHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(ACCENT);
        p.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel titulo = new JLabel("Servidor – Tienda de Libros  |  Puerto 9090");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);

        lblEstado = new JLabel("⚡ En línea");
        lblEstado.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblEstado.setForeground(new Color(0xA5FFB5));

        p.add(titulo, BorderLayout.WEST);
        p.add(lblEstado, BorderLayout.EAST);
        return p;
    }

    private JSplitPane crearCentro() {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                crearPanelInventario(),
                crearPanelLog());
        split.setDividerLocation(480);
        split.setBackground(BG_DARK);
        split.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        return split;
    }

    private JPanel crearPanelInventario() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(BG_DARK);

        // Encabezado
        JLabel lbl = new JLabel("Inventario en tiempo real");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setForeground(TEXT_LIGHT);

        // Botón reset
        btnReset = new JButton("Restablecer stock");
        btnReset.setBackground(new Color(0x5B4B70));
        btnReset.setForeground(Color.WHITE);
        btnReset.setFocusPainted(false);
        btnReset.setBorderPainted(false);
        btnReset.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnReset.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnReset.addActionListener(e -> {
            inventario.reset();
            actualizarInventario();
            agregarLog("Inventario restablecido a 10 unidades por producto");
        });

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(BG_DARK);
        topBar.add(lbl, BorderLayout.WEST);
        topBar.add(btnReset, BorderLayout.EAST);

        // Tabla
        String[] cols = {"ID", "Producto", "Autor", "Precio", "Stock"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        JTable tabla = new JTable(modeloTabla);
        tabla.setBackground(BG_PANEL);
        tabla.setForeground(TEXT_LIGHT);
        tabla.setGridColor(new Color(0x3A3A5A));
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.getTableHeader().setBackground(ACCENT);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.setRowHeight(30);
        tabla.setSelectionBackground(new Color(0x5B4B70));
        tabla.setSelectionForeground(Color.WHITE);

        tabla.getColumnModel().getColumn(4).setCellRenderer((t, val, sel, foc, row, col) -> {
            JLabel cell = new JLabel(String.valueOf(val), SwingConstants.CENTER);
            cell.setOpaque(true);
            int stock = (int) val;
            if (stock == 0) {
                cell.setBackground(new Color(0x5A1A1A));
            } else if (stock <= 2) {
                cell.setBackground(new Color(0x5A3A1A));
            } else {
                cell.setBackground(sel ? new Color(0x5B4B70) : BG_PANEL);
            }
            cell.setForeground(stock == 0 ? ERROR : stock <= 2 ? WARNING : TEXT_LIGHT);
            cell.setFont(new Font("Segoe UI", Font.BOLD, 13));
            return cell;
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.getViewport().setBackground(BG_PANEL);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(0x3A3A5A)));

        panel.add(topBar, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        actualizarInventario();
        return panel;
    }

    private JPanel crearPanelLog() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(BG_DARK);

        JLabel lbl = new JLabel("Registro de actividad");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setForeground(TEXT_LIGHT);

        JButton btnLimpiar = new JButton("Limpiar log");
        btnLimpiar.setBackground(new Color(0x3A3A5A));
        btnLimpiar.setForeground(TEXT_GRAY);
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.setBorderPainted(false);
        btnLimpiar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnLimpiar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLimpiar.addActionListener(e -> areaLog.setText(""));

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(BG_DARK);
        topBar.add(lbl, BorderLayout.WEST);
        topBar.add(btnLimpiar, BorderLayout.EAST);

        areaLog = new JTextArea();
        areaLog.setEditable(false);
        areaLog.setBackground(BG_PANEL);
        areaLog.setForeground(TEXT_LIGHT);
        areaLog.setFont(new Font("Consolas", Font.PLAIN, 12));
        areaLog.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        areaLog.setLineWrap(true);
        areaLog.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaLog);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(0x3A3A5A)));
        scroll.getViewport().setBackground(BG_PANEL);

        panel.add(topBar, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearFooter() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.setBackground(BG_DARK);
        p.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        JLabel hint = new JLabel("Stock en rojo = agotado  |  Stock en naranja = ≤ 2 unidades");
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        hint.setForeground(TEXT_GRAY);
        p.add(hint);
        return p;
    }

    // Métodos públicos para actualizar la GUI 
    public void actualizarInventario() {
        modeloTabla.setRowCount(0);
        Map<String, Producto> catalogo = inventario.getCatalogo();
        Map<String, Integer> stock = inventario.getStock();

        for (Map.Entry<String, Producto> e : catalogo.entrySet()) {
            Producto p = e.getValue();
            modeloTabla.addRow(new Object[]{
                p.getId(),
                p.getNombre(),
                p.getAutor(),
                String.format("$%.2f", p.getPrecio()),
                stock.getOrDefault(p.getId(), 0)
            });
        }
    }

    public void agregarLog(String mensaje) {
        String hora = LocalTime.now().format(fmt);
        areaLog.append("[" + hora + "] " + mensaje + "\n");
        areaLog.setCaretPosition(areaLog.getDocument().getLength());
    }

    public void setEstado(String texto, Color color) {
        lblEstado.setText(texto);
        lblEstado.setForeground(color);
    }
}
