public class Supervisor extends Empleado implements Autenticable, Reportable{

    public Supervisor(String usuario, String clave) {
        super(usuario, clave);
    }

    @Override
    public boolean iniciarSesion(String usuario, String clave) {
        return this.usuario.equals("admin")&& this.clave.equals("1234");
    }

    @Override
    public void generarReporte() {
        System.out.println("Generando Reporte");

    }
}
