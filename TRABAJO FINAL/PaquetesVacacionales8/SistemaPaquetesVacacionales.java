package proyecto;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;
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
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class SistemaPaquetesVacacionales extends JFrame implements ActionListener {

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
    private JSpinner spnNoches;
    private JLabel totalViaje, ahorroViaje;
    private JTextArea avisoInfantil, avisoGrupo;
 // SERVICIOS ADICIONALES
    private JCheckBox chkDesayuno;
    private JCheckBox chkAlmuerzo;
    private JCheckBox chkCena;
    private JCheckBox chkTour;
    private JCheckBox chkSeguro;

    //precio de los paquetes
    private static final double PRECIO_PIURA = 680.00;
    private static final double PRECIO_AREQUIPA = 850.00;
    private static final double PRECIO_CUSCO = 1150.00;
    private static final double PRECIO_PUNTACANA = 3250.00;
    private static final double PRECIO_CANCUN = 3800.00;
    //precio de los hoteles por noche y por persona
    private static final double HOTEL_3_ESTRELLAS = 180.00;
    private static final double HOTEL_4_ESTRELLAS = 320.00;
    private static final double HOTEL_5_ESTRELLAS = 550.00;
    //precio del transporte por persona
    private static final double PRECIO_AVION = 450.00;
    private static final double PRECIO_BUS_TURISTICO = 120.00;

 // SERVICIOS ADICIONALES
    private static final double PRECIO_DESAYUNO = 25.00;
    private static final double PRECIO_ALMUERZO = 45.00;
    private static final double PRECIO_CENA = 35.00;
    private static final double PRECIO_TOUR = 150.00;
    private static final double PRECIO_SEGURO = 85.00;

    // DESCUENTOS
    private static final double DESCUENTO_NINO = 0.30;
    private static final double DESCUENTO_GRUPO = 0.05;
    private static final double DESCUENTO_FAMILIAR = 0.10;

    // IMPUESTOS
    private static final double IGV = 0.18;

    // FINANCIAMIENTO
    private static final double INTERES_3_CUOTAS = 0.04;
    private static final double INTERES_6_CUOTAS = 0.08;
    private static final double INTERES_12_CUOTAS = 0.15;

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
        setBounds(20, 20, 978, 650);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Título
        JLabel lblTitulo = new JLabel("1. Arma tu viaje");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitulo.setBounds(20, 15, 464, 25);
        contentPane.add(lblTitulo);

        // Destino
        JLabel lblDestino = new JLabel("¿A dónde vas?");
        lblDestino.setBounds(30, 55, 160, 20);
        contentPane.add(lblDestino);

        cboDestino = new JComboBox<String>();
        cboDestino.addItem("Piura");
        cboDestino.addItem("Arequipa");
        cboDestino.addItem("Cusco");
        cboDestino.addItem("Punta Cana");
        cboDestino.addItem("Cancún");

        cboDestino.setBounds(210, 55, 250, 22);
        contentPane.add(cboDestino);

        // Fecha
        JLabel lblFecha = new JLabel("¿Cuándo viajas?");
        lblFecha.setBounds(30, 90, 160, 20);
        contentPane.add(lblFecha);

        txtFecha = new JTextField();
        txtFecha.setBounds(210, 90, 125, 22);
        JLabel ejemplo = new JLabel("Ej. 23/01/2027");
        ejemplo.setBounds(345, 90, 135, 22);
        contentPane.add(ejemplo);
        contentPane.add(txtFecha);
        txtFecha.setColumns(10);

        // Cantidad de adultos
        JLabel lblAdultos = new JLabel("¿Cuántos adultos?");
        lblAdultos.setBounds(30, 125, 160, 20);
        contentPane.add(lblAdultos);

        spnAdultos = new JSpinner();
        spnAdultos.setModel(new SpinnerNumberModel(1, 1, 20, 1));
        spnAdultos.setBounds(210, 125, 80, 22);
        contentPane.add(spnAdultos);

        // Cantidad de niños
        JLabel lblNinos = new JLabel("¿Cuántos niños?");
        lblNinos.setBounds(30, 160, 160, 20);
        contentPane.add(lblNinos);

        spnNinos = new JSpinner();
        spnNinos.setModel(new SpinnerNumberModel(0, 0, 20, 1));
        spnNinos.setBounds(210, 160, 80, 22);
        contentPane.add(spnNinos);

     // Cantidad de noches
        JLabel lblNoches = new JLabel("¿Cuántas noches?");
        lblNoches.setBounds(30, 195, 160, 20);
        contentPane.add(lblNoches);

        spnNoches = new JSpinner();
        spnNoches.setModel(new SpinnerNumberModel(1, 1, 30, 1));
        spnNoches.setBounds(210, 195, 80, 22);
        contentPane.add(spnNoches);

        // Hotel
        JLabel lblHotel = new JLabel("Hotel:");
        lblHotel.setBounds(30, 313, 160, 20);
        contentPane.add(lblHotel);

        cboHotel = new JComboBox<String>();
        cboHotel.addItem("3 Estrellas");
        cboHotel.addItem("4 Estrellas");
        cboHotel.addItem("5 Estrellas");

        cboHotel.setBounds(210, 312, 250, 22);
        contentPane.add(cboHotel);

        // Medio de transporte
        JLabel lblTransporte = new JLabel("¿Cómo viajas?");
        lblTransporte.setBounds(30, 344, 160, 20);
        contentPane.add(lblTransporte);

        cboTransporte = new JComboBox<String>();
        cboTransporte.addItem("Bus turístico");
        cboTransporte.addItem("Avión");

        cboTransporte.setBounds(210, 343, 250, 22);
        contentPane.add(cboTransporte);

        // Plan de financiamiento
        JLabel lblFinanciamiento = new JLabel("¿Cómo quieres pagar?");
        lblFinanciamiento.setBounds(30, 375, 178, 20);
        contentPane.add(lblFinanciamiento);

        cboFinanciamiento = new JComboBox<String>();
        cboFinanciamiento.addItem("Un solo pago");
        cboFinanciamiento.addItem("3 Cuotas");
        cboFinanciamiento.addItem("6 Cuotas");
        cboFinanciamiento.addItem("12 Cuotas");

        cboFinanciamiento.setBounds(210, 374, 250, 22);
        contentPane.add(cboFinanciamiento);

        // Botones
        btnCalcular = new JButton("Ver precio total");
        btnCalcular.addActionListener(this);
        btnCalcular.setBounds(30, 456, 205, 38);
        contentPane.add(btnCalcular);

        btnLimpiar = new JButton("Empezar de nuevo");
        btnLimpiar.setBounds(245, 456, 215, 38);
        contentPane.add(btnLimpiar);

        btnLimpiar.addActionListener(this);

        // SERVICIOS ADICIONALES
        chkDesayuno = new JCheckBox("Desayuno");
        chkDesayuno.setBounds(30, 249, 125, 25);
        contentPane.add(chkDesayuno);

        chkAlmuerzo = new JCheckBox("Almuerzo");
        chkAlmuerzo.setBounds(165, 249, 125, 25);
        contentPane.add(chkAlmuerzo);

        chkCena = new JCheckBox("Cena");
        chkCena.setBounds(305, 249, 100, 25);
        contentPane.add(chkCena);

        chkTour = new JCheckBox("Tour");
        chkTour.setBounds(30, 276, 125, 25);
        contentPane.add(chkTour);

        chkSeguro = new JCheckBox("Seguro de viaje");
        chkSeguro.setBounds(165, 276, 190, 25);
        contentPane.add(chkSeguro);

        // AREA DE RESULTADOS
        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setMargin(new java.awt.Insets(8, 10, 8, 10));
        txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(txtResultado);
        scrollPane.setBounds(490, 102, 440, 306);
        contentPane.add(scrollPane);
        JLabel ayuda = new JLabel("Marca los extras que quieras. Puedes elegir varios.");
        ayuda.setBounds(30, 223, 435, 22);
        contentPane.add(ayuda);

        totalViaje = new JLabel();
        totalViaje.setFont(new Font("SansSerif", Font.BOLD, 22));
        totalViaje.setForeground(new Color(0x153F62));
        totalViaje.setBounds(490, 14, 445, 35);
        contentPane.add(totalViaje);
        ahorroViaje = new JLabel();
        ahorroViaje.setFont(new Font("SansSerif", Font.BOLD, 14));
        ahorroViaje.setForeground(new Color(0x105C39));
        ahorroViaje.setBounds(490, 53, 440, 33);
        contentPane.add(ahorroViaje);

        avisoInfantil = crearAviso(420);
        avisoGrupo = crearAviso(504);
        borrarResumen();
        setLocationRelativeTo(null);
    }

    // Cada promoción tiene su propio espacio para poder mostrar dos a la vez.
    private JTextArea crearAviso(int y) {
        JTextArea aviso = new JTextArea();
        aviso.setBounds(490, y, 440, 78);
        aviso.setEditable(false);
        aviso.setLineWrap(true);
        aviso.setWrapStyleWord(true);
        aviso.setFont(new Font("SansSerif", Font.BOLD, 13));
        aviso.setMargin(new java.awt.Insets(7, 10, 7, 10));
        aviso.setVisible(false);
        contentPane.add(aviso);
        return aviso;
    }

    private void mostrarAviso(JTextArea aviso, String mensaje, int texto, int fondo) {
        aviso.setForeground(new Color(texto));
        aviso.setBackground(new Color(fondo));
        aviso.setText(mensaje);
        aviso.setCaretPosition(0);
        aviso.setVisible(true);
    }

    private String soles(double valor) {
        return String.format(java.util.Locale.US, "S/ %.2f", valor);
    }

    private void mostrarPromociones(int pasajeros, double ahorroInfantil,
                                    double tasa, double descuento) {
        String destino = cboDestino.getSelectedItem().toString();
        if (ahorroInfantil > 0) {
            mostrarAviso(avisoInfantil, "Descuento infantil · 30 %\n"
                    + "Por incluir niños en tu viaje a " + destino + ", ahorraste "
                    + soles(ahorroInfantil) + " en el precio base para niños.", 0x105C39, 0xDCF7E8);
        }
        if (tasa > 0) {
            String mensaje = "Por viajar a " + destino + " en un grupo de " + pasajeros
                    + " personas, ahorraste " + soles(descuento) + ".";
            avisoGrupo.setLocation(490, 420);
            if (ahorroInfantil > 0) avisoGrupo.setLocation(490, 504);
            if (tasa == DESCUENTO_FAMILIAR) {
                mostrarAviso(avisoGrupo, "Descuento familiar del 10 %\n" + mensaje, 0x592488, 0xF2E7FF);
            } else {
                mostrarAviso(avisoGrupo, "Descuento grupal del 5 %\n" + mensaje, 0x104987, 0xE1EFFF);
            }
        } else if (ahorroInfantil == 0) {
            avisoGrupo.setLocation(490, 420);
            mostrarAviso(avisoGrupo, "Sin descuento en esta reserva\n"
                    + "Desde 4 pasajeros obtienes el 5 % de descuento y desde 7, el 10 %.",
                    0x853900, 0xFFF0DB);
        }
    }

    private void borrarResumen() {
        totalViaje.setText("2. Descubre cuánto cuesta");
        ahorroViaje.setText("Completa los datos y pulsa «Ver precio total».");
        txtResultado.setText("Aquí verás cuánto pagas por cada parte.");
        avisoInfantil.setVisible(false);
        avisoGrupo.setVisible(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) {
            borrarResumen();
            try {
                calcular();
            } catch (IllegalArgumentException error) {
                JOptionPane.showMessageDialog(this, error.getMessage(),
                        "Revise los datos", JOptionPane.WARNING_MESSAGE);
            }
        } else if (e.getSource() == btnLimpiar) {
            limpiar();
        }
    }

    private void validarDatos() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        try {
            LocalDate fecha = LocalDate.parse(txtFecha.getText().trim(), formato);
            if (fecha.isBefore(LocalDate.now())) {
                throw new IllegalArgumentException("La fecha debe ser hoy o posterior.");
            }
        } catch (DateTimeParseException error) {
            throw new IllegalArgumentException("Ingrese una fecha válida en formato DD/MM/AAAA.");
        }
        if (cboDestino.getSelectedIndex() < 0 || cboHotel.getSelectedIndex() < 0
                || cboTransporte.getSelectedIndex() < 0 || cboFinanciamiento.getSelectedIndex() < 0) {
            throw new IllegalArgumentException("Complete todas las selecciones.");
        }
        if (cboDestino.getSelectedIndex() >= 3 && cboTransporte.getSelectedIndex() == 0) {
            throw new IllegalArgumentException("Para Punta Cana o Cancún seleccione avión.");
        }
    }

    private int leerCantidad(JSpinner control, int minimo, int maximo, String nombre) {
        JTextField campo = ((JSpinner.DefaultEditor) control.getEditor()).getTextField();
        try {
            int valor = Integer.parseInt(campo.getText().trim());
            if (valor >= minimo && valor <= maximo) {
                control.setValue(valor);
                return valor;
            }
        } catch (NumberFormatException error) {
            // Tanto el formato incorrecto como el valor fuera de rango se informan abajo.
        }
        campo.requestFocusInWindow();
        throw new IllegalArgumentException(nombre + " debe ser un entero entre " + minimo + " y " + maximo + ".");
    }

    private double precioDestino() {
        switch (cboDestino.getSelectedIndex()) {
            case 0: return PRECIO_PIURA;
            case 1: return PRECIO_AREQUIPA;
            case 2: return PRECIO_CUSCO;
            case 3: return PRECIO_PUNTACANA;
            case 4: return PRECIO_CANCUN;
            default: throw new IllegalArgumentException("Seleccione un destino.");
        }
    }

    private double precioHotel() {
        switch (cboHotel.getSelectedIndex()) {
            case 0: return HOTEL_3_ESTRELLAS;
            case 1: return HOTEL_4_ESTRELLAS;
            case 2: return HOTEL_5_ESTRELLAS;
            default: throw new IllegalArgumentException("Seleccione un hotel.");
        }
    }

    private double tasaDescuento(int pasajeros) {
        if (pasajeros >= 7) return DESCUENTO_FAMILIAR;
        if (pasajeros >= 4) return DESCUENTO_GRUPO;
        return 0;
    }

    private int cantidadCuotas() {
        switch (cboFinanciamiento.getSelectedIndex()) {
            case 1: return 3;
            case 2: return 6;
            case 3: return 12;
            default: return 1;
        }
    }

    private double tasaInteres(int cuotas) {
        switch (cuotas) {
            case 3: return INTERES_3_CUOTAS;
            case 6: return INTERES_6_CUOTAS;
            case 12: return INTERES_12_CUOTAS;
            default: return 0;
        }
    }

    // Las tasas del proyecto son porcentajes enteros, por ejemplo 18 %.
    // Calculamos en céntimos para que medio céntimo se redondee hacia arriba.
    private double calcularPorcentaje(double monto, double tasa) {
        long centimos = Math.round(monto * 100);
        long porcentaje = Math.round(tasa * 100);
        long resultado = Math.round(centimos * porcentaje / 100.0);
        return resultado / 100.0;
    }

    private double redondear(double importe) {
        return Math.round(importe * 100.0) / 100.0;
    }

    private void calcular() {
        validarDatos();
        int adultos = leerCantidad(spnAdultos, 1, 20, "La cantidad de adultos");
        int ninos = leerCantidad(spnNinos, 0, 20, "La cantidad de niños");
        int noches = leerCantidad(spnNoches, 1, 30, "La cantidad de noches");
        int pasajeros = adultos + ninos;

        double tarifa = precioDestino();
        double importeAdultos = tarifa * adultos;
        // El descuento infantil solo afecta al destino.
        double importeNinos = redondear(tarifa * (1 - DESCUENTO_NINO)) * ninos;
        double hotel = precioHotel() * noches * pasajeros;
        double tarifaTransporte = PRECIO_BUS_TURISTICO;
        if (cboTransporte.getSelectedIndex() == 1) tarifaTransporte = PRECIO_AVION;
        double transporte = tarifaTransporte * pasajeros;
        // Las comidas se cobran por día. El tour y el seguro, una vez por persona.
        int dias = noches + 1;
        double desayunos = 0, almuerzos = 0, cenas = 0, tour = 0, seguro = 0;
        if (chkDesayuno.isSelected()) desayunos = PRECIO_DESAYUNO * pasajeros * dias;
        if (chkAlmuerzo.isSelected()) almuerzos = PRECIO_ALMUERZO * pasajeros * dias;
        if (chkCena.isSelected()) cenas = PRECIO_CENA * pasajeros * dias;
        if (chkTour.isSelected()) tour = PRECIO_TOUR * pasajeros;
        if (chkSeguro.isSelected()) seguro = PRECIO_SEGURO * pasajeros;
        double servicios = desayunos + almuerzos + cenas + tour + seguro;

        double subtotal = redondear(importeAdultos + importeNinos + hotel + transporte + servicios);
        double promocion = tasaDescuento(pasajeros);
        double descuento = calcularPorcentaje(subtotal, promocion);
        double base = redondear(subtotal - descuento);
        double impuesto = calcularPorcentaje(base, IGV);
        int cuotas = cantidadCuotas();
        double tasa = tasaInteres(cuotas);
        double interes = calcularPorcentaje(base + impuesto, tasa);
        double total = redondear(base + impuesto + interes);

        // La tarifa infantil ya está rebajada. El aviso solo informa el ahorro.
        double ahorroInfantil = redondear(tarifa * ninos - importeNinos);
        mostrarPromociones(pasajeros, ahorroInfantil, promocion, descuento);

        totalViaje.setText("Total a pagar   " + soles(total));
        ahorroViaje.setText("Descuentos incluidos   " + soles(ahorroInfantil + descuento));
        txtResultado.setText("Viaje a " + cboDestino.getSelectedItem() + "  |  " + txtFecha.getText().trim() + "\n");
        txtResultado.append("Adultos: " + adultos + "   Niños: " + ninos + "   Noches: " + noches + "\n");
        txtResultado.append(cboHotel.getSelectedItem() + "  |  " + cboTransporte.getSelectedItem()
                + "  |  " + cboFinanciamiento.getSelectedItem() + "\n\n");

        mostrarImporte("Viaje de adultos", importeAdultos);
        if (ninos > 0) {
            mostrarImporte("Viaje de niños sin rebaja", tarifa * ninos);
            mostrarImporte("Descuento infantil (30 %)", -ahorroInfantil);
        }
        mostrarImporte("Hotel", hotel);
        mostrarImporte("Transporte", transporte);

        // Mostrar solo los extras que eligió el cliente.
        if (desayunos > 0) mostrarImporte("Desayunos", desayunos);
        if (almuerzos > 0) mostrarImporte("Almuerzos", almuerzos);
        if (cenas > 0) mostrarImporte("Cenas", cenas);
        if (tour > 0) mostrarImporte("Tour", tour);
        if (seguro > 0) mostrarImporte("Seguro de viaje", seguro);
        if (promocion > 0) {
            mostrarImporte("Suma antes de rebaja grupal", subtotal);
            mostrarImporte("Rebaja por grupo (" + Math.round(promocion * 100) + " %)", -descuento);
        }
        mostrarImporte("Impuesto (IGV del 18 %)", impuesto);
        if (cuotas > 1) mostrarImporte("Interés por pagar en cuotas", interes);
        mostrarImporte("TOTAL A PAGAR", total);
        if (cuotas > 1) mostrarCuotas(total, cuotas);
        txtResultado.setCaretPosition(0);
    }

    private void mostrarImporte(String concepto, double importe) {
        txtResultado.append(String.format(java.util.Locale.US, "%-28s S/ %10.2f%n",
                concepto, importe));
    }

    private void mostrarCuotas(double total, int cuotas) {
        // Distribuir los céntimos sobrantes sin alterar el total.
        long centimos = Math.round(total * 100);
        long cuotaBase = centimos / cuotas;
        long sobrantes = centimos % cuotas;
        txtResultado.append("\nCUÁNTO PAGAS EN CADA CUOTA\n");
        for (int i = 1; i <= cuotas; i++) {
            long pago = cuotaBase;
            if (i <= sobrantes) pago++;
            mostrarImporte("Cuota " + i, pago / 100.0);
        }
    }

    private void limpiar() {
        cboDestino.setSelectedIndex(0);
        txtFecha.setText("");
        spnAdultos.setValue(1);
        spnNinos.setValue(0);
        spnNoches.setValue(1);
        cboHotel.setSelectedIndex(0);
        cboTransporte.setSelectedIndex(0);
        cboFinanciamiento.setSelectedIndex(0);
        chkDesayuno.setSelected(false);
        chkAlmuerzo.setSelected(false);
        chkCena.setSelected(false);
        chkTour.setSelected(false);
        chkSeguro.setSelected(false);
        borrarResumen();
        txtFecha.requestFocusInWindow();
    }
}
