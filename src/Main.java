import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Certificado c1 = new Certificado();
        System.out.println("Ingrese el tipo de certificado: ");
        c1.tipoCertificado=sc.nextLine();

        ActaNotas a1 = new ActaNotas();
        System.out.println("Ingrese el nombre del acta de notas: ");
        a1.nombre=sc.nextLine();

        HorarioAcademico h1 = new HorarioAcademico();
        System.out.println("Cuantas materias tiene su horario: ");
        h1.cantidadMaterias=sc.nextInt();

        System.out.println("----Sistema academico de documentos----");
        System.out.println("Certificado: "+c1.tipoCertificado);
        System.out.println("Acta de notas: "+a1.nombre);
        System.out.println("Horario academico: "+h1.cantidadMaterias);


    }
}
