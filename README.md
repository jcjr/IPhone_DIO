# IPhone

## Objetivo
O objetivo desse repositório é a modelagem de diagrama UML do funcionamento do IPhone como 3 ferramentas básicas:

* Reprodutor de música;
* Aparelho telefônico;
* Navegador de internet;

Nos arquivo do repositório foi implementado o código fonte em Java relacionando interfaces e classes a serem utili-
zadas na implementação do dispositivo. O código fonte foi baseado no diagrama UML criado

## Diagrama UML
<p align="center">
  <img src="uml/Iphone_Diagrama_UML.png" alt="Diagrama de Classes IPhone">
</p>

Será apresentado um pequeno escopo de como funciona interfaces e classe em Java.

### `IPhone`

A classe `IPhone` é a classe principal. Nesta classe são instanciadas as classes Repodutor, Telefone e Navegador que
fazem uso dos recursos apresentados. A classe principal permite executar os comando implementados de forma organizada
e dependendo da necessidade específica.

### `Interfaces`

As interface são contratos que as classes devem implementá-las quando são criadas, ou seja, métodos escritos nelas
devem ter o mesmo nome e argumntos para serem implementadas. As interfaces criadas foram:

### `ReprodutorMusical`

A interface `ReprodutorMusical.java` define os contratos (normas) que as classes que implementa-os devem serguir. Os métodos criados para o reprodutor musical foram: `tocar()`, `pausar()` e `selecionarMusica()`.

### `AparelhoTelefonico`

A interface `AparelhoTelefonico.java` define os contratos (normas) que as classes que implementa-os devem serguir. Os métodos criados para o aparelho telefônico foram: `ligar()`, `atender()` e `iniciarCorreioVoz()`.

### `NavegadorInternet`

A interface `NavegadorInternet.java` define os contratos (normas) que as classes que implementa-os devem serguir. Os métodos criados para o navegador de internet foram: `exibirPagina()`, `adicionarNovaAba()` e `atualizarPagina()`.


### `Classe`

As classes são a implementações das interface no software, ou seja, o cumprimento dos contratos firmados nas interfaces.
As classes são intanciadas na classe principal (IPhone). As classes criadas foram: 

### `Reprodutor`

A classe `Reprodutor.java` implementa os métodos das interface `ReprodutorMusical.java`. Também é possível nas classes
criarem atributos (Variáveis) que podem ser utilizadas nos métodos, o atributo criado foi `musica(String)` que serve
para o caminho na qual a música se encontra no IPhone.

### `Telefone.java`

A classe `Telefone.java` implementa os métodos das interface `AparelhoTelefonico.java`. Também é possível nas classes
criarem atributos (Variáveis) que podem ser utilizadas nos métodos, o atributo criado foi `numero(String)` que serve
para armazenar o número de telefone na qual deseja ligar ou enviar correio de voz no IPhone.

### `Navegador`

A classe `Navegador.java` implementa os métodos das interface `NavegadorInternet.java`. Também é possível nas classes
criarem atributos (Variáveis) que podem ser utilizadas nos métodos, o atributo criado foi `url(String)` que serve
para armazenar o endereço de internet a ser utilizado no métodos.


## Como utilizar o repositório
* Faça um clone utilizando os comando do git ou fork para seu repositório. Também é possível fazer o download direto
clicando no botão `<> Code | Download ZIP`. Após baixá-lo descompacte na pasta desejada.
* Escolha a IDE de sua preferência (Eclipse, VSCode, Intellij, etc) e abra o projeto.
* Utilize o código fonte da maneira que desejar, podendo melhorar ou implementar mais fucionalidades. Se possível 
faça o envio das melhorias para este repositório para ajudar mais pessoas.