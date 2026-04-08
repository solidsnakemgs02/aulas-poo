package aulasPOO;
public class TesteDosCarros {

	public static void main(String[] args) {
		Carro meuCarro01 = new Carro();
		Carro meuCarro02 = new Carro();
		Carro meuCarro03 = new Carro();
		
		meuCarro01.setPlaca("QXE2G66");
		meuCarro02.setPlaca("FXE2G86");
		meuCarro03.setPlaca("ZXE2G77");
	
		meuCarro01.setChassi("KXJ14ERREW93AS");
		meuCarro02.setChassi("XYZ4ERREW93AS7");
		meuCarro03.setChassi("WWW14ERREW93AS");
		
		System.out.println("Placa = " + meuCarro01.getPlaca());
		System.out.println("Placa = " + meuCarro02.getPlaca());
		System.out.println("Placa = " + meuCarro03.getPlaca());
		
		System.out.println("Chassi carro 01 = " + meuCarro01.getChassi());
		System.out.println("Chassi carro 02 = " + meuCarro02.getChassi());
		System.out.println("Chassi carro 03 = " + meuCarro03.getChassi());
	}
}
