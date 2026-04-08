package aulasPOO;

public class MeuTesteDoCarro {

	public static void main(String[] args) {
		
		Carro carro01 = new Carro();
		
				
		carro01.setAno(2026);
		carro01.setPlaca("QXE2G66");
		carro01.setFabricante("Porsche");
		carro01.setModelo("911");
		carro01.setCor("preta");
		carro01.setChassi("KXJ14527793AS");

		carro01.setLigado(true);

		System.out.println("Meu carro é um " + 
				carro01.getModelo() + " da marca " +
				carro01.getFabricante() + " do ano de " +
				carro01.getAno() + " e de cor " + 
				carro01.getCor());
		System.out.println("Placa = " + carro01.getPlaca());
		System.out.println("Chassi = " + carro01.getChassi());
	}

}
