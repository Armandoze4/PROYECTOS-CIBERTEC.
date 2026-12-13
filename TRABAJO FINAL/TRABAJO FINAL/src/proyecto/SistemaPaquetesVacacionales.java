package proyecto;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class SistemaPaquetesVacacionales extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    // Componentes declarados como atributos para que el equipo los use en los cálculos
    private JComboBox<String> cboDestino;
    private JTextField txtFecha;
    private JSpinner spnAdultos;
    private JSpinner spnNinos;
    private JComboBox<String> cboHotel;
    private JComboBox<String> cboTransporte;
    private JComboBox<String> cboFinanciamiento;
    private JButton btnCalcular;
    private JButton btnLimpiar;
    private JTextArea txtResultado;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    SistemaPaquetesVacacionales frame = new SistemaPaquetesVacacionales();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public SistemaPaquetesVacacionales() {
        setTitle("Sistema de Paquetes Vacacionales - GRUPO 8");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 520, 560);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Título
        JLabel lblTitulo = new JLabel("SISTEMA DE PAQUETES VACACIONALES - GRUPO 8");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitulo.setBounds(20, 15, 464, 25);
        contentPane.add(lblTitulo);

        // Destino
        JLabel lblDestino = new JLabel("Destino:");
        lblDestino.setBounds(30, 55, 160, 20);
        contentPane.add(lblDestino);

        cboDestino = new JComboBox<String>();
        cboDestino.setModel(new DefaultComboBoxModel<String>(new String[] {
            "Cusco", "Arequipa", "Piura", "Punta Cana", "Cancún"
        }));
        cboDestino.setBounds(210, 55, 250, 22);
        contentPane.add(cboDestino);

        // Fecha
        JLabel lblFecha = new JLabel("Fecha (DD/MM/AAAA):");
        lblFecha.setBounds(30, 90, 160, 20);
        contentPane.add(lblFecha);

        txtFecha = new JTextField();
        txtFecha.setBounds(210, 90, 250, 22);
        contentPane.add(txtFecha);
        txtFecha.setColumns(10);

        // Cantidad de adultos
        JLabel lblAdultos = new JLabel("Cantidad de adultos:");
        lblAdultos.setBounds(30, 125, 160, 20);
        contentPane.add(lblAdultos);

        spnAdultos = new JSpinner();
        spnAdultos.setModel(new SpinnerNumberModel(1, 1, 20, 1));
        spnAdultos.setBounds(210, 125, 80, 22);
        contentPane.add(spnAdultos);

        // Cantidad de niños
        JLabel lblNinos = new JLabel("Cantidad de niños:");
        lblNinos.setBounds(30, 160, 160, 20);
        contentPane.add(lblNinos);

        spnNinos = new JSpinner();
        spnNinos.setModel(new SpinnerNumberModel(0, 0, 20, 1));
        spnNinos.setBounds(210, 160, 80, 22);
        contentPane.add(spnNinos);

        // Hotel
        JLabel lblHotel = new JLabel("Hotel:");
        lblHotel.setBounds(30, 195, 160, 20);
        contentPane.add(lblHotel);

        cboHotel = new JComboBox<String>();
        cboHotel.setModel(new DefaultComboBoxModel<String>(new String[] {
            "3 Estrellas", "4 Estrellas", "5 Estrellas"
        }));
        cboHotel.setBounds(210, 195, 250, 22);
        contentPane.add(cboHotel);

        // Medio de transporte
        JLabel lblTransporte = new JLabel("Medio de transporte:");
        lblTransporte.setBounds(30, 230, 160, 20);
        contentPane.add(lblTransporte);

        cboTransporte = new JComboBox<String>();
        cboTransporte.setModel(new DefaultComboBoxModel<String>(new String[] {
            "Avión", "Bus Turístico"
        }));
        cboTransporte.setBounds(210, 230, 250, 22);
        contentPane.add(cboTransporte);

        // Plan de financiamiento
        JLabel lblFinanciamiento = new JLabel("Plan de financiamiento:");
        lblFinanciamiento.setBounds(30, 265, 160, 20);
        contentPane.add(lblFinanciamiento);

        cboFinanciamiento = new JComboBox<String>();
        cboFinanciamiento.setModel(new DefaultComboBoxModel<String>(new String[] {
            "Al Contado", "3 Cuotas", "6 Cuotas", "12 Cuotas"
        }));
        cboFinanciamiento.setBounds(210, 265, 250, 22);
        contentPane.add(cboFinanciamiento);

        // Botones
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(110, 310, 120, 30);
        contentPane.add(btnCalcular);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(260, 310, 120, 30);
        contentPane.add(btnLimpiar);

        // Área de resultado (para que el siguiente compañero muestre los cálculos)
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(30, 360, 440, 140);
        contentPane.add(scrollPane);

        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        scrollPane.setViewportView(txtResultado);
    }
}