package entities;

import interfaces.ReprodutorMuscal;

public class Reprodutor implements ReprodutorMuscal {

	private String musica;

	public Reprodutor() {

	}

	public Reprodutor(String musica) {
		this.musica = musica;
	}

	public String getMusica() {
		return musica;
	}

	public void setMusica(String musica) {
		this.musica = musica;
	}

	@Override
	public void tocar() {
		System.out.println("Tocando Música\n");
	}

	@Override
	public void pausar() {
		System.out.println("Música Pausada\n");
	}

	@Override
	public void selecionarMusica(String musica) {
		System.out.println("Música selecionada com sucesso!\n" + musica + "\n");
	}
}
