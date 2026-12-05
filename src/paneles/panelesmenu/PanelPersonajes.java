package paneles.panelesmenu;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

public class PanelPersonajes extends JPanel {

	private static final long serialVersionUID = 1L;

	// Botones de los personajes
	public JButton BtnRyu;
	public JButton BtnKen;
	public JButton BtnChunLi;
	public JButton BtnGuile;
	public JButton BtnBlanka;
	public JButton BtnZangief;
	public JButton BtnDhalsim;
	public JButton BtnEHonda;
	public JButton BtnCammy;
	public JButton BtnDeejay;
	public JButton BtnTHawk;
	public JButton BtnBalrog;
	public JButton BtnVega;
	public JButton BtnSagat;
	public JButton BtnMBison;
	public JLabel LabelSeleccionado;
	public JButton BtnSeleccionar;
	public JButton BtnVolver;

	// Personaje que esta marcado ahora mismo (null = ninguno)
	public String personajeMarcado = null;

	/**
	 * Create the panel.
	 */
	public PanelPersonajes() {
		setBounds(0, 0, 1003, 580);
		setLayout(null);
		setBackground(new Color(20, 20, 40));

		ImageIcon iconOriginal;
		Image imagenRedimensionada;

		// ---------------- FILA 1 ----------------

		// RYU
		BtnRyu = new JButton("");
		BtnRyu.setBounds(86, 20, 150, 130);
		BtnRyu.setBackground(new Color(40, 40, 70));
		BtnRyu.setFocusPainted(false);
		BtnRyu.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/ryu.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnRyu.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnRyu);

		// KEN
		BtnKen = new JButton("");
		BtnKen.setBounds(256, 20, 150, 130);
		BtnKen.setBackground(new Color(40, 40, 70));
		BtnKen.setFocusPainted(false);
		BtnKen.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/ken.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnKen.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnKen);

		// CHUN-LI
		BtnChunLi = new JButton("");
		BtnChunLi.setBounds(426, 20, 150, 130);
		BtnChunLi.setBackground(new Color(40, 40, 70));
		BtnChunLi.setFocusPainted(false);
		BtnChunLi.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/chun-li.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnChunLi.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnChunLi);

		// GUILE
		BtnGuile = new JButton("");
		BtnGuile.setBounds(596, 20, 150, 130);
		BtnGuile.setBackground(new Color(40, 40, 70));
		BtnGuile.setFocusPainted(false);
		BtnGuile.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/guile.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnGuile.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnGuile);

		// BLANKA
		BtnBlanka = new JButton("");
		BtnBlanka.setBounds(766, 20, 150, 130);
		BtnBlanka.setBackground(new Color(40, 40, 70));
		BtnBlanka.setFocusPainted(false);
		BtnBlanka.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/blanka.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnBlanka.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnBlanka);

		// ---------------- FILA 2 ----------------

		// ZANGIEF
		BtnZangief = new JButton("");
		BtnZangief.setBounds(86, 165, 150, 130);
		BtnZangief.setBackground(new Color(40, 40, 70));
		BtnZangief.setFocusPainted(false);
		BtnZangief.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/zangief.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnZangief.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnZangief);

		// DHALSIM
		BtnDhalsim = new JButton("");
		BtnDhalsim.setBounds(256, 165, 150, 130);
		BtnDhalsim.setBackground(new Color(40, 40, 70));
		BtnDhalsim.setFocusPainted(false);
		BtnDhalsim.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/dhalsim.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnDhalsim.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnDhalsim);

		// EHONDA
		BtnEHonda = new JButton("");
		BtnEHonda.setBounds(426, 165, 150, 130);
		BtnEHonda.setBackground(new Color(40, 40, 70));
		BtnEHonda.setFocusPainted(false);
		BtnEHonda.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/ehonda.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnEHonda.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnEHonda);

		// CAMMY
		BtnCammy = new JButton("");
		BtnCammy.setBounds(596, 165, 150, 130);
		BtnCammy.setBackground(new Color(40, 40, 70));
		BtnCammy.setFocusPainted(false);
		BtnCammy.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/cammy.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnCammy.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnCammy);

		// DEEJAY
		BtnDeejay = new JButton("");
		BtnDeejay.setBounds(766, 165, 150, 130);
		BtnDeejay.setBackground(new Color(40, 40, 70));
		BtnDeejay.setFocusPainted(false);
		BtnDeejay.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/deejay.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnDeejay.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnDeejay);

		// ---------------- FILA 3 ----------------

		// THAWK
		BtnTHawk = new JButton("");
		BtnTHawk.setBounds(86, 310, 150, 130);
		BtnTHawk.setBackground(new Color(40, 40, 70));
		BtnTHawk.setFocusPainted(false);
		BtnTHawk.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/thawk.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnTHawk.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnTHawk);

		// BALROG
		BtnBalrog = new JButton("");
		BtnBalrog.setBounds(256, 310, 150, 130);
		BtnBalrog.setBackground(new Color(40, 40, 70));
		BtnBalrog.setFocusPainted(false);
		BtnBalrog.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/balrog.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnBalrog.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnBalrog);

		// VEGA
		BtnVega = new JButton("");
		BtnVega.setBounds(426, 310, 150, 130);
		BtnVega.setBackground(new Color(40, 40, 70));
		BtnVega.setFocusPainted(false);
		BtnVega.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/vega.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnVega.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnVega);

		// SAGAT
		BtnSagat = new JButton("");
		BtnSagat.setBounds(596, 310, 150, 130);
		BtnSagat.setBackground(new Color(40, 40, 70));
		BtnSagat.setFocusPainted(false);
		BtnSagat.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/sagat.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnSagat.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnSagat);

		// MBISON
		BtnMBison = new JButton("");
		BtnMBison.setBounds(766, 310, 150, 130);
		BtnMBison.setBackground(new Color(40, 40, 70));
		BtnMBison.setFocusPainted(false);
		BtnMBison.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/mbison.gif"));
		imagenRedimensionada = iconOriginal.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
		BtnMBison.setIcon(new ImageIcon(imagenRedimensionada));
		add(BtnMBison);

		// ---------------- PARTE DE ABAJO ----------------

		LabelSeleccionado = new JLabel("Elige un personaje");
		LabelSeleccionado.setBounds(301, 445, 400, 35);
		LabelSeleccionado.setHorizontalAlignment(SwingConstants.CENTER);
		LabelSeleccionado.setFont(new Font("Impact", Font.PLAIN, 28));
		LabelSeleccionado.setForeground(Color.WHITE);
		add(LabelSeleccionado);

		BtnSeleccionar = new JButton("SELECCIONAR");
		BtnSeleccionar.setBounds(391, 485, 220, 45);
		BtnSeleccionar.setBackground(new Color(255, 215, 0));
		BtnSeleccionar.setForeground(Color.BLACK);
		BtnSeleccionar.setFocusPainted(false);
		BtnSeleccionar.setFont(new Font("Impact", Font.PLAIN, 24));
		BtnSeleccionar.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		BtnSeleccionar.setEnabled(false);   // no se puede pulsar hasta marcar un personaje
		add(BtnSeleccionar);

		BtnVolver = new JButton("VOLVER");
		BtnVolver.setBounds(20, 485, 150, 45);
		BtnVolver.setBackground(new Color(255, 215, 0));
		BtnVolver.setForeground(Color.BLACK);
		BtnVolver.setFocusPainted(false);
		BtnVolver.setFont(new Font("Impact", Font.PLAIN, 22));
		BtnVolver.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		add(BtnVolver);
	}

	/**
	 * Quita el borde amarillo a todos los personajes.
	 */
	public void quitarMarcas() {
		BtnRyu.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnKen.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnChunLi.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnGuile.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnBlanka.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnZangief.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnDhalsim.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnEHonda.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnCammy.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnDeejay.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnTHawk.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnBalrog.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnVega.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnSagat.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
		BtnMBison.setBorder(BorderFactory.createLineBorder(Color.GRAY, 3));
	}

	/**
	 * Marca un personaje: le pone borde amarillo y guarda su nombre.
	 */
	public void marcarPersonaje(JButton boton, String nombre) {
		quitarMarcas();
		boton.setBorder(BorderFactory.createLineBorder(new Color(255, 215, 0), 6));
		personajeMarcado = nombre;
		LabelSeleccionado.setText(nombre.toUpperCase());
		BtnSeleccionar.setEnabled(true);
	}
}