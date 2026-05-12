public class ActaNotas implements Imprimible{
    public String nombre;

    @Override
    public void imprimir() {
        System.out.println("Nombre del acta: "+nombre);
    }
}
