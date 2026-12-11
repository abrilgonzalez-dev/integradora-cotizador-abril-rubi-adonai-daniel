import java.util.Scanner;
public class ProyectoIntegrador {
    public class EmpresaDeCableado {


        static Scanner teclado = new Scanner(System.in);

        // MATERIALES
        static String[] claves = new String[100];
        static String[] nombres = new String[100];
        static double[] precios = new double[100];

        static int totalMateriales = 0;

        // cotizaciones
        static int cotizacionesHechas = 0;
        static double montoTotalCotizado = 0;

        public static void main(String[] args) {
            if (iniciarSesion()) {
                menuPrincipal();
            } else {
                System.out.println("\nYa no tienes mas intentos. Lo siento :(");
            }
        }

        // incia secion
        public static boolean iniciarSesion() {
            String usuarioCorrecto = "david";
            String contraseñaCorrecta = "1";

            for (int intento = 1; intento <= 3; intento++) {
                System.out.println("=°=°=°=°INICIAR SESIÓN =°=°=°=°");
                System.out.print("\nUsuario: ");
                String usuario = teclado.nextLine();
                System.out.print("\nContraseña: ");
                String contraseña = teclado.nextLine();

                if (usuario.equals(usuarioCorrecto) && contraseña.equals(contraseñaCorrecta)) {
                    System.out.println("Bienvenido!!!!");
                    return true;
                }
                System.out.println("\nTu usuario o contraseña estan mal,vuelve a intentar otra vez  " + intento + " de 3.");
            }
            return false;
        }

        // Menu principal
        public static void menuPrincipal() {
            boolean salir = false;

            while (salir == false) {
                System.out.println("\n\n°=°=° MENÚ PRINCIPAL °=°=°");
                System.out.println("1. Registrar material");
                System.out.println("2. Mostrar lista de materiales");
                System.out.println("3. Buscar material por clave");
                System.out.println("4. Modificar precio de un material");
                System.out.println("5. Realizar cotización");
                System.out.println("6. Salir");
                int opcion;

                System.out.print("\nElige una opción: ");
                if (teclado.hasNextInt()) {
                    opcion = teclado.nextInt();
                    teclado.nextLine();
                } else {
                    System.out.println("\nesta no es una opcion,(solo hay de la 1 a la 6).");
                    teclado.nextLine();
                    continue;
                }

                switch (opcion) {
                    case 1:
                        if (totalMateriales == 100) {
                            System.out.println("\nYa no hay espacio para más materiales.");
                            break;
                        }

                        System.out.print("\nClave del material: ");
                        String clave = teclado.nextLine();

                        // ver si la clave existe
                        boolean existe = false;
                        for (int i = 0; i < totalMateriales; i++) {
                            if (claves[i].equals(clave)) {
                                existe = true;
                            }
                        }

                        if (existe == true) {
                            System.out.println("\notro material ya tiene esa clave . Crea una diferente .");
                            break;
                        }

                        System.out.print("\nNombre del material: ");
                        String nombre = teclado.nextLine();
                        double precio;

                        do {
                            System.out.print("\nCosto: ");

                            while (!teclado.hasNextDouble()) {
                                System.out.println("Entrada no válida. Escribe un número.");
                                teclado.nextLine();
                                System.out.print("Costo: ");
                            }

                            precio = teclado.nextDouble();
                            teclado.nextLine();

                            if (precio <= 0) {
                                System.out.println("El precio debe ser mayor que cero.");
                            }

                        } while (precio <= 0);

                        teclado.nextLine();

                        claves[totalMateriales] = clave;
                        nombres[totalMateriales] = nombre;
                        precios[totalMateriales] = precio;
                        totalMateriales++;

                        System.out.println("\nSe agrego el material ;).");
                        break;

                    case 2:
                        if (totalMateriales == 0) {
                            System.out.println("Aun no tienes materiales registrados .");
                            break;
                        }

                        System.out.println("=°=°=°=°LISTA DE MATERIALES =°=°=°=°");
                        for (int i = 0; i < totalMateriales; i++) {
                            System.out.println("Clave: " + claves[i]
                                    + " | Nombre: " + nombres[i]
                                    + " | Precio: $" + precios[i]);
                        }
                        break;

                    case 3:
                        System.out.print("Clave a buscar: ");
                        String claveBuscar = teclado.nextLine();

                        boolean encontrado = false;
                        for (int i = 0; i < totalMateriales; i++) {
                            if (claves[i].equals(claveBuscar)) {
                                System.out.println("Clave: " + claves[i]);
                                System.out.println("Nombre: " + nombres[i]);
                                System.out.println("Precio: $" + precios[i]);
                                encontrado = true;
                            }
                        }

                        if (encontrado == false) {
                            System.out.println("Tu material no se pudo encontrar.");
                        }
                        break;

                    case 4:
                        System.out.print("Clave del material: ");
                        String claveModificar = teclado.nextLine();

                        boolean encontradoModificar = false;
                        for (int i = 0; i < totalMateriales; i++) {
                            if (claves[i].equals(claveModificar)) {
                                System.out.println("Precio actual de " + nombres[i] + ": $" + precios[i]);
                                double nuevoPrecio;

                                do {
                                    System.out.print("Nuevo precio: ");

                                    while (!teclado.hasNextDouble()) {
                                        System.out.println("Entrada no válida. Escribe un número.");
                                        teclado.nextLine();
                                        System.out.print("Nuevo precio: ");
                                    }

                                    nuevoPrecio = teclado.nextDouble();
                                    teclado.nextLine();

                                    if (nuevoPrecio <= 0) {
                                        System.out.println("El precio debe ser mayor que cero.");
                                    }

                                } while (nuevoPrecio <= 0);

                                precios[i] = nuevoPrecio;
                                teclado.nextLine();

                                System.out.println("El precio ha sido cambaido .");
                                encontradoModificar = true;
                            }
                        }

                        if (encontradoModificar == false) {
                            System.out.println("No se encontro tu material");
                        }
                        break;

                    case 5:
                        if (totalMateriales == 0) {
                            System.out.println("Agrega materiales primero");
                            break;
                        }

                        System.out.println("===== NUEVA COTIZACIÓN =====");
                        System.out.print("Nombre del cliente: ");
                        String cliente = teclado.nextLine();
                        System.out.print("Teléfono del cliente: ");
                        String telefono = teclado.nextLine();

                        double importeMateriales = 0;
                        String detalle = "";
                        String otro = "si";

                        // agregar mate
                        while (otro.equalsIgnoreCase("si")) {
                            boolean encontradoCotizar;

                            do {
                                encontradoCotizar = false;

                                System.out.print("Clave del material: ");
                                String claveCotizar = teclado.nextLine();

                                for (int i = 0; i < totalMateriales; i++) {
                                    if (claves[i].equals(claveCotizar)) {

                                        int cantidad;

                                        do {
                                            System.out.print("Cantidad: ");

                                            while (!teclado.hasNextInt()) {
                                                System.out.println("NO es valido . Escribe un número entero.");
                                                teclado.nextLine();
                                                System.out.print("Cantidad: ");
                                            }

                                            cantidad = teclado.nextInt();
                                            teclado.nextLine();

                                            if (cantidad <= 0) {
                                                System.out.println("tu cantidad debe ser mayor que cero.");
                                            }

                                        } while (cantidad <= 0);

                                        double importe = cantidad * precios[i];
                                        importeMateriales = importeMateriales + importe;

                                        detalle = detalle + claves[i] + " | " + nombres[i]
                                                + " | Cantidad: " + cantidad
                                                + " | Importe: $" + importe + "\n";

                                        encontradoCotizar = true;
                                    }
                                }

                                if (encontradoCotizar == false) {
                                    System.out.println("Esta clave no existe. Intenta otra vez.");
                                }

                            } while (encontradoCotizar == false);

                            System.out.print("¿Agregar otro material? (si/no): ");
                            otro = teclado.nextLine();
                        }

                        // datso de la cotizacion
                        int nodos;

                        do {
                            System.out.print("Cantidad de nodos a instalar: ");

                            while (!teclado.hasNextInt()) {
                                System.out.println("tu numero no es valido . Escribe un número entero.");
                                teclado.nextLine();
                                System.out.print("Cantidad de nodos a instalar: ");
                            }

                            nodos = teclado.nextInt();
                            teclado.nextLine();

                            if (nodos <= 0) {
                                System.out.println("tu  cantidad debe ser mayor que cero.");
                            }

                        } while (nodos <= 0);
                        double manoDeObra;

                        do {
                            System.out.print("Costo de la mano de obra: ");

                            while (!teclado.hasNextDouble()) {
                                System.out.println("cantidad no válida. Escribe un número.");
                                teclado.nextLine();
                                System.out.print("Costo de la mano de obra: ");
                            }

                            manoDeObra = teclado.nextDouble();
                            teclado.nextLine();

                            if (manoDeObra <= 0) {
                                System.out.println("El costo debe ser mayor que cero.");
                            }

                        } while (manoDeObra <= 0);

                        // Descuento
                        if (nodos >= 20) {
                            manoDeObra = manoDeObra - (manoDeObra * 0.10);
                            System.out.println("Se aplicó 10% de descuento en la mano de obra.");
                        }

                        double subtotal = importeMateriales + manoDeObra;
                        double iva = subtotal * 0.16;
                        double total = subtotal + iva;

                        // TICKET
                        System.out.println();
                        System.out.println("=°=°=°=°COTIZACIÓN =°=°=°=°");
                        System.out.println("Cliente: " + cliente);
                        System.out.println("Teléfono: " + telefono);
                        System.out.println("°°°°°°Materiales °°°°°°°");
                        System.out.print(detalle);
                        System.out.println("Nodos a instalar: " + nodos);
                        System.out.println("Mano de obra: $" + manoDeObra);
                        System.out.println("Subtotal: $" + subtotal);
                        System.out.println("IVA (16%): $" + iva);
                        System.out.println("TOTAL FINAL: $" + total);

                        //
                        cotizacionesHechas++;
                        montoTotalCotizado = montoTotalCotizado + total;
                        break;

                    case 6:
                        System.out.print("¿Seguro que quieres salir? (si/no): ");
                        String respuesta = teclado.nextLine();

                        if (respuesta.equalsIgnoreCase("si")) {
                            System.out.println("Cotizaciones realizadas: " + cotizacionesHechas);
                            System.out.println("Monto total cotizado: $" + montoTotalCotizado);
                            System.out.println("Hasta luego.");
                            salir = true;
                        }
                        break;

                    default:
                        System.out.println("\n Opcion incorrecta, vuelvelo a intentar.");
                        break;
                }
            }
        }
    }
}
