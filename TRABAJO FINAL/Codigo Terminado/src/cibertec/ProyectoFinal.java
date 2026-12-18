	package cibertec;

import java.awt.EventQueue;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;


public class ProyectoFinal extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnCalcular;
	private JLabel lblSistemaDePaquetes;
	private JLabel lblElaboradoPorEl;
	private JLabel lblDestino;
	private JLabel lblFecha;
	private JLabel lblAdultos;
	private JLabel lblNinos;
	private JLabel lblHotel;
	private JLabel lblTransporte;
	private JLabel lblFinanciamiento;
	private JComboBox<String> cboDestino;
	private JTextField textFecha;
	private JSpinner spnAdultos;
	private JSpinner spnNinos;
	private JComboBox<String> cboHotel;
	private JComboBox<String> cboTransporte;
	private JComboBox<String> cboFinanciamiento;
	private JTextArea txtResultado;
	private JScrollPane scrollPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProyectoFinal frame = new ProyectoFinal();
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
	public ProyectoFinal() {
		setTitle("Sistema de Paquetes Vacacionales");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 520, 560);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		btnCalcular = new JButton("Calcular");
		btnCalcular.addActionListener(this);
		
		lblSistemaDePaquetes = new JLabel("SISTEMA DE PAQUETES VACACIONALES");
		lblSistemaDePaquetes.setHorizontalAlignment(SwingConstants.CENTER);
		lblSistemaDePaquetes.setFont(new Font("Tahoma", Font.BOLD, 16));
		
		lblElaboradoPorEl = new JLabel("Elaborado por el GRUPO 8");
		lblElaboradoPorEl.setHorizontalAlignment(SwingConstants.CENTER);
		lblElaboradoPorEl.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		lblDestino = new JLabel("Destino:");
		
		lblFecha = new JLabel("Fecha (DD/MM/AAAA):");
		
		lblAdultos = new JLabel("Cantidad de adultos:");
		
		lblNinos = new JLabel("Cantidad de niños:");
		
		lblHotel = new JLabel("Hotel:");
		
		lblTransporte = new JLabel("Medio de transporte:");
		
		lblFinanciamiento = new JLabel("Plan de financiamiento:");
		
		cboDestino = new JComboBox<String>();
		cboDestino.setModel(new DefaultComboBoxModel(new String[] {"Cusco", "Arequipa", "Piura", "Punta Cana", "Cancún"}));
		
		textFecha = new JTextField();
		textFecha.setColumns(10);
		
		spnAdultos = new JSpinner();
		spnAdultos.setModel(new SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
		
		spnNinos = new JSpinner();
		
		cboHotel = new JComboBox<String>();
		cboHotel.setModel(new DefaultComboBoxModel(new String[] {"3 Estrellas", "4 Estrellas", "5 Estrellas"}));
		
		cboTransporte = new JComboBox<String>();
		cboTransporte.setModel(new DefaultComboBoxModel(new String[] {"Avión", "Bus Turístico"}));
		
		cboFinanciamiento = new JComboBox<String>();
		cboFinanciamiento.setModel(new DefaultComboBoxModel(new String[] {"Al Contado", "3 Cuotas", "6 Cuotas", "12 Cuotas"}));
		
		scrollPane = new JScrollPane();
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(Alignment.TRAILING, gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_contentPane.createSequentialGroup()
									.addComponent(lblNinos, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(spnNinos, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_contentPane.createSequentialGroup()
									.addComponent(lblAdultos, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED)
									.addComponent(spnAdultos, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_contentPane.createSequentialGroup()
									.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_contentPane.createSequentialGroup()
											.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
												.addComponent(lblFinanciamiento, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE)
												.addComponent(lblTransporte, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE))
											.addPreferredGap(ComponentPlacement.RELATED)
											.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
												.addComponent(cboFinanciamiento, 0, 138, Short.MAX_VALUE)
												.addComponent(cboTransporte, 0, 138, Short.MAX_VALUE)))
										.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
											.addGroup(gl_contentPane.createSequentialGroup()
												.addComponent(lblHotel, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE)
												.addPreferredGap(ComponentPlacement.RELATED)
												.addComponent(cboHotel, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
											.addGroup(gl_contentPane.createSequentialGroup()
												.addComponent(lblFecha, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE)
												.addPreferredGap(ComponentPlacement.RELATED)
												.addComponent(textFecha))
											.addGroup(gl_contentPane.createSequentialGroup()
												.addComponent(lblDestino, GroupLayout.PREFERRED_SIZE, 160, GroupLayout.PREFERRED_SIZE)
												.addPreferredGap(ComponentPlacement.RELATED)
												.addComponent(cboDestino, GroupLayout.PREFERRED_SIZE, 138, GroupLayout.PREFERRED_SIZE))))
									.addGap(320)))
							.addGap(50))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
								.addComponent(lblElaboradoPorEl, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(lblSistemaDePaquetes, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(scrollPane, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE))
							.addGap(18)
							.addComponent(btnCalcular, GroupLayout.PREFERRED_SIZE, 87, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap())
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblSistemaDePaquetes, GroupLayout.PREFERRED_SIZE, 25, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(lblElaboradoPorEl)
					.addPreferredGap(ComponentPlacement.RELATED, 64, Short.MAX_VALUE)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblDestino, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
						.addComponent(cboDestino, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblFecha, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
						.addComponent(textFecha, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addComponent(lblAdultos, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(spnAdultos, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
								.addComponent(spnNinos, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblNinos, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE))))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(cboHotel, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblHotel, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblTransporte, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE)
						.addComponent(cboTransporte, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(cboFinanciamiento, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblFinanciamiento, GroupLayout.PREFERRED_SIZE, 20, GroupLayout.PREFERRED_SIZE))
					.addGap(13)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
						.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 163, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnCalcular, GroupLayout.PREFERRED_SIZE, 30, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		
		txtResultado = new JTextArea();
		scrollPane.setViewportView(txtResultado);
		txtResultado.setEditable(false);
		contentPane.setLayout(gl_contentPane);

	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCalcular) {
			actionPerformedBtnNewButton(e);
		}
	}
	protected void actionPerformedBtnNewButton(ActionEvent e) {
		// Declaración de variables
	    int destino, adultos, ninos, personas, hotel, transporte, plan, cuotas, i;
	    long dias;
	    double preadu, prenin, pretra, porhot, porprom, porint;
	    double imppas, imphot, imptra, imppaq, impprom, impigv, impfin, imptot, impcuo;
	    LocalDate hoy, fecha;
	    DateTimeFormatter formato;

	 // Entrada de datos
	    destino = cboDestino.getSelectedIndex();
	    adultos = (int) spnAdultos.getValue();
	    ninos = (int) spnNinos.getValue();
	    hotel = cboHotel.getSelectedIndex();
	    transporte = cboTransporte.getSelectedIndex();
	    plan = cboFinanciamiento.getSelectedIndex();
	    formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	    fecha = LocalDate.parse(textFecha.getText(), formato);
	    hoy = LocalDate.now();

	    // Valida la fecha (hoy o posterior) y el transporte
	    dias = ChronoUnit.DAYS.between(hoy, fecha);
	    if (dias < 0) {
	        txtResultado.setText("La fecha de viaje debe ser hoy o posterior.");
	        return;
	    }
	    if (destino >= 3 && transporte == 1) {
	        txtResultado.setText("Este destino solo tiene viaje en avión.");
	        return;
	    }

	    // Determina el precio por adulto según el destino (el niño paga 30% menos)
	    if (destino == 0)
	        preadu = 1150;
	    else if (destino == 1)
	        preadu = 850;
	    else if (destino == 2)
	        preadu = 680;
	    else if (destino == 3)
	        preadu = 3250;
	    else
	        preadu = 3800;
	    prenin = preadu * 0.70;

	    // Determina el porcentaje adicional según el hotel
	    if (hotel == 0)
	        porhot = 0;
	    else if (hotel == 1)
	        porhot = 0.20;
	    else
	        porhot = 0.40;

	    // Determina el precio del transporte por persona (bus 120, avión 450)
	    if (transporte == 1)
	        pretra = 120;
	    else
	        pretra = 450;

	    // Calcula el precio del paquete
	    personas = adultos + ninos;
	    imppas = adultos * preadu + ninos * prenin;
	    imphot = imppas * porhot;
	    imptra = personas * pretra;
	    imppaq = imppas + imphot + imptra;

	    // Calcula las promociones (grupo desde 4 personas: 5%; desde 7: 10%)
	    porprom = 0;
	    if (personas >= 7)
	        porprom = 0.10;
	    else if (personas >= 4)
	        porprom = 0.05;
	    impprom = imppaq * porprom;

	    // Calcula los impuestos y el precio final
	    impigv = (imppaq - impprom) * 0.18;
	    impfin = imppaq - impprom + impigv;

	    // Determina las cuotas y el interés según el plan
	    if (plan == 0) {
	        cuotas = 0;
	        porint = 0;
	    } else if (plan == 1) {
	        cuotas = 3;
	        porint = 0.04;
	    } else if (plan == 2) {
	        cuotas = 6;
	        porint = 0.08;
	    } else {
	        cuotas = 12;
	        porint = 0.15;
	    }
	    imptot = impfin * (1 + porint);
	    if (cuotas == 0)
	        impcuo = 0;
	    else
	        impcuo = imptot / cuotas;

	    // Salida de resultados
	    txtResultado.setText("Costo adultos: S/ " + String.format("%.2f", adultos * preadu) + "\n");
	    txtResultado.append("Costo niños: S/ " + String.format("%.2f", ninos * prenin) + "\n");
	    txtResultado.append("Costo adicional por hotel: S/ " + String.format("%.2f", imphot) + "\n");
	    txtResultado.append("Costo por transporte: S/ " + String.format("%.2f", imptra) + "\n\n");
	    txtResultado.append("Precio del paquete: S/ " + String.format("%.2f", imppaq) + "\n");
	    txtResultado.append("Impuestos (IGV 18%): S/ " + String.format("%.2f", impigv) + "\n");
	    txtResultado.append("Promociones (" + (int) Math.round(porprom * 100) + "%): S/ " + String.format("%.2f", impprom) + "\n");
	    txtResultado.append("Precio final: S/ " + String.format("%.2f", impfin) + "\n");
	    if (cuotas == 0) {
	        txtResultado.append("Pago al contado: S/ " + String.format("%.2f", impfin));
	    } else {
	        txtResultado.append("Plan de " + cuotas + " cuotas (" + (int) Math.round(porint * 100) + "% de interés)\n");
	        txtResultado.append("Total a pagar: S/ " + String.format("%.2f", imptot) + "\n");
	        i = 1;
	        while (i <= cuotas) {
	            txtResultado.append("Cuota " + i + ": " + hoy.plusMonths(i).format(formato) + " - S/ " + String.format("%.2f", impcuo) + "\n");
	            i = i + 1;
	        }
	    }
	}
}

