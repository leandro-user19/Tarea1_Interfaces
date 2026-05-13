public class Cajero extends Empleado implements Autenticable, Gestionable{


    public Cajero(String usuario, String clave) {
        super(usuario, clave);
    }

    @Override
    public boolean iniciarSesion(String usuario, String clave) {
        return this.usuario.equals("admin")&& this.clave.equals("1234");
    }

    @Override
    public void gestionarDatos() {

    }
}
