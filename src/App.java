
import java.util.Scanner;

class Producto {
    // Atributos de la venta (Variables)
    private String nombre;
    private double precioUnitario;
    private int cantidadVendida;
    private double totalVenta;

    // Constructor

    public Producto(int cantidadVendida, String nombre, double precioUnitario, double totalVenta) {
        this.cantidadVendida = cantidadVendida;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.totalVenta = precioUnitario * cantidadVendida;
        


    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getCantidadVendida() {
        return cantidadVendida;
    }

    public void setCantidadVendida(int cantidadVendida) {
        this.cantidadVendida = cantidadVendida;
    }

    public double getTotalVenta() {
        return totalVenta;
    }

    public void setTotalVenta(double totalVenta) {
        this.totalVenta = totalVenta;
    }



}
public class App {
    public static void main(String[] args) throws Exception {
        //variables para mostrar en consola
        double totalGeneralDia = 0.0;
        int productosVentasAltas = 0;
        int productosVentasBajas = 0;

        //para imprimir en cosola

        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================================================");
        System.out.println("       sistema de ventas del dia  ¡Registro de ventas!"         );
        System.out.println("===============================================================");

        // CICLO REPETITIVO WHILE

        boolean continuar = true;

        while (continuar) {
            System.out.println(  "\n--- Nuevo Producto ---");
            // Solicitar datos del producto
            System.out.print("Ingrese el nombre del producto: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingrese el precio unitario del producto vendido: ");
            //manejo de excepciones
            double precio = Double.parseDouble(scanner.nextLine());

            System.out.print("Ingrese la cantidad de articulos vendidos: ");
            int cantidad = Integer.parseInt(scanner.nextLine());

            // Crear objeto Producto

            Producto Venta = new Producto(cantidad, nombre, precio, 0.0);
            Double totalVenta = Venta.getTotalVenta();

            // Mostrar total de la venta del producto

            System.out.printf("Total de la venta del producto %s: $%.2f%n",
                 nombre, totalVenta);

                 // Actualizar totales del dia

            totalGeneralDia += totalVenta;

            // Contar productos segun ventas altas o bajas
            if (totalVenta >=100000.00) { // condicion de ventas altas
                productosVentasAltas++;
            } else if (totalVenta <50000.00) { // condicion de ventas bajas
                productosVentasBajas++;
            }
            // Preguntar si desea registrar otro producto
            System.out.print("\n¿Desea registrar otro producto?);  ");
            System.out.print("\n presiona enter para continuar o  (n) para salir: ");
            String respuesta = scanner.nextLine();
            if (respuesta.equals("n")||respuesta.equals("salir")) {
                continuar = false;

            }
        }
        // cierre del scanner
        scanner.close();

        // Mostrar resumen del dia
        System.out.println("\n===============================================================");
        System.out.println("\n                Resumen del Dia de Ventas                      ");
        System.out.println("\n===============================================================");

        System.out.printf("Total General del Dia: $%.2f%n", totalGeneralDia);
        System.out.printf("Cantidad de Productos con Ventas Altas (>= $100,000.00): %d%n", productosVentasAltas);
        System.out.printf("Cantidad de Productos con Ventas Bajas (< $50,000.00): %d%n", productosVentasBajas); 
        System.out.println("\n====================================");

        // ciclo adicional para finalizar el programa
if (totalGeneralDia >=500000.00) {
    System.out.println("\n ¡Buen día de ventas!");
} else if (totalGeneralDia >=200000.00){
    System.out.println("\n ¡Día de ventas regular!");
    
} else { // menor a 200000
    System.out.println("\n ¡Pocas ventas hoy!");


}

        System.out.println("\n===================================");


    }
}
