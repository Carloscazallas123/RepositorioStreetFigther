package controladores;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.ImageIcon;

import frameprincipal.FramePrincipal;
import objetos.Personaje;

public class ControladorSeleccion implements ActionListener{
	
		FramePrincipal frame;
		List<Personaje>listapersonajes;

		public ControladorSeleccion(FramePrincipal frame,List<Personaje>listapersonajes) {
			this.frame = frame;
			this.listapersonajes = listapersonajes;
			frame.panelpersonajes.BtnRyu.addActionListener(this);
			frame.panelpersonajes.BtnKen.addActionListener(this);
			frame.panelpersonajes.BtnChunLi.addActionListener(this);
			frame.panelpersonajes.BtnGuile.addActionListener(this);
			frame.panelpersonajes.BtnBlanka.addActionListener(this);
			
			for(Personaje p : this.listapersonajes) {
				if(p.getNombre().equals(frame.panelpersonajes.BtnZangief.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnZangief.setEnabled(false);
				}
				if(p.getNombre().equals(frame.panelpersonajes.BtnDhalsim.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnDhalsim.setEnabled(false);
				}
				
				if(p.getNombre().equals(frame.panelpersonajes.BtnEHonda.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnEHonda.setEnabled(false);
				}
				
				if(p.getNombre().equals(frame.panelpersonajes.BtnCammy.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnCammy.setEnabled(false);
				}
				
				if(p.getNombre().equals(frame.panelpersonajes.BtnDeejay.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnDeejay.setEnabled(false);
				}
				
				if(p.getNombre().equals(frame.panelpersonajes.BtnTHawk.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnTHawk.setEnabled(false);
				}
				
				if(p.getNombre().equals(frame.panelpersonajes.BtnBalrog.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnBalrog.setEnabled(false);
				}
				
				if(p.getNombre().equals(frame.panelpersonajes.BtnVega.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnVega.setEnabled(false);
				}
				
				if(p.getNombre().equals(frame.panelpersonajes.BtnSagat.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnSagat.setEnabled(false);
				}
				
				if(p.getNombre().equals(frame.panelpersonajes.BtnMBison.getText()) && p.isDesbloqueado() != true) {
					frame.panelpersonajes.BtnMBison.setEnabled(false);
				}
			}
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
				frame.panelpersonajes.marcarPersonaje(frame.panelpersonajes.BtnEHonda, "honda");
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
				Personaje jugador = null;
				Personaje cpu = null;
				String nombre = frame.panelpersonajes.personajeMarcado;

				for(Personaje personaje : this.listapersonajes) {
					if(personaje.getNombre().equals(nombre.toUpperCase())) {
						jugador = personaje;
						
					}
				}
				
				cpu = this.listapersonajes.get((int)(Math.random()*this.listapersonajes.size()));
				if(cpu == null) {
					cpu = jugador;
				}
				System.out.println("Personaje elegido por la cpu: " + cpu.getNombre());
				System.out.println(cpu.toString());
				System.out.println("Personaje elegido por el jugador: " + jugador.getNombre());
				System.out.println(jugador.toString());
				frame.panelpersonajes.LabelSeleccionado.setText(nombre.toUpperCase());
				frame.panelpersonajes.setVisible(false);
				frame.panelenfrentamiento.setVisible(true);
				
				ImageIcon iconOriginal = new ImageIcon(getClass().getResource(jugador.getUrlimagen()));
				Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
				frame.panelenfrentamiento.LabelImagenJugador.setIcon(new ImageIcon(imagenRedimensionada));
				iconOriginal = new ImageIcon(getClass().getResource(cpu.getUrlimagen()));
				imagenRedimensionada = iconOriginal.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
				frame.panelenfrentamiento.LabelImagenEnemigo.setIcon(new ImageIcon(imagenRedimensionada));
				ControladorEnfrentamiento controladorenfrentamiento = new ControladorEnfrentamiento(frame,jugador,cpu);
				
				frame.getContentPane().removeAll();
				frame.getContentPane().add(frame.panelenfrentamiento);
				frame.panelenfrentamiento.setVisible(true);
				frame.revalidate();
				frame.repaint();
			}
			
			if (e.getSource() == frame.panelpersonajes.BtnVolver) {
				frame.getContentPane().removeAll();
				frame.getContentPane().add(frame.panelprincipal);
				frame.panelprincipal.setVisible(true);
				frame.revalidate();
				frame.repaint();
			}
		}
	}
