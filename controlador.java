public class controlador {
    
    private String Jugador1 = "Jugador 1";
    private String Jugador2 = "Jugador 2";
    private int puntajeJugador1 = 0;
    private int puntajeJugador2 = 0;
    private String turno = Jugador1;
    public tablero tablero;
    private int fila1, columna1, fila2, columna2;

    //se crea el tablero y se ponen los simbolos aleatoriamente
    public void crearTablero(int tamaño) {
        tablero = new tablero(tamaño);
        tablero.ponerSimbolos(tamaño);
    }

    //metodos para voltear cartas y guardar su posiciones
    public boolean voltearCarta1(int fila, int columna) {
        if (tablero.getVolteada(fila, columna) == false) {
            tablero.setVolteada(fila, columna, true);
            fila1 = fila;
            columna1 = columna;
            return true;
        }
        return false;
    }
    public boolean voltearCarta2(int fila, int columna) {
        if (tablero.getVolteada(fila, columna) == false) {
            tablero.setVolteada(fila, columna, true);
            fila2 = fila;
            columna2 = columna;
            return true;
        }
        return false;
    }
    
    //metodo para verificar si las cartas son iguales y actualizar puntajes y turnos
    public boolean verificarPareja() {
        if (tablero.getCarta(fila1, columna1).getSimbolo().equals(tablero.getCarta(fila2, columna2).getSimbolo())) {
            if (turno.equals(Jugador1)) {
                puntajeJugador1++;
            }
            else {
                puntajeJugador2++;
            }
            return true;
        }
        else {
            tablero.setVolteada(fila1, columna1, false);
            tablero.setVolteada(fila2, columna2, false);
            if (turno.equals(Jugador1)) {
                turno = Jugador2;
            }
            else {
                turno = Jugador1;
            }
            return false;
        }
    }

    //getters
    public String getTurno() {
        return turno;
    }
    public int getPuntajeJugador1() {
        return puntajeJugador1;
    }
    public int getPuntajeJugador2() {
        return puntajeJugador2;
    }

    //metodo para verificar si el juego ha terminado
    public boolean terminarJuego() {
        return ((puntajeJugador1 + puntajeJugador2)*2 == tablero.getTamaño()*tablero.getTamaño());
    }
}