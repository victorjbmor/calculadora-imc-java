package controller;

import model.CalculadoraIMC;

public class IMCController {
	
	public String processarCalculo(String textoPeso, String textoAltura) {
		try {
			// Conversão dos textos para numeros
			double peso = Double.parseDouble(textoPeso.replace(',', '.'));
			double altura = Double.parseDouble(textoAltura.replace(',', '.'));
			
			// Instancia o Model
			CalculadoraIMC calculadora = new CalculadoraIMC(peso,altura);

			// Executa a logica necessaria
			double imc = calculadora.calcular();
			String grau = calculadora.obterClassificao();
			
			// Retorna String 
			return String.format("Seu imc é: %.2f (%s)", imc, grau);
			
		} catch (NumberFormatException e) {
			// Caso o usuario deixe os campos em branco ou digite algo diferente de numeros
			return "Por favor, insira somente valores válidos para os campos peso e altura.";
			
		} catch (IllegalArgumentException e) {
			// Caso model recuse os dados
			return e.getMessage();
		}
	}
}
	
