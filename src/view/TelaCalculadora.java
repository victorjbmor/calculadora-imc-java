package view;

import controller.IMCController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class TelaCalculadora {

	private IMCController controller;
	
	public TelaCalculadora() {
		this.controller = new IMCController();
	}
	
	public Parent criarConteudo() {
		
		// Labels e TextFields
		Label etiquetaPeso = new Label("Peso:");
		TextField campoPeso = new TextField();
		campoPeso.setPromptText("Peso em kg (ex: 70.0)");
		
		Label etiquetaAltura = new Label("Altura:");
		TextField campoAltura = new TextField();
		campoAltura.setPromptText("Altura em m (ex: 1.70)");
		
		Label etiquetaResultado = new Label();
		
		// Botão para calcular
		Button botaoCalcular = new Button("Calcular IMC");
		
		// Evento do botão (chama o controller)
		botaoCalcular.setOnAction (e -> {
			String pesoTexto = campoPeso.getText();
			String alturaTexto = campoAltura.getText();
			
			//Controller fazendo a conversão, chama Model e entrega o texto pronto
			String resultado = controller.processarCalculo(pesoTexto,alturaTexto);
			etiquetaResultado.setText(resultado);
		});
		
		// Layout Vertical
		VBox layout = new VBox(10, etiquetaPeso, campoPeso, etiquetaAltura, campoAltura, botaoCalcular, etiquetaResultado);
        layout.setPadding(new Insets(15));
        layout.setAlignment(Pos.CENTER);
        
        return layout;
	}
}
