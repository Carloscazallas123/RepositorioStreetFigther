package controladores;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JOptionPane;

import frameprincipal.FramePrincipal;
import objetos.Personaje;

public class ControladorEnfrentamiento implements ActionListener {

	FramePrincipal frame;
	Random random = new Random();
	
	
	public ControladorEnfrentamiento(FramePrincipal frame) {
		this.frame = frame;

		frame.panelenfrentamiento.BtnAtacar.addActionListener(this);
		frame.panelenfrentamiento.BtnDefender.addActionListener(this);
		frame.panelenfrentamiento.BtnDescansar.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		if (e.getSource() == frame.panelenfrentamiento.BtnAtacar) {
			turno("atacar");
		}
		if (e.getSource() == frame.panelenfrentamiento.BtnDefender) {
			turno("defender");
		}
		if (e.getSource() == frame.panelenfrentamiento.BtnDescansar) {
			turno("descansar");
		}
	}

	/**
	 * Devuelve un numero al azar entre 1 y valor * 2.
	 * Ejemplo: con potencia 8 -> numero entre 1 y 16.
	 */
	public int aleatorio(int valor) {
		return random.nextInt(valor * 2) + 1;
	}

	/**
	 * Un turno completo: el jugador hace su accion, la CPU elige una al azar
	 * y se aplican las reglas.
	 */
	public void turno(String accionJugador) {

		Personaje jugador = frame.jugador;
		Personaje cpu = frame.cpu;

		// ---------------- 1. LA CPU ELIGE UNA ACCION AL AZAR ----------------

		String accionCpu = "";
		int numero = random.nextInt(3);   // 0, 1 o 2
		
		switch(numero) {
			case 0:
				accionCpu = "atacar";
				break;
			case 1:
				accionCpu = "defender";
				break;
			case 2: 
				accionCpu = "descansar";
				break;
		}
		// ---------------- 2. CADA UNO SACA SU VALOR Y GASTA / RECUPERA CANSANCIO ----------------

		int valorJugador = 0;
		int valorCpu = 0;

		// Jugador
		if (accionJugador.equals("atacar")) {
			valorJugador = aleatorio(jugador.getPotencia());
			jugador.setEnergia(jugador.getEnergia() - valorJugador);
		}
		if (accionJugador.equals("defender")) {
			valorJugador = aleatorio(jugador.getVelocidad());
			jugador.setEnergia(jugador.getEnergia() - valorJugador / 2);
		}
		if (accionJugador.equals("descansar")) {
			valorJugador = aleatorio(jugador.getFisico());
			jugador.setEnergia(jugador.getEnergia() + valorJugador);
		}

		// CPU
		if (accionCpu.equals("atacar")) {
			valorCpu = aleatorio(cpu.getPotencia());
			cpu.setEnergia(cpu.getEnergia() - valorCpu);
		}
		if (accionCpu.equals("defender")) {
			valorCpu = aleatorio(cpu.getVelocidad());
			cpu.setEnergia(cpu.getEnergia() - valorCpu / 2);
		}
		if (accionCpu.equals("descansar")) {
			valorCpu = aleatorio(cpu.getFisico());
			cpu.setEnergia(cpu.getEnergia() + valorCpu);
		}

		// ---------------- 3. SE APLICAN LAS REGLAS A LA VIDA ----------------

		// Ataca / Ataca -> los dos reciben el golpe del otro
		if (accionJugador.equals("atacar") && accionCpu.equals("atacar")) {
			cpu.setVida(cpu.getVida() - valorJugador);
			jugador.setVida(jugador.getVida() - valorCpu);
		}

		// Jugador ataca / CPU defiende -> solo hace daño si el ataque es mayor que la defensa
		if (accionJugador.equals("atacar") && accionCpu.equals("defender")) {
			if (valorJugador > valorCpu) {
				cpu.setVida(cpu.getVida() - (valorJugador - valorCpu));
			}
		}

		// Jugador ataca / CPU descansa -> golpe completo a la CPU
		if (accionJugador.equals("atacar") && accionCpu.equals("descansar")) {
			cpu.setVida(cpu.getVida() - valorJugador);
		}

		// Jugador defiende / CPU ataca -> solo hace daño si el ataque es mayor que la defensa
		if (accionJugador.equals("defender") && accionCpu.equals("atacar")) {
			if (valorCpu > valorJugador) {
				jugador.setVida(jugador.getVida() - (valorCpu - valorJugador));
			}
		}

		// Jugador descansa / CPU ataca -> golpe completo al jugador
		if (accionJugador.equals("descansar") && accionCpu.equals("atacar")) {
			jugador.setVida(jugador.getVida() - valorCpu);
		}

		// El resto de casos (defiende/defiende, defiende/descansa, descansa/defiende,
		// descansa/descansa) no cambian la vida: nadie ataca.

		// ---------------- 4. MOSTRAR RESULTADO ----------------

		System.out.println("Tu: " + accionJugador + " (" + valorJugador + ")   CPU: " + accionCpu + " (" + valorCpu + ")");
		actualizarBarras();

		// ---------------- 5. ¿ALGUIEN HA PERDIDO? ----------------

		if (jugador.getVida() == 0 || cpu.getVida() == 0) {
			frame.panelenfrentamiento.LabelKO.setText("KO");

			if (cpu.getVida() == 0) {
				JOptionPane.showMessageDialog(frame, "¡HAS GANADO! " + jugador.getNombre() + " derrota a " + cpu.getNombre());
			} else {
				JOptionPane.showMessageDialog(frame, "HAS PERDIDO... " + cpu.getNombre() + " derrota a " + jugador.getNombre());
			}

			// Volver al menu
			frame.panelenfrentamiento.LabelKO.setText("VS");
			frame.panelenfrentamiento.setVisible(false);
			frame.panelprincipal.setVisible(true);
		}
	}
	
	public void actualizarBarras() {
		Personaje jugador = frame.jugador;
		Personaje cpu = frame.cpu;

		frame.panelenfrentamiento.BarraVidaJugador.setValue(jugador.getVida());
		frame.panelenfrentamiento.LabelVidaJugador.setText("" + jugador.getVida());
		frame.panelenfrentamiento.BarraEnergiaJugador.setValue(jugador.getEnergia());
		frame.panelenfrentamiento.LabelEnergiaJugador.setText("" + jugador.getEnergia());

		frame.panelenfrentamiento.BarraVidaEnemigo.setValue(cpu.getVida());
		frame.panelenfrentamiento.LabelVidaEnemigo.setText("" + cpu.getVida());
		frame.panelenfrentamiento.BarraEnergiaEnemigo.setValue(cpu.getEnergia());
		frame.panelenfrentamiento.LabelEnergiaEnemigo.setText("" + cpu.getEnergia());
		
		
	}
}