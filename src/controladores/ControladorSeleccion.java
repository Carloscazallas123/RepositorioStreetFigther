package controladores;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;

import frameprincipal.FramePrincipal;

public class ControladorSeleccion implements ActionListener{
	
		FramePrincipal frame;

		public ControladorSeleccion(FramePrincipal frame) {
			this.frame = frame;

			// Botones de los personajes
			frame.panelpersonajes.BtnRyu.addActionListener(this);
			frame.panelpersonajes.BtnKen.addActionListener(this);
			frame.panelpersonajes.BtnChunLi.addActionListener(this);
			frame.panelpersonajes.BtnGuile.addActionListener(this);
			frame.panelpersonajes.BtnBlanka.addActionListener(this);
			frame.panelpersonajes.BtnZangief.addActionListener(this);
			frame.panelpersonajes.BtnDhalsim.addActionListener(this);
			frame.panelpersonajes.BtnEHonda.addActionListener(this);
			frame.panelpersonajes.BtnCammy.addActionListener(this);
			frame.panelpersonajes.BtnDeejay.addActionListener(this);
			frame.panelpersonajes.BtnTHawk.addActionListener(this);
			frame.panelpersonajes.BtnBalrog.addActionListener(this);
			frame.panelpersonajes.BtnVega.addActionListener(this);
			frame.panelpersonajes.BtnSagat.addActionListener(this);
			frame.panelpersonajes.BtnMBison.addActionListener(this);

			// Botones de abajo
			frame.panelpersonajes.BtnSeleccionar.addActionListener(this);
			frame.panelpersonajes.BtnVolver.addActionListener(this);
		}

		@Override
		public void actionPerformed(ActionEvent e) {

			// ---------------- MARCAR PERSONAJE ----------------

			if (e.getSource() == frame.panelpersonajes.BtnRyu) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnRyu, "ryu");
			}
			if (e.getSource() == frame.panelpersonajes.BtnKen) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnKen, "ken");
			}
			if (e.getSource() == frame.panelpersonajes.BtnChunLi) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnChunLi, "chun-li");
			}
			if (e.getSource() == frame.panelpersonajes.BtnGuile) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnGuile, "guile");
			}
			if (e.getSource() == frame.panelpersonajes.BtnBlanka) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnBlanka, "blanka");
			}
			if (e.getSource() == frame.panelpersonajes.BtnZangief) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnZangief, "zangief");
			}
			if (e.getSource() == frame.panelpersonajes.BtnDhalsim) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnDhalsim, "dhalsim");
			}
			if (e.getSource() == frame.panelpersonajes.BtnEHonda) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnEHonda, "ehonda");
			}
			if (e.getSource() == frame.panelpersonajes.BtnCammy) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnCammy, "cammy");
			}
			if (e.getSource() == frame.panelpersonajes.BtnDeejay) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnDeejay, "deejay");
			}
			if (e.getSource() == frame.panelpersonajes.BtnTHawk) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnTHawk, "thawk");
			}
			if (e.getSource() == frame.panelpersonajes.BtnBalrog) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnBalrog, "balrog");
			}
			if (e.getSource() == frame.panelpersonajes.BtnVega) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnVega, "vega");
			}
			if (e.getSource() == frame.panelpersonajes.BtnSagat) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnSagat, "sagat");
			}
			if (e.getSource() == frame.panelpersonajes.BtnMBison) {
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnMBison, "mbison");
			}

			// ---------------- SELECCIONAR ----------------

			if (e.getSource() == frame.panelpersonajes.BtnSeleccionar) {
				String nombre = frame.panelpersonajes.personajeMarcado;
				System.out.println("Personaje elegido: " + nombre);

				// Poner nombre e imagen del jugador en el panel de enfrentamiento
				frame.panelpersonajes.LabelSeleccionado.setText(nombre.toUpperCase());
				ImageIcon iconOriginal = new ImageIcon(getClass().getResource("/recursos/imagenespersonajes/" + nombre + ".gif"));
				Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(260, 290, Image.SCALE_DEFAULT);
				frame.panelenfrentamiento.LabelImagenJugador.setIcon(new ImageIcon(imagenRedimensionada));

				frame.panelpersonajes.setVisible(false);
				frame.panelenfrentamiento.setVisible(true);
				ControladorEnfrentamiento controladorenfrentamiento = new ControladorEnfrentamiento(frame);
			}

			// ---------------- VOLVER ----------------

			if (e.getSource() == frame.panelpersonajes.BtnVolver) {
				frame.panelpersonajes.setVisible(false);
				frame.panelprincipal.setVisible(true);
			}
		}
	}
