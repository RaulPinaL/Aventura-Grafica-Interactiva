package aventura.app;

import java.util.Scanner;

/**
 * Clase principal del juego "Tu Propia Aventura".
 * Esqueleto para la Misión 1 (UD1-UD3).
 * VUESTRO TRABAJO es rellenar todos los TODO
 */
public class juego {

    // --- NÚCLEO: Definición de Datos (FASE 1) ---
    // Esta parte os la damos HECHA. Es el "contrato" del núcleo.

    private static String descripcionJuego = "Tras un agotador día de exámenes, te notifican la empresa a la que irás de prácticas. Es una empresa frigorífica.   " +
            "Sin mucho ahínco, te animas a visitarla para ver que se cuece. Al entrar notas un aire gélido recorriendo tu cuerpo. " +
            "Cuando te quieres dar cuenta la puerta estaba cerrada, sin hacer un atisbo de ruido. No sabes como ha podido pasar, ni si ha sido obra de alguien. Solo sabes que tienes que salir antes de morir congelado. ";

    // El mapa de habitaciones.
    // TODO: (Skin) ¡Rellenad esto con vuestras descripciones!
    private static String[] habitaciones = {
            "Estás en la sala del pescado, rodeado de besugos. Hay una puerta a la IZQUIERDA y ARRIBA.",  // Posición 0
            "Estás en la sala de la izquierda, donde se encuentran colgando dos trozos de vacas y en una esquina un 'cuerpo' . Puedes registrar el cuerpo o ir de vuelta hacia la DERECHA.", // Posición 1
            "Estás en la sala de arriba, donde hay una mesa... En la habitación has visto una 'caja' en una mesa y una nota.", // Posición 2

    private static String[] habitacones = {
            "Estás en el almacen de pescado. Hay una habitación a la DERECHA.",
            "Estás en el almacen central, Hay una habitación a  la IZQUIERDA y DERECHA",
            "Estás en el almacen carne. Hay una habitación a la IZQUIERDA"
    };


    // Los objetos que hay en cada habitación.
// TODO: (Skin) Rellenad esto con vuestros objetos
    private static String[][] objetosMapa = {
            {"cuchillo-carnicero", "crital-roto"},           // Objetos en Habitación 0
            {"cerdoColgando", "nota"},           // Objetos en Habitación 1
            {"llave", "cadaver"},      // Objetos en Habitación 2
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];

    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación

// --- FIN DE LA DEFINICIÓN DE DATOS ---

    private static final char IZQUIERDA = 'A';
    private static final char DERECHA = 'D';
    private static final char ARRIBA = 'W';
    private static final char ABAJO = 'S';

    private static void jugando() {
        boolean jugando = false;
    }

    public static void main(String[] args) {
        // Puedes utilizar la clase MiEntradaSalida, que viviría en el paquete io
        Scanner scanner = new Scanner(System.in);
        boolean jugando = false;

        System.out.println("¡Bienvenido a 'TU PROPIA AVENTURA'!");
        System.out.println("------------------------------------------");

        int Opcion = 0;

        System.out.println("Indique una acción");

        // TODO 1a: Muestra la descripción general del juego
        while(Opcion != 2) {
            System.out.print(">  1: Jugar \n>  2: Salir \n>  3: Descripción del Juego \n>  4: Ayuda");
            Opcion = scanner.nextInt();
            switch (Opcion) {
                case 1:
                    jugando();
                    break;
                case 2:
                    System.out.println("Gracias por jugar");
                    System.exit(0);
                case 3:
                    System.out.println(descripcionJuego);
                    break;
                case 4:
                    //falta terminar los controles para ponerlos aquí
                    System.out.println("");
                default:
                    System.out.println("Tiene que ser un número entre 1-4 ");
            }
        }

                Opcion = scanner.nextInt();

                if (Opcion == 1) {
                    System.out.println(descripcionJuego);
                } else if (Opcion == 2) {
                    System.out.println(descripcionHabitacion1);

                }




                // TODO 1b: Muestra la descripción de la primera habitación
                // Pista: System.out.println(habitaciones[...]);


                // TODO 2: Iniciar el bucle principal del juego (game loop)


                while (jugando) {
                    jugando = false;
                    String posicion = "";
                    System.out.println("Posicion  actual :" + posicion);
                    System.out.println("QQuiere  mover hacia delante?");
                    System.out.println("QQuiere  mover hacia delante?");
                    System.out.println("QQuiere  mover hacia delante?");
                    System.out.println("QQuiere  mover hacia delante?");
                }



            while (!jugando) {

                // TODO 3: Leer el comando del usuario por teclado
                System.out.print("\n> ");
                //String comando = ...;



            /*
            TODO 4: Crear un 'switch' o una estructura 'if-else if'
             para procesar el 'comando' del usuario.
             Debe gestionar como mínimo: "ayuda", "mirar", "inventario",
             "ir derecha", "ir izquierda", "coger [objeto]" y "salir".
             */


            do {
                System.out.println("¿Hacia dónde quieres moverte?");
                System.out.print(IZQUIERDA + ": Izquierda, " + DERECHA + ": Derecha, " + ARRIBA + ": Arriba, " + ABAJO + ": Abajo: ");
                String entrada = scanner.nextLine();
                if (entrada.length() > 0) {
                    opcion = entrada.toUpperCase().charAt(0);
                } else {
                    continue;
                }
            } while (opcion != IZQUIERDA && opcion != DERECHA && opcion != ARRIBA && opcion != ABAJO);

            return opcion;
        }


        System.out.println("¡Gracias por jugar!");
        scanner.close();
    }

}

    /*
    (Opcional - Buenas Prácticas)
    Si el 'switch' se vuelve muy grande, podéis crear métodos privados
    para organizar el código, por ejemplo:
    private static void procesarComandoCoger(String comando) { ... }
    private static void mostrarInfoHabitacion() { ... }
    */
