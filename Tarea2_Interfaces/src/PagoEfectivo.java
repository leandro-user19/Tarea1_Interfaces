public class PagoEfectivo implements Pagable{
    @Override
    public void ProcesarPago(double monto) {
        if (monto > 0) {
            System.out.println("Pago en efectivo: "+monto);

        } else {
            System.out.println("Monto inválido");
        }
    }
}
