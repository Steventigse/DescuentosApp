public class CalculoDescuento {

    // Versión principal: recibe monto y porcentaje
    public static double calcular_descuento(double montoCompra, double porcentajeDescuento) {
        double descuento = montoCompra * (porcentajeDescuento / 100.0);
        return descuento;
    }

    // Versión con porcentaje por defecto (10%)
    public static double calcular_descuento(double montoCompra) {
        return calcular_descuento(montoCompra, 10.0);
    }

    public static void main(String[] args) {
        // Llamada 1: solo monto (usa 10% por defecto)
        double monto1 = 200.0;
        double desc1  = calcular_descuento(monto1);
        double total1 = monto1 - desc1;

        // Llamada 2: monto + porcentaje explícito
        double monto2 = 500.0;
        double desc2  = calcular_descuento(monto2, 15.0);
        double total2 = monto2 - desc2;

        // Salida formateada
        System.out.println("=== Cálculo de Descuentos ===");
        System.out.printf("Compra 1 -> Monto: $%.2f | Descuento (10%%): $%.2f | Total a pagar: $%.2f%n",
                          monto1, desc1, total1);
        System.out.printf("Compra 2 -> Monto: $%.2f | Descuento (15%%): $%.2f | Total a pagar: $%.2f%n",
                          monto2, desc2, total2);
    }
}
