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
		String modo;

		public ControladorSeleccion(FramePrincipal frame,List<Personaje>listapersonajes,String modo) {
			this.frame = frame;
			this.listapersonajes = listapersonajes;
			this.modo = modo;
			frame.panelpersonajes.BtnRyu.addActionListener(this);
			frame.panelpersonajes.BtnKen.addActionListener(this);
			frame.panelpersonajes.BtnChunLi.addActionListener(this);
			frame.panelpersonajes.BtnGuile.addActionListener(this);
			frame.panelpersonajes.BtnBlanka.addActionListener(this);
			
			for(Personaje p : this.listapersonajes) {
				if(p.getNombre().equals("ZANGIEF") && p.isDesbloqueado() == false && modo.equals("Historia")) {
					frame.panelpersonajes.BtnZangief.setEnabled(false);
				} else if (modo.equals("Enfrentamiento") || (p.getNombre().equals("ZANGIEF") && p.isDesbloqueado() == true )) {
					frame.panelpersonajes.BtnZangief.setEnabled(true);
				}
				if(p.getNombre().equals("DHALSIM") && p.isDesbloqueado() == false  && modo.equals("Historia")) {
					frame.panelpersonajes.BtnDhalsim.setEnabled(false);
				} else if (modo.equals("Enfrentamiento") ||(p.getNombre().equals("DHALSIM") && p.isDesbloqueado() == true )) {
					frame.panelpersonajes.BtnDhalsim.setEnabled(true);
				}
				if(p.getNombre().equals("HONDA") && p.isDesbloqueado() == false  && modo.equals("Historia")) {
					frame.panelpersonajes.BtnEHonda.setEnabled(false);
				} else if (modo.equals("Enfrentamiento") || (p.getNombre().equals("HONDA") && p.isDesbloqueado() == true )) {
					frame.panelpersonajes.BtnEHonda.setEnabled(true);
				}
				
				if(p.getNombre().equals("CAMMY")  && p.isDesbloqueado() == false  && modo.equals("Historia")) {
					frame.panelpersonajes.BtnCammy.setEnabled(false);
				} else if(modo.equals("Enfrentamiento") || (p.getNombre().equals("CAMMY") && p.isDesbloqueado() == true )) {
					frame.panelpersonajes.BtnCammy.setEnabled(true);
				}
				
				if(p.getNombre().equals("DEEJAY") && p.isDesbloqueado() == false  && modo.equals("Historia")) {
					frame.panelpersonajes.BtnDeejay.setEnabled(false);
				} else if(modo.equals("Enfrentamiento") || (p.getNombre().equals("DEEJAY") && p.isDesbloqueado() == true )) {
					frame.panelpersonajes.BtnDeejay.setEnabled(true);
				}
				
				if(p.getNombre().equals("THAWK") && p.isDesbloqueado() == false  && modo.equals("Historia")) {
					frame.panelpersonajes.BtnTHawk.setEnabled(false);
				} else if (modo.equals("Enfrentamiento") || (p.getNombre().equals("THAWK") && p.isDesbloqueado() == true )) {
					frame.panelpersonajes.BtnTHawk.setEnabled(true);
				}
				
				if(p.getNombre().equals("BALROG") && p.isDesbloqueado() == false  && modo.equals("Historia")) {
					frame.panelpersonajes.BtnBalrog.setEnabled(false);
				} else if(modo.equals("Enfrentamiento") || (p.getNombre().equals("BALROG") && p.isDesbloqueado() == true )) {
					frame.panelpersonajes.BtnBalrog.setEnabled(true);
				}
				
				if(p.getNombre().equals("VEGA")  && p.isDesbloqueado()== false  && modo.equals("Historia")) {
					frame.panelpersonajes.BtnVega.setEnabled(false);
				} else if(modo.equals("Enfrentamiento") || p.isDesbloqueado() == true) {
					frame.panelpersonajes.BtnVega.setEnabled(true);
				}
				
				if(p.getNombre().equals("SAGAT")  && p.isDesbloqueado() == false  && modo.equals("Historia")) {
					frame.panelpersonajes.BtnSagat.setEnabled(false);
				} else if (modo.equals("Enfrentamiento") || (p.getNombre().equals("SAGAT") && p.isDesbloqueado() == true )) {
					frame.panelpersonajes.BtnSagat.setEnabled(true);
				}
				
				if(p.getNombre().equals("MBISON") & p.isDesbloqueado() == false  && modo.equals("Historia")) {
					frame.panelpersonajes.BtnMBison.setEnabled(false);
				} else if(modo.equals("Enfrentamiento") || (p.getNombre().equals("MBISON") && p.isDesbloqueado() == true )) {
					frame.panelpersonajes.BtnMBison.setEnabled(true);
				}
				p.reiniciar();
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
				while(cpu.isDesbloqueado() == false) {
					cpu = this.listapersonajes.get((int)(Math.random()*this.listapersonajes.size()));
				}
				
				if(modo.equals("Enfrentamiento")) {
					frame.panelpersonajes.LabelSeleccionado.setText(nombre.toUpperCase());
					frame.panelpersonajes.setVisible(false);
					frame.panelenfrentamiento.setVisible(true);
					
					ImageIcon iconOriginal = new ImageIcon(getClass().getResource(jugador.getUrlimagen()));
					Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
					frame.panelenfrentamiento.LabelImagenJugador.setIcon(new ImageIcon(imagenRedimensionada));
					iconOriginal = new ImageIcon(getClass().getResource(cpu.getUrlimagen()));
					imagenRedimensionada = iconOriginal.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
					frame.panelenfrentamiento.LabelImagenEnemigo.setIcon(new ImageIcon(imagenRedimensionada));
					ControladorEnfrentamiento controladorenfrentamiento = new ControladorEnfrentamiento(frame,jugador,cpu,modo,this.listapersonajes);
					
					frame.getContentPane().removeAll();
					frame.getContentPane().add(frame.panelenfrentamiento);
					frame.panelenfrentamiento.setVisible(true);
					frame.revalidate();
					frame.repaint();
				}
				
				if(modo.equals("Historia")) {
					
					cpu = this.listapersonajes.get((int)(Math.random()*this.listapersonajes.size()));
					while(cpu.isDesbloqueado() == true) {
						cpu = this.listapersonajes.get((int)(Math.random()*this.listapersonajes.size()));
					}
					
					frame.panelpersonajes.LabelSeleccionado.setText(nombre.toUpperCase());
					frame.panelpersonajes.setVisible(false);
					frame.panelenfrentamiento.setVisible(true);
					
					ImageIcon iconOriginal = new ImageIcon(getClass().getResource(jugador.getUrlimagen()));
					Image imagenRedimensionada = iconOriginal.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
					frame.panelenfrentamiento.LabelImagenJugador.setIcon(new ImageIcon(imagenRedimensionada));
					iconOriginal = new ImageIcon(getClass().getResource(cpu.getUrlimagen()));
					imagenRedimensionada = iconOriginal.getImage().getScaledInstance(320, 320, Image.SCALE_DEFAULT);
					frame.panelenfrentamiento.LabelImagenEnemigo.setIcon(new ImageIcon(imagenRedimensionada));
					ControladorEnfrentamiento controladorenfrentamiento = new ControladorEnfrentamiento(frame,jugador,cpu,modo,1,this.listapersonajes);
					
					frame.getContentPane().removeAll();
					frame.getContentPane().add(frame.panelenfrentamiento);
					frame.panelenfrentamiento.setVisible(true);
					frame.revalidate();
					frame.repaint();
				}
				
			}
			
			if (e.getSource() == frame.panelpersonajes.BtnVolver) {
				frame.getContentPane().removeAll();
				frame.getContentPane().add(frame.panelprincipal);
				frame.panelprincipal.setVisible(true);
				frame.revalidate();
				frame.repaint();
					ControladorMenu controladormenu= new ControladorMenu(this.frame,this.listapersonajes);
			}
		}
	}
