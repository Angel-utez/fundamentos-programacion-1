
package bot;

public class LogicaBot {

    private String[] nombres = new String[30];
    private double[] precios = new double[30];
    private int[] existencias = new int[30];

    private int contador = 0;
    private int estado = 0;
    private String nombreTemporal = "";
    private int productoTemporal = -1;
    private boolean activo = false;

    public String responder(String mensaje) {

        mensaje = mensaje.trim();
        String texto = mensaje.toLowerCase();

        if (texto.equals("hola") || texto.equals("menu")) {
            activo = true;
            estado = 0;
            return menu();
        }

        if (!activo) return "";

        if (texto.equals("cancelar")) {
            estado = 0;
            return "Operacion cancelada.\n\n" + menu();
        }

        switch (estado) {

            case 0:
                switch (texto) {
                    case "1":
                        if (contador == 30)
                            return "Inventario lleno.\n\n" + menu();

                        estado = 1;
                        return "Escribe el nombre del producto:";

                    case "2":
                        return mostrarInventario();

                    case "3":
                        estado = 4;
                        return "Escribe el producto que deseas buscar:";

                    case "4":
                        estado = 5;
                        return "Escribe el producto que deseas vender:";

                    case "5":
                        return reporte();

                    case "6":
                        activo = false;
                        return "Gracias por utilizar el inventario.";

                    default:
                        return "Opcion no valida.\n\n" + menu();
                }

            case 1:
                if (mensaje.isEmpty())
                    return "Escribe un nombre valido:";

                nombreTemporal = mensaje;
                estado = 2;
                return "Escribe el precio:";

            case 2:
                try {
                    double precio = Double.parseDouble(texto);

                    if (precio <= 0)
                        return "El precio debe ser mayor que 0:";

                    precios[contador] = precio;
                    estado = 3;
                    return "Escribe la existencia:";

                } catch (NumberFormatException e) {
                    return "Escribe un precio valido:";
                }

            case 3:
                try {
                    int cantidad = Integer.parseInt(texto);

                    if (cantidad < 0)
                        return "La existencia no puede ser negativa:";

                    nombres[contador] = nombreTemporal;
                    existencias[contador] = cantidad;
                    contador++;
                    estado = 0;

                    return "Producto agregado correctamente.\n\n"
                            + "Nombre: " + nombreTemporal
                            + "\nPrecio: $" + precios[contador - 1]
                            + "\nExistencia: " + cantidad
                            + "\n\n" + menu();

                } catch (NumberFormatException e) {
                    return "Escribe una cantidad valida:";
                }

            case 4:
                int encontrado = buscarProducto(mensaje);
                estado = 0;

                if (encontrado == -1)
                    return "Producto no encontrado.\n\n" + menu();

                return "Producto: " + nombres[encontrado]
                        + "\nPrecio: $" + precios[encontrado]
                        + "\nExistencia: " + existencias[encontrado]
                        + "\n\n" + menu();

            case 5:
                productoTemporal = buscarProducto(mensaje);

                if (productoTemporal == -1) {
                    estado = 0;
                    return "Producto no encontrado.\n\n" + menu();
                }

                nombreTemporal = nombres[productoTemporal];
                estado = 6;

                return "Producto: " + nombreTemporal
                        + "\nExistencia: " + existencias[productoTemporal]
                        + "\n¿Cuantas piezas deseas vender?";

            case 6:
                try {
                    int cantidad = Integer.parseInt(texto);

                    if (cantidad <= 0)
                        return "Escribe una cantidad mayor que 0:";

                    if (cantidad > existencias[productoTemporal]) {
                        estado = 0;
                        return "No hay suficientes piezas.\n\n" + menu();
                    }

                    existencias[productoTemporal] -= cantidad;
                    estado = 0;

                    return "Venta realizada.\n"
                            + "Producto: " + nombreTemporal
                            + "\nVendidas: " + cantidad
                            + "\nRestantes: " + existencias[productoTemporal]
                            + "\n\n" + menu();

                } catch (NumberFormatException e) {
                    return "Escribe una cantidad valida:";
                }
        }

        estado = 0;
        return menu();
    }

    private String menu() {
        return "===== INVENTARIO =====\n\n"
                + "1. Agregar producto\n"
                + "2. Mostrar inventario\n"
                + "3. Buscar producto\n"
                + "4. Vender\n"
                + "5. Reporte\n"
                + "6. Salir\n\n"
                + "Selecciona una opcion:";
    }

    private String mostrarInventario() {

        if (contador == 0)
            return "Inventario vacio.\n\n" + menu();

        String resultado = "===== INVENTARIO =====\n\n";

        for (int i = 0; i < contador; i++) {
            resultado += nombres[i]
                    + "\nPrecio: $" + precios[i]
                    + "\nExistencia: " + existencias[i] + "\n\n";
        }

        return resultado + menu();
    }

    private int buscarProducto(String nombre) {

        for (int i = 0; i < contador; i++) {
            if (nombres[i].equalsIgnoreCase(nombre.trim()))
                return i;
        }

        return -1;
    }

    private String reporte() {

        double total = 0;
        double mayor = 0;
        int posicion = 0;

        for (int i = 0; i < contador; i++) {

            total += precios[i] * existencias[i];

            if (precios[i] > mayor) {
                mayor = precios[i];
                posicion = i;
            }
        }

        if (contador == 0)
            return "Inventario vacio.\nValor total: $0.00\n\n" + menu();

        return "===== REPORTE =====\n\n"
                + "Valor total: $"
                + String.format(java.util.Locale.US, "%.2f", total)
                + "\nProducto mas caro: " + nombres[posicion]
                + "\nPrecio: $" + precios[posicion]
                + "\n\n" + menu();
    }
}
