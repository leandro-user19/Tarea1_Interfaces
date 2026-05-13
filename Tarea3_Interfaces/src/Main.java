import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Cajero c1 = new Cajero("Leandro", "4567");
        Administrador a1 = new Administrador("usuario", "1234");
        Supervisor s1 = new Supervisor("admin", "1234");

        int opcion;

        System.out.println("\n=== MENÚ ===");
        System.out.println("1. Cajero");
        System.out.println("2. Administrador");
        System.out.println("3. Supervisor");

        System.out.print("Seleccione una opción: ");
        opcion = sc.nextInt();

        switch (opcion){

            case 1:
                if(c1.iniciarSesion("Leandro", "4567")) {
                    System.out.println("Correcto");
                    c1.gestionarDatos();
                } else {
                    System.out.println("Incorrecto");
                }
                break;
            case 2:
                if(a1.iniciarSesion("usuario", "1234")) {
                    System.out.println("Correcto");
                    a1.gestionarDatos();
                    a1.generarReporte();
                } else {
                    System.out.println("Incorrecto");
                }
                break;
            case 3:
                if(s1.iniciarSesion("admin", "1234")) {
                    System.out.println("Correcto");
                    s1.generarReporte();
                } else {
                    System.out.println("Incorrecto");
                }
                break;
        }

    }
}
