public class App {
    public static void main(String[] args) throws Exception {
        // ejercicio 26 tema 4
        // pide precio entrada en fncn de persona y día semana
        // miercoles precio es 5;jueves dia en pareja por lo que si entradapara dos es
        // 11 tarjeta cine turing 10%

        System.out.println("Venta de entradas CineCinoso");
        // pedimos el numero de entradas
        System.out.print("Número de entradas deseadas ");
        int entrada = Integer.parseInt(System.console().readLine());
        System.out.println(entrada + " Entradas");
        // pedimos el dia para ver si se aplican decuentos
        System.out.print("""
                    Introduzca el día de la semana:
                    Si es Miércoles: 1
                    Si es Jueves: 2
                    Si es cualquiero otro día: 3
                """);
        int dia = Integer.parseInt(System.console().readLine());
        // preguntamos si se posee tarjeta de descuento
        System.out.println("""
                ¿Tiene tarjeta socio de CineCinoso?
                Sí: 1
                No: 2
                """);
        int trajeta = Integer.parseInt(System.console().readLine());

        // desarrollamos el codigo para el día
        int precio = 0;
        switch (dia) {
            case 1:
                precio = 5;
                break;
            case 2:
                precio = (entrada / 2) * 11;
                if (entrada % 2 != 0) {
                    precio += 6;
                }
                break;
            case 3:
                precio = 8;
                break;
            default:
                System.out.println("Por favor introduzca el número");
                break;
        }
        // me queda el precio si tiene tarjeta
        int desctar = 0;
        switch (trajeta) {
            case 1:
                desctar = 10;
                break;
            case 2:
                desctar = 0;
                break;
            default:
                System.out.println("Por favor introduzcalo con números");
                break;
        }
        // perfecto, nos queda calcular e imprimir el ticket
        int total = precio * entrada;
        double descapl = desctar * 0.1;
        double totaldes = total - descapl;

        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.printf("%-30s %-30", "Aquí tiene sus entradas", "Gracias por su compra");
        System.out.printf("%-30d %-30d", "Entradas individuales", entrada);
        System.out.printf("%-30s %-30d", "Precio de entrada invidual", precio);
        System.out.printf("%-30s %-30d", "Total", total);
        System.out.printf("%-30s %-30s", "Descuento", desctar + "%");
        System.out.printf("%-30s %-30d", "A pagar", totaldes);

    }

}
