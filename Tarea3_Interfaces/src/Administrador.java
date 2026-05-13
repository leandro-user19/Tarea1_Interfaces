public class Administrador extends Empleado implements Autenticable, Gestionable, Reportable{


    public Administrador(String usuario, String clave) {
        super(usuario, clave);
    }

    @Override
    public boolean iniciarSesion(String usuario, String clave) {
        return this.usuario.equals("admin")&& this.clave.equals("1234");
    }

    @Override
    public void gestionarDatos() {
        System.out.println("Gestionando Datos");
    }

    @Override
    public void generarReporte() {
        System.out.println("Generando Reporte");
    }
}
