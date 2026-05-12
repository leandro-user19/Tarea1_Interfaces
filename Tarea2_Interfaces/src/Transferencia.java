public class Transferencia implements Pagable{
    @Override
    public void ProcesarPago(double monto) {
        if (monto > 0) {
            double total = monto + (monto * 0.15);
            System.out.println("Total a pagar: " + total);
        } else {
            System.out.println("Monto inválido");
        }
    }
}
