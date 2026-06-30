package empresa;

public class Principal {

	public static void main(String[] args) {
		Cofre c = new Cofre();
		
		c.add(new Moeda("Euro", 0.5));
		c.add(new Moeda("Euro", 1));
		c.add(new Moeda("Euro", 0.1));
		c.add(new Moeda("Euro", 0.05));
		
		System.out.printf("Valor total do Cofre: %.2f \n", c.calcularTotal());

	}

}
