package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.TelaCalculadora;

public class App extends Application {
	
	@Override
	public void start(Stage palco) {
		
		//Instancia classe de visualização do pacote view
		TelaCalculadora tela = new TelaCalculadora();
		
		//Utiliza o layout criado por view e coloca na cena
		Scene cena = new Scene(tela.criarConteudo(),350,250);
		
		//Configura o stage e exibe tudo
		palco.setTitle("Calculadora de IMC");
		palco.setScene(cena);
		palco.show();
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
