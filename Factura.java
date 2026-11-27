package sin_srp;

// ERROR PRINCIPAL: Esta clase es una "Clase Dios" (God Class).
// Tiene 3 responsabilidades distintas (lógica de negocio, base de datos y correos),
// por lo que tiene 3 razones diferentes para cambiar.
public class Factura {
    private String cliente;   // BIEN: Atributo propio de una factura.
    private double subtotal;  // BIEN: Atributo propio de una factura.

    public Factura(String cliente, double subtotal) {
        this.cliente = cliente;
        this.subtotal = subtotal;
    }

    // BIEN (en principio): Calcular el total sí pertenece a la lógica de negocio de la factura.
    // ERROR DE ACOPLAMIENTO: Al estar mezclada con BD y correos, cualquier cambio en esos
    // otros métodos obliga a tocar y recompilar esta misma clase, arriesgando dañar este cálculo.
    public double calcularTotal() {
        double iva = 0.19;
        return subtotal + (subtotal * iva);
    }

    // ERROR DE SRP (Responsabilidad 2 - Persistencia):
    // Una factura NO debería saber cómo conectarse o guardarse en una base de datos.
    // Si mañana cambias de MySQL a PostgreSQL o a un archivo JSON, tendrás que modificar la clase Factura.
    public void guardarEnBaseDeDatos() {
        System.out.println("Conectando a la base de datos..."); // ERROR: Lógica de infraestructura mezclada con el modelo.
        System.out.println("Factura de " + cliente + " guardada por un total de $" + calcularTotal());
    }

    // ERROR DE SRP (Responsabilidad 3 - Notificaciones):
    // Una factura NO debería encargarse de enviar correos electrónicos.
    // Si mañana te piden enviar la factura por WhatsApp o cambiar el diseño del email,
    // volverás a modificar la clase Factura, aumentando el riesgo de introducir bugs.
    public void enviarPorCorreo(String email) {
        System.out.println("Enviando correo a " + email + "..."); // ERROR: Lógica de mensajería externa dentro del modelo.
        System.out.println("Asunto: Tu factura está lista. Total: $" + calcularTotal());
    }
}
