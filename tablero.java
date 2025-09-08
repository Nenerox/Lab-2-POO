import java.util.ArrayList;
import java.util.random.RandomGenerator;

public class tablero {
    RandomGenerator random = RandomGenerator.getDefault();
    private carta[][] carta;
    private int tamaño;
    
    //simbolos posibles y simbolos ya usados
    private String[] simbolos = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
    private ArrayList<String> simbolosUsados = new ArrayList<>();

    //constructor y validacion del tamaño del tablero
    public tablero(int n) {
        if (n % 2 != 0 || n > 6) {
            throw new IllegalArgumentException("El tamaño del tablero debe ser un multiplo de 2 y menor de 6");
        }
        else {
            this.tamaño = n;
            carta = new carta[n][n];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    carta[i][j] = new carta(null);
                }
            }
        }
    }
    
    //metodo para poner los simbolos aleatoriamente en el tablero
    public void ponerSimbolos(int tamaño) {
        int cartasConSimbolo = 0;
        int totalCartas = (tamaño * tamaño);
        while (cartasConSimbolo < totalCartas) {
            int fila1 = random.nextInt(tamaño);
            int columna1 = random.nextInt(tamaño);
            int fila2 = random.nextInt(tamaño);
            int columna2 = random.nextInt(tamaño);
            String simbolo = simbolos[random.nextInt(simbolos.length)];
        if (simbolosUsados.contains(simbolo) == false &&(fila1 != fila2 || columna1 != columna2) && carta[fila1][columna1].getSimbolo() == null && carta[fila2][columna2].getSimbolo() == null) {
            carta[fila1][columna1].setSimbolo(simbolo);
            carta[fila2][columna2].setSimbolo(simbolo);
            simbolosUsados.add(simbolo);
            cartasConSimbolo += 2;
            }
        }
    }

//getters y setters
    public boolean getVolteada(int fila, int columna) {
        return carta[fila][columna].getVolteada();
    }
    public int getTamaño() {
        return tamaño;
    }
    public carta getCarta(int fila, int columna) {
        return carta[fila][columna];
    }

    public void setVolteada(int fila, int columna, boolean volteada) {
        carta[fila][columna].setVolteada(volteada);
    }
}