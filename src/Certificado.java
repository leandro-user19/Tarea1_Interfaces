public class Certificado implements Imprimible{
    public String tipoCertificado;
    @Override
    public void imprimir() {
        System.out.println("Su tipo de certificado es: "+tipoCertificado);
    }
}
