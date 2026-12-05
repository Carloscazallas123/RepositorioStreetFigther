package paneles;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JProgressBar;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;

import java.awt.Color;
import java.awt.ComponentOrientation;
import java.awt.Font;
import java.awt.Image;

public class PanelEnfrentamiento extends JPanel {

	private static final long serialVersionUID = 1L;

	// Parte de arriba
	public JProgressBar BarraVidaJugador;
	public JProgressBar BarraVidaEnemigo;
	public JLabel LabelKO;
	public JLabel LabelVidaJugador;
	public JLabel LabelVidaEnemigo;
	public JLabel LabelTiempo;
	public JLabel LabelNombreJugador;
	public JLabel LabelNombreEnemigo;

	// Centro
	public JLabel LabelImagenJugador;
	public JLabel LabelImagenEnemigo;
	public JButton BtnAtacar;
	public JButton BtnDefender;
	public JButton BtnDescansar;

	// Parte de abajo
	public JButton BtnVolver;
	public JLabel LabelEnergiaJugador;
	public JLabel LabelEnergiaEnemigo;
	public JProgressBar BarraEnergiaJugador;
	public JProgressBar BarraEnergiaEnemigo;
	public JLabel LabelInformacion;

	/**
	 * Create the panel.
	 */
	public PanelEnfrentamiento() {
		setBounds(0, 0, 1035, 580);
		setLayout(null);
		setBackground(new Color(20, 20, 40));   

		// ---------------- JUGADOR (arriba izquierda) ----------------

		LabelNombreJugador = new JLabel();
		LabelNombreJugador.setBounds(40, 15, 300, 40);
		LabelNombreJugador.setFont(new Font("Impact", Font.PLAIN, 34));
		LabelNombreJugador.setForeground(new Color(80, 170, 255));
		add(LabelNombreJugador);

		BarraVidaJugador = new JProgressBar(0, 100);
		BarraVidaJugador.setValue(100);
		BarraVidaJugador.setBounds(40, 60, 380, 25);
		BarraVidaJugador.setForeground(new Color(50, 205, 50));   
		BarraVidaJugador.setBackground(new Color(90, 20, 20));    
		BarraVidaJugador.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		add(BarraVidaJugador);

		LabelVidaJugador = new JLabel("100");
		LabelVidaJugador.setBounds(40, 90, 100, 25);
		LabelVidaJugador.setFont(new Font("Impact", Font.PLAIN, 22));
		LabelVidaJugador.setForeground(new Color(50, 205, 50));
		add(LabelVidaJugador);

		// ---------------- TIEMPO (arriba centro) ----------------

		LabelTiempo = new JLabel("45");
		LabelTiempo.setBounds(451, 15, 100, 80);
		LabelTiempo.setHorizontalAlignment(SwingConstants.CENTER);
		LabelTiempo.setFont(new Font("Impact", Font.PLAIN, 50));
		LabelTiempo.setForeground(Color.WHITE);
		LabelTiempo.setOpaque(true);
		LabelTiempo.setBackground(new Color(230, 90, 20));      
		LabelTiempo.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));
		add(LabelTiempo);

		// ---------------- ENEMIGO (arriba derecha) ----------------

		LabelNombreEnemigo = new JLabel();
		LabelNombreEnemigo.setBounds(663, 15, 300, 40);
		LabelNombreEnemigo.setHorizontalAlignment(SwingConstants.RIGHT);
		LabelNombreEnemigo.setFont(new Font("Impact", Font.PLAIN, 34));
		LabelNombreEnemigo.setForeground(new Color(255, 80, 80));
		add(LabelNombreEnemigo);

		BarraVidaEnemigo = new JProgressBar(0, 100);
		BarraVidaEnemigo.setValue(100);
		BarraVidaEnemigo.setBounds(583, 60, 380, 25);
		BarraVidaEnemigo.setForeground(new Color(50, 205, 50));
		BarraVidaEnemigo.setBackground(new Color(90, 20, 20));
		BarraVidaEnemigo.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		BarraVidaEnemigo.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT); 
		add(BarraVidaEnemigo);

		LabelVidaEnemigo = new JLabel("100");
		LabelVidaEnemigo.setBounds(863, 90, 100, 25);
		LabelVidaEnemigo.setHorizontalAlignment(SwingConstants.RIGHT);
		LabelVidaEnemigo.setFont(new Font("Impact", Font.PLAIN, 22));
		LabelVidaEnemigo.setForeground(new Color(50, 205, 50));
		add(LabelVidaEnemigo);

		// ---------------- IMAGENES Y "VS" ----------------

		LabelImagenJugador = new JLabel("");
		LabelImagenJugador.setBounds(60, 135, 260, 290);
		ImageIcon iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/ken.gif"));
		Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(260, 290, Image.SCALE_SMOOTH);
		ImageIcon iconEscalado = new ImageIcon(imagenRedimensionada);
		LabelImagenJugador.setIcon(iconEscalado);
		LabelImagenJugador.setBorder(BorderFactory.createLineBorder(new Color(80, 170, 255), 4));
		add(LabelImagenJugador);

		LabelImagenEnemigo = new JLabel("");
		LabelImagenEnemigo.setBounds(683, 135, 260, 290);
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/chun-li.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(260, 290, Image.SCALE_SMOOTH);
		iconEscalado = new ImageIcon(imagenRedimensionada);
		LabelImagenEnemigo.setIcon(iconEscalado);
		LabelImagenEnemigo.setBorder(BorderFactory.createLineBorder(new Color(255, 80, 80), 4)); 
		add(LabelImagenEnemigo);

		LabelKO = new JLabel("VS");
		LabelKO.setBounds(401, 210, 200, 120);
		LabelKO.setHorizontalAlignment(SwingConstants.CENTER);
		LabelKO.setFont(new Font("Impact", Font.ITALIC, 100));
		LabelKO.setForeground(new Color(255, 215, 0));          
		add(LabelKO);

		// ---------------- ENERGIA (debajo de cada imagen) ----------------

		LabelEnergiaJugador = new JLabel("100");
		LabelEnergiaJugador.setBounds(60, 435, 40, 20);
		LabelEnergiaJugador.setFont(new Font("Impact", Font.PLAIN, 18));
		LabelEnergiaJugador.setForeground(new Color(255, 215, 0));
		add(LabelEnergiaJugador);

		BarraEnergiaJugador = new JProgressBar(0, 100);
		BarraEnergiaJugador.setValue(100);
		BarraEnergiaJugador.setBounds(100, 438, 220, 14);
		BarraEnergiaJugador.setForeground(new Color(255, 215, 0));
		BarraEnergiaJugador.setBackground(new Color(50, 50, 70));
		BarraEnergiaJugador.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
		add(BarraEnergiaJugador);

		BarraEnergiaEnemigo = new JProgressBar(0, 100);
		BarraEnergiaEnemigo.setValue(100);
		BarraEnergiaEnemigo.setBounds(683, 438, 220, 14);
		BarraEnergiaEnemigo.setForeground(new Color(255, 215, 0));
		BarraEnergiaEnemigo.setBackground(new Color(50, 50, 70));
		BarraEnergiaEnemigo.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
		BarraEnergiaEnemigo.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
		add(BarraEnergiaEnemigo);

		LabelEnergiaEnemigo = new JLabel("100");
		LabelEnergiaEnemigo.setBounds(903, 435, 40, 20);
		LabelEnergiaEnemigo.setHorizontalAlignment(SwingConstants.RIGHT);
		LabelEnergiaEnemigo.setFont(new Font("Impact", Font.PLAIN, 18));
		LabelEnergiaEnemigo.setForeground(new Color(255, 215, 0));
		add(LabelEnergiaEnemigo);

		// ---------------- BOTONES (abajo, en fila) ----------------

		BtnAtacar = new JButton("ATACAR");
		BtnAtacar.setBounds(216, 485, 180, 55);
		BtnAtacar.setBackground(new Color(200, 40, 40));          // rojo
		BtnAtacar.setForeground(Color.WHITE);
		BtnAtacar.setFocusPainted(false);
		BtnAtacar.setFont(new Font("Impact", Font.PLAIN, 24));
		BtnAtacar.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		add(BtnAtacar);

		BtnDefender = new JButton("DEFENDER");
		BtnDefender.setBounds(411, 485, 180, 55);
		BtnDefender.setBackground(new Color(40, 90, 200));        // azul
		BtnDefender.setForeground(Color.WHITE);
		BtnDefender.setFocusPainted(false);
		BtnDefender.setFont(new Font("Impact", Font.PLAIN, 24));
		BtnDefender.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		add(BtnDefender);

		BtnDescansar = new JButton("DESCANSAR");
		BtnDescansar.setBounds(606, 485, 180, 55);
		BtnDescansar.setBackground(new Color(40, 150, 70));       // verde
		BtnDescansar.setForeground(Color.WHITE);
		BtnDescansar.setFocusPainted(false);
		BtnDescansar.setFont(new Font("Impact", Font.PLAIN, 24));
		BtnDescansar.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		add(BtnDescansar);

			
		BtnVolver = new JButton("VOLVER");
		BtnVolver.setBounds(23, 497, 140, 32);
		BtnVolver.setBackground(new Color(255, 215, 0));   
		BtnVolver.setForeground(Color.BLACK);
		BtnVolver.setFocusPainted(false);
		BtnVolver.setFont(new Font("Impact", Font.PLAIN, 22));
		BtnVolver.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		add(BtnVolver);
		
		LabelInformacion = new JLabel("");
		LabelInformacion.setFont(new Font("Dialog", Font.BOLD, 15));
		LabelInformacion.setBounds(368, 408, 282, 17);
		LabelInformacion.setForeground(Color.WHITE);
		add(LabelInformacion);
	}
}