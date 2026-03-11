package aulaCondicional;

import java.util.Scanner;

public class ExSemana {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int dia;
		
		System.out.println("Informe o número do dia da semana: ");
		dia = ler.nextInt();
		
		if (dia == 1) {
			System.out.println("É domingo!");
		}
		else if (dia == 2){
			System.out.println("É segunda-feira ");
		}
		else if (dia == 3){
			System.out.println("É terça-feira ");
		}
		else if (dia == 4){
			System.out.println("É quarta-feira ");
		}
		else if (dia == 5){
			System.out.println("É quinta-feira ");
		}
		else if (dia == 6){
			System.out.println("É sexta-feira ");
		}
		else if (dia == 7){
			System.out.println("É sábado ");
		}
		else {
			System.out.println("O valor é inválido");
		}
		ler.close();
	}

}
