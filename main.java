
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        controlador controlador = new controlador();
        Scanner scanner = new Scanner(System.in);
        boolean seguirJugando = true;

        //bucle para jugar varias partidas
        while (seguirJugando == true) {
            System.out.println("Ingrese el tamaño del tablero (multiplo de 2 y menor o igual a 10): ");
            int tamaño = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer
            controlador.crearTablero(tamaño);

            //bucle principal del juego
            while (controlador.terminarJuego() == false) {
                System.out.println("Turno de: " + controlador.getTurno());
                System.out.println("Puntaje Jugador 1: " + controlador.getPuntajeJugador1());
                System.out.println("Puntaje Jugador 2: " + controlador.getPuntajeJugador2());

                //mostrar el tablero principal
                System.out.print("  ");
                for (int i = 0; i < tamaño; i++) {
                System.out.print(i + " ");
                }
                System.out.println();
                for (int i = 0; i < tamaño; i++) {
                    System.out.print(i + " ");
                    for (int j = 0; j < tamaño; j++) {
                        if (controlador.tablero.getVolteada(i, j) == false) {
                            System.out.print("- ");
                        } else if (controlador.tablero.getVolteada(i, j) == true) {
                            System.out.print(controlador.tablero.getCarta(i, j).getSimbolo() + " ");
                        }
                    }
                    System.out.println();
                }
                System.out.print("Ingrese fila de la primera carta: ");
                int fila1 = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Ingrese columna de la primera carta: ");
                int columna1 = scanner.nextInt();
                scanner.nextLine();
                if (controlador.voltearCarta1(fila1, columna1) == false)
                    System.out.println("Carta ya volteada, intente de nuevo.");
                else
                    System.out.println("Carta volteada.");
                
                //mostrar el tablero con la primera carta volteada
                System.out.print("  ");
                for (int i = 0; i < tamaño; i++) {
                System.out.print(i + " ");
                }
                System.out.println();
                for (int i = 0; i < tamaño; i++) {
                    System.out.print(i + " ");
                    for (int j = 0; j < tamaño; j++) {
                        if (controlador.tablero.getVolteada(i, j) == false) {
                            System.out.print("- ");
                        } else if (controlador.tablero.getVolteada(i, j) == true) {
                            System.out.print(controlador.tablero.getCarta(i, j).getSimbolo() + " ");
                        }
                    }
                    System.out.println();
                }

                System.out.print("Ingrese fila de la segunda carta: ");
                int fila2 = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Ingrese columna de la segunda carta: ");
                int columna2 = scanner.nextInt();
                scanner.nextLine();
                if (controlador.voltearCarta2(fila2, columna2) == false)
                    System.out.println("Carta ya volteada, intente de nuevo.");
                else
                    System.out.println("Carta volteada.");
                
                //mostrar el tablero con las dos cartas volteadas
                System.out.print("  ");
                for (int i = 0; i < tamaño; i++) {
                System.out.print(i + " ");
                }
                System.out.println();
                for (int i = 0; i < tamaño; i++) {
                    System.out.print(i + " ");
                    for (int j = 0; j < tamaño; j++) {
                        if (controlador.tablero.getVolteada(i, j) == false) {
                            System.out.print("- ");
                        } else if (controlador.tablero.getVolteada(i, j) == true) {
                            System.out.print(controlador.tablero.getCarta(i, j).getSimbolo() + " ");
                        }
                    }
                    System.out.println();
                }

                if (controlador.verificarPareja() == true)
                    System.out.println("Es una pareja! +1 punto.");
                else {
                    System.out.println("No es una pareja.");
                }
                
            }

            //fin del juego y declaracion de ganador
            System.out.println("Juego terminado.");
            if (controlador.getPuntajeJugador1() > controlador.getPuntajeJugador2()) {
                System.out.println("Gana Jugador 1 con " + controlador.getPuntajeJugador1() + " puntos");
            } else if (controlador.getPuntajeJugador1() < controlador.getPuntajeJugador2()) {
                System.out.println("Gana Jugador 2 con " + controlador.getPuntajeJugador2() + " puntos");
            } else {
                System.out.println("Empate.");
            }

            //preguntar si se desea jugar otra partida para reiniciar el juego
            System.out.println("¿Desea jugar otra partida? (s/n)");
            String respuesta = scanner.nextLine();
            if (respuesta.equalsIgnoreCase("s")) {
                seguirJugando = true;
            } else {
                seguirJugando = false;
                System.out.println("Gracias por jugar.");
            }
        }
    }
}