import java.util.Scanner;

public class Main 
{
	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		
		int velocidade;
		char continuar;
		
		do{
		    
		System.out.println("             RADAR URBANO   ");
		
		System.out.println("******* Limite da via: 60km/h **********");
		
		System.out.println();
		
		System.out.print("Digite a velocidade:");
		velocidade = leia.nextInt();
		
		System.out.println();
		
		if( velocidade >60){
		    
		    System.out.println("Velocidade acima do permitido: MULTA");
		}
		else{
		    System.out.println("Velocidade dentro do permitido: SEM MULTA");
		        
		}
		
		System.out.println();
		
		System.out.print("Deseja verificar outra velocidade? S/N: ");
		continuar = leia.next().toUpperCase().charAt(0);
		
		}while(continuar == 'S' || continuar == 's');
		
		System.out.println();
		
		System.out.print("      Sistema de Radar encerrado");
		
		
		leia.close();
			
	}
}
