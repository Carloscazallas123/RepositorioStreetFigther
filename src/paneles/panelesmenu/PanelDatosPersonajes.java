package paneles.panelesmenu;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;

import java.awt.Color;
import java.awt.Font;


public class PanelDatosPersonajes extends JPanel {

	private static final long serialVersionUID = 1L;

	public JComboBox<String> ComboPersonajes;
	public JLabel LabelNombre;
	public JLabel LabelEdad;
	public JLabel LabelAltura;
	public JLabel LabelPeso;
	public JLabel LabelPotencia;
	public JLabel LabelVelocidad;
	public JLabel LabelFisico;
	public JLabel LabelDescripcion;
	public JLabel LabelImagen;
	public JButton BtnVolver;
	

	public PanelDatosPersonajes() {
		setBounds(0, 0, 1003, 580);
		setLayout(null);
		setBackground(new Color(20, 20, 40));

		Color azul = new Color(80, 170, 255);

		// ---------------- IMAGEN (izquierda) ----------------

		LabelImagen = new JLabel("");
		LabelImagen.setBounds(40, 30, 320, 400);
		LabelImagen.setHorizontalAlignment(SwingConstants.CENTER);
		LabelImagen.setBorder(BorderFactory.createLineBorder(azul, 4));
		add(LabelImagen);

		// ---------------- DESPLEGABLE (debajo de la imagen) ----------------

		ComboPersonajes = new JComboBox<String>();
		ComboPersonajes.setBounds(40, 450, 320, 45);
		ComboPersonajes.setFont(new Font("Impact", Font.PLAIN, 22));
		add(ComboPersonajes);

		// ---------------- NOMBRE GRANDE ----------------

		LabelNombre = new JLabel("");
		LabelNombre.setBounds(400, 20, 560, 70);
		LabelNombre.setFont(new Font("Impact", Font.PLAIN, 60));
		LabelNombre.setForeground(Color.WHITE);
		add(LabelNombre);

		// ---------------- EDAD / ALTURA / PESO (en fila) ----------------

		JLabel LabelTituloEdad = new JLabel("EDAD");
		LabelTituloEdad.setBounds(400, 95, 170, 18);
		LabelTituloEdad.setFont(new Font("Arial", Font.BOLD, 13));
		LabelTituloEdad.setForeground(Color.GRAY);
		add(LabelTituloEdad);

		JLabel LabelTituloAltura = new JLabel("ESTATURA");
		LabelTituloAltura.setBounds(580, 95, 170, 18);
		LabelTituloAltura.setFont(new Font("Arial", Font.BOLD, 13));
		LabelTituloAltura.setForeground(Color.GRAY);
		add(LabelTituloAltura);

		JLabel LabelTituloPeso = new JLabel("PESO");
		LabelTituloPeso.setBounds(760, 95, 170, 18);
		LabelTituloPeso.setFont(new Font("Arial", Font.BOLD, 13));
		LabelTituloPeso.setForeground(Color.GRAY);
		add(LabelTituloPeso);

		LabelEdad = new JLabel("");
		LabelEdad.setBounds(400, 113, 170, 30);
		LabelEdad.setFont(new Font("Impact", Font.PLAIN, 24));
		LabelEdad.setForeground(azul);
		add(LabelEdad);

		LabelAltura = new JLabel("");
		LabelAltura.setBounds(580, 113, 170, 30);
		LabelAltura.setFont(new Font("Impact", Font.PLAIN, 24));
		LabelAltura.setForeground(azul);
		add(LabelAltura);

		LabelPeso = new JLabel("");
		LabelPeso.setBounds(760, 113, 170, 30);
		LabelPeso.setFont(new Font("Impact", Font.PLAIN, 24));
		LabelPeso.setForeground(azul);
		add(LabelPeso);

		// ---------------- ESTADISTICAS (en columna) ----------------

		JLabel LabelTituloPotencia = new JLabel("POTENCIA");
		LabelTituloPotencia.setBounds(400, 165, 200, 40);
		LabelTituloPotencia.setFont(new Font("Impact", Font.PLAIN, 26));
		LabelTituloPotencia.setForeground(new Color(255, 80, 80));
		add(LabelTituloPotencia);

		LabelPotencia = new JLabel("");
		LabelPotencia.setBounds(600, 165, 80, 40);
		LabelPotencia.setFont(new Font("Impact", Font.PLAIN, 30));
		LabelPotencia.setForeground(Color.WHITE);
		add(LabelPotencia);

		JLabel LabelTituloVelocidad = new JLabel("VELOCIDAD");
		LabelTituloVelocidad.setBounds(400, 210, 200, 40);
		LabelTituloVelocidad.setFont(new Font("Impact", Font.PLAIN, 26));
		LabelTituloVelocidad.setForeground(new Color(255, 215, 0));
		add(LabelTituloVelocidad);

		LabelVelocidad = new JLabel("");
		LabelVelocidad.setBounds(600, 210, 80, 40);
		LabelVelocidad.setFont(new Font("Impact", Font.PLAIN, 30));
		LabelVelocidad.setForeground(Color.WHITE);
		add(LabelVelocidad);

		JLabel LabelTituloFisico = new JLabel("FÍSICO");
		LabelTituloFisico.setBounds(400, 255, 200, 40);
		LabelTituloFisico.setFont(new Font("Impact", Font.PLAIN, 26));
		LabelTituloFisico.setForeground(new Color(50, 205, 50));
		add(LabelTituloFisico);

		LabelFisico = new JLabel("");
		LabelFisico.setBounds(600, 255, 80, 40);
		LabelFisico.setFont(new Font("Impact", Font.PLAIN, 30));
		LabelFisico.setForeground(Color.WHITE);
		add(LabelFisico);

		LabelDescripcion = new JLabel("");
		LabelDescripcion.setBounds(400, 310, 560, 120);
		LabelDescripcion.setVerticalAlignment(SwingConstants.TOP);
		LabelDescripcion.setFont(new Font("Arial", Font.PLAIN, 17));
		LabelDescripcion.setForeground(Color.WHITE);
		LabelDescripcion.setOpaque(true);
		LabelDescripcion.setBackground(new Color(40, 40, 70));
		LabelDescripcion.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
		add(LabelDescripcion);

		BtnVolver = new JButton("ATRÁS");
		BtnVolver.setBounds(810, 450, 150, 45);
		BtnVolver.setBackground(new Color(255, 215, 0));
		BtnVolver.setForeground(Color.BLACK);
		BtnVolver.setFocusPainted(false);
		BtnVolver.setFont(new Font("Impact", Font.PLAIN, 22));
		add(BtnVolver);
	}
}