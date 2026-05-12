import java.util.Scanner;

public class Main{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    PagoEfectivo e1 = new PagoEfectivo();
    Pagotarjeta t1= new Pagotarjeta();
    Transferencia tr1= new Transferencia();

    int opcion;
    double monto = 0;

    System.out.println("\n=== MENÚ ===");
    System.out.println("1. Efectivo");
    System.out.println("2. Tarjeta");
    System.out.println("3. Transferencia");

    System.out.print("Seleccione una opción: ");
    opcion = sc.nextInt();

    switch(opcion){
        case 1:
            do {
                System.out.println("Ingrese el monto a pagar en efectivo:");
                monto = sc.nextDouble();
                e1.ProcesarPago(monto);
            }while(monto<=0);
            break;
        case 2:
            do {
                System.out.println("Ingrese el monto a pagar en tarjeta:");
                monto = sc.nextDouble();
                t1.ProcesarPago(monto);
            }while(monto<=0);
                break;
        case 3:
            do {
                System.out.println("Ingrese el monto a pagar en trasnferencia:");
                monto = sc.nextDouble();
                tr1.ProcesarPago(monto);
            }while(monto<=0);
                break;
        }
    }
}


