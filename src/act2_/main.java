package act2_;

public class main {

	public static void main(String[] args) {
		autoMovil auto1 = new autoMovil();

		auto1.marca = "BMW";

		auto1.modelo = "23";

		auto1.nombreDueno = "Alli";

		auto1.llenarTanque();

		auto1.encender();

		auto1.avanzar();

		auto1.abrirPuerta();

		auto1.mostrarDatos();

		autoMovil auto2 = new autoMovil();

		auto2.marca = "BMW";

		auto2.modelo = "22";

		auto2.nombreDueno = "luz";

		System.out.println(auto2.marca);

	}

}
