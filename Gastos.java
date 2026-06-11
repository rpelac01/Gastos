java.util.Scanner;

public class Gastos(){


public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    boolean salir = false;
    while(!salir){
        System.out.println("1-Introducir gasto\n2-Ver gastos\n3-Salir");
        String opcion = scanner.nextLine();
        if(opcion.equals("1")){
            System.out.print("Introduce la cantidad (ej: 15.50): ");
            String cantidad = scanner.nextLine();
            System.out.print("Introduce la categoría (ej: Comida, Ocio): ");

        }else if(opcion.equals("2")){

        }else if(opcion.equals("3")){
            salir = true;
        }else{
            System.out.println("Introduce numero valido");
        }
    }
}
}