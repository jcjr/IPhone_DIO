package entities;

import interfaces.NavegadorInternet;

public class Navegador implements NavegadorInternet {

	private String url;

	public Navegador() {

	}

	public Navegador(String url) {
		this.url = url;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	@Override
	public void exibirPagina(String url) {
		System.out.println("Abrindo página... \n" + url + "\n");
	}

	@Override
	public void adicionarNovaAba() {
		System.out.println("Nova aba \"Em branco\"\n");
	}

	@Override
	public void atualizarPagina() {
		System.out.println("Atualizando página...\n");
	}

}
