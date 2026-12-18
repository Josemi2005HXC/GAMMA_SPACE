import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;
import util.LectorConsola;
import util.ColoresANSI;

public class GAMMA_SPACE {
    public static void main(String[] args)  {
        Scanner scanner=new Scanner(System.in);

        Random random=new Random();

        String[] ESPECIES = {
            "Mutante",
            "Tecno-mancer",
            "Humano",
            "Enano burgano",
            "Raptor",
            "Robot"
        };

        String[] CLASES = {
            "Tirador",
            "Guerrero",
            "Brujo"
        };

        


        System.out.println(AMARILLO);
        System.out.print("███   ███  █   █ █   █  ███      ████ ████   ███   ███  █████ \n" + 
                        "█     █   █ ██ ██ ██ ██ █   █    █     █   █ █   █ █     █     \n" + 
                        "█  ██ █████ █ █ █ █ █ █ █████     ███  ████  █████ █     ████  \n" + 
                        "█   █ █   █ █   █ █   █ █   █        █ █     █   █ █     █     \n" + 
                        " ███  █   █ █   █ █   █ █   █    ████  █     █   █  ███  █████ ");
        System.out.println(RESET + "\n");

        int opcionMenuinicial;

        do{
            System.out.println(AZUL + "+==================+" + RESET);
            System.out.println(AZUL + "|       MENU       |" + RESET);
            System.out.println(AZUL + "|==================|" + RESET);
            System.out.println(VERDE + "+==================+" + RESET);
            System.out.println(VERDE + "|   <<OPCIONES>>   |" + RESET);
            System.out.println(VERDE + "+==================+" + RESET);
            System.out.println(VERDE + "| EMPEZAR: 1       |" + RESET);
            System.out.println(VERDE + "| GUIA: 2          |" + RESET);
            System.out.println(VERDE + "| SALIR: 3         |" + RESET);
            System.out.println(VERDE + "+==================+" + RESET);
            System.out.println("\n");

            System.out.print(AMARILLO + "Seleccione una opcion: " + RESET);
            opcionMenuinicial = scanner.nextInt();

            if (opcionMenuinicial <=0 || opcionMenuinicial >=4) {
                System.out.println(ROJO + "OPCION NO VALIDA" + RESET);
            }

        }while(opcionMenuinicial <= 0 || opcionMenuinicial >= 4);

        switch (opcionMenuinicial) {
            case 1:
                
                break;

            case 2:
                System.out.println("\n");
                System.out.println(AZUL + "+================================+" + RESET);
                System.out.println(AZUL + "|            <<GUIA>>            |" + RESET);
                System.out.println(AZUL + "+================================+" + RESET);
            
            case 3:
                System.out.println(NARANJA +  "Hasta la proxima, viajero..." + RESET);
                break;
        }
        





    }
}