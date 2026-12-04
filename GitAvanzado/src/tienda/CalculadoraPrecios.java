package tienda;

public class CalculadoraPrecios {

	public static void mostrarBienvenida() {
 		System.out.println("Bienvenido a nuestra tienda");
	}
	
	public static double calcularIVA(double precio) {
		 return precio * 0.21;
	}
	
	public static double calcularGastosEnvio(double precio) {
		double envio = 5;
		precio += envio;
		return precio;
	}
	
	public static double calcularPrecioFinal(double precio) {
		return precio + calcularIVA(precio);
	}
	
	public static double calcularTotalCompra(double precioUnitario, int cantidad) {
		double total = precioUnitario * cantidad;
		return total;
	}
	
	public static double aplicarDescuento(double precio, double descuento) {
		precio -= (precio*(descuento/100)); 
		return precio;
	}
	
	public static void main(String[] args) {
		double precio = 100;
		System.out.println("Precio base: " + precio);
		System.out.println("IVA: " + calcularIVA(precio));
		System.out.println("Precio final: " +
		calcularPrecioFinal(precio));
		System.out.println(aplicarDescuento(100, 10));
		System.out.println(calcularTotalCompra(25, 4));
	}
	
	
	
	
}
