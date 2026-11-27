package sin_srp;

public class Main {
    public static void main(String[] args) {
        // ERROR DE DISEÑO: Un solo objeto concentra todo el comportamiento del sistema.
        Factura factura = new Factura("Carlos Pérez", 100000);

        System.out.println("=== EJECUCIÓN SIN SRP ===");
        System.out.println("Total calculado: $" + factura.calcularTotal());

        // ERROR: Si solo quisieras probar el cálculo en un test unitario, esta clase
        // igual arrastra dependencias de base de datos y correo.
        factura.guardarEnBaseDeDatos();
        factura.enviarPorCorreo("carlos@ejemplo.com");
    }
}
