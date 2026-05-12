public class HorarioAcademico implements Imprimible{
    public int cantidadMaterias;
    @Override
    public void imprimir() {
        System.out.println("Cantidad de materias de horario: "+cantidadMaterias);
    }
}
