package controladores;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.ImageIcon;

import frameprincipal.FramePrincipal;
import objetos.Personaje;

public class ControladorDatosPersonajes implements ActionListener {

	FramePrincipal frameprincipal;
	List<Personaje> listapersonajes;

	public ControladorDatosPersonajes(FramePrincipal frame, List<Personaje> listapersonajes) {
		this.frameprincipal = frame;
		this.listapersonajes = listapersonajes;
		for (int i = 0; i < this.listapersonajes.size(); i++) {
			frame.paneldatospersonajes.ComboPersonajes.addItem(this.listapersonajes.get(i).getNombre());
		}

		frame.paneldatospersonajes.ComboPersonajes.addActionListener(this);
		frame.paneldatospersonajes.BtnVolver.addActionListener(this);
		mostrarPersonaje();
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == frameprincipal.paneldatospersonajes.ComboPersonajes) {
			mostrarPersonaje();
		}

		if (e.getSource() == frameprincipal.paneldatospersonajes.BtnVolver) {
			frameprincipal.getContentPane().removeAll();
			frameprincipal.getContentPane().add(frameprincipal.panelprincipal);
			frameprincipal.panelprincipal.setVisible(true);
			frameprincipal.getContentPane().revalidate();
			frameprincipal.getContentPane().repaint();
		}
	}

	public void mostrarPersonaje() {
		
		int posicion = frameprincipal.paneldatospersonajes.ComboPersonajes.getSelectedIndex();
		Personaje p = this.listapersonajes.get(posicion);

		frameprincipal.paneldatospersonajes.LabelNombre.setText(p.getNombre());
		frameprincipal.paneldatospersonajes.LabelEdad.setText(p.getEdad() + " años");
		frameprincipal.paneldatospersonajes.LabelAltura.setText(p.getAltura() + " m");
		frameprincipal.paneldatospersonajes.LabelPeso.setText(p.getPeso() + " kg");
		frameprincipal.paneldatospersonajes.LabelPotencia.setText("" + p.getPotencia());
		frameprincipal.paneldatospersonajes.LabelVelocidad.setText("" + p.getVelocidad());
		frameprincipal.paneldatospersonajes.LabelFisico.setText("" + p.getFisico());
		frameprincipal.paneldatospersonajes.LabelDescripcion.setText("<html>" + p.getDescripcion() + "</html>");

		ImageIcon iconOriginal = new ImageIcon(getClass().getResource(p.getUrlimagen()));
		Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(312, 392, Image.SCALE_DEFAULT);
		frameprincipal.paneldatospersonajes.LabelImagen.setIcon(new ImageIcon(imagenRedimensionada));
	}
}