package model;

public class CalculadoraIMC {
	
	private double peso;
	private double altura;
	
	public CalculadoraIMC() {
		
	}
	
	public CalculadoraIMC(double peso, double altura) {
		setPeso(peso);
		setAltura(altura);
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		if (peso <= 0) {
			throw new IllegalArgumentException("O peso deve ser maior que zero!");
		}
		this.peso = peso;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		if (altura <= 0) {
			throw new IllegalArgumentException("A altura deve ser maior que zero");
		}
		this.altura = altura;
	}
	
	public double calcular() {
		if (altura <= 0) {
			throw new IllegalArgumentException("A altura deve ser maior que 0");
		}
		return peso / (altura * altura);
	}
	
	public String obterClassificao() {
		double imc = calcular();
		
		if (imc < 18.5) {
			return "Abaixo do peso";
		} else if (imc < 25.0) {
			return "Peso normal";
		} else if (imc < 30.0) {
			return "Sobrepeso";
		} else if (imc < 35.0) {
			return "Obesidade Grau I";
		} else if (imc < 40.0) {
			return "Obesidade Grau II";
		} else {
			return "Obesidade Grau III (Mórbida)";
		}
	}
	
}
