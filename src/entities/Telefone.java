package entities;

import interfaces.AparelhoTelefonico;

public class Telefone implements AparelhoTelefonico {

	private String numero;

	public Telefone() {

	}

	public Telefone(String numero) {
		this.numero = numero;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	@Override
	public void ligar(String numero) {
		System.out.println("Ligando... \n" + numero + "\n");
	}

	@Override
	public void atender(String numero) {
		System.out.println("Atendendo ligação! \n" + numero + "\n");
	}

	@Override
	public void iniciarCorreioVoz(String numero) {
		System.out.println("Iniciando correio de voz... \n" + numero + "\n");
	}

}
