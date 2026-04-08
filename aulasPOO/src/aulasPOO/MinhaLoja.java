package aulasPOO;

import java.util.Scanner;

public class MinhaLoja {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		Carro meuCarro = new Carro();
		
		//Caminhao meuCaminhao = new Caminhao();
		//Drone meuDrone = new Drone();
		
		//meuCaminhao.setCor("Roxo");
		//meuDrone.setCor("Preto");
		
		System.out.println("### Minha Loja ###");
		
		System.out.println ("Insira a cor do seu carro:");
		meuCarro.setCor(sc.nextLine());
		
		System.out.println ("Insira o fabricante: ");
		meuCarro.setFabricante(sc.nextLine());
				
		System.out.println ("Insira o modelo: ");
		meuCarro.setModelo(sc.nextLine());
				
		System.out.println("Meu carro tem as seguinte propridedades:");
		System.out.println("Placa: " + meuCarro.getPlaca());
		System.out.println("Chassi: " + meuCarro.getChassi());
		System.out.println("Cor: " + meuCarro.getCor());
		System.out.println("Fabricante: " + meuCarro.getFabricante());
		System.out.println("Modelo: " + meuCarro.getModelo());
						
		/*System.out.println("As cores dos veículos são: " + 
				meuCaminhao.getCor() + " , " + meuCarro.getCor() +
				" e " + meuDrone.getCor());
		*/
		
		sc.close();
	}

}
