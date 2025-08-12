package application;

import entities.Navegador;
import entities.Reprodutor;
import entities.Telefone;

public class IPhone {

	public static void main(String[] args) {

		Reprodutor reprodutor = new Reprodutor();
		Telefone telefone = new Telefone();
		Navegador navegador = new Navegador();

		reprodutor.selecionarMusica("c:\\musica\\musica01.mp3");
		reprodutor.tocar();
		reprodutor.pausar();

		telefone.ligar("+55 84 99421-1234");
		telefone.atender("+55 84 99814-8745");
		telefone.iniciarCorreioVoz("+55 84 99485-8529");

		navegador.exibirPagina("www.google.com");
		navegador.adicionarNovaAba();
		navegador.atualizarPagina();
	}

}
