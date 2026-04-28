package aplicacao;
import entidades.Celular;
import java.util.Scanner;

public class AplicacaoCelular {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Informe a marca do celular: ");
		String marca = teclado.nextLine();
		
		System.out.print("Informe o modelo do celular: ");
		String modelo = teclado.nextLine();
		
		System.out.print("Informe o preço do celular: ");
		double preco = teclado.nextDouble();
		
		Celular celular1 = new Celular(marca, modelo, preco);
		
		celular1.carregar(30);
		System.out.println(celular1);
	}
	
}
