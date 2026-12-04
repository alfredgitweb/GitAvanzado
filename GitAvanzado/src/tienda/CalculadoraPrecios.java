package tienda;

public class CalculadoraPrecios {
	public static double calcularIVA(double precio) {
		 return precio * 0.21;
	}
	
	public static double calcularPrecioFinal(double precio) {
		return precio + calcularIVA(precio);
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
	}
	
	
	
	
}
