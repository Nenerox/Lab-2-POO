public class carta {
    private String simbolo;
    private boolean volteada = false;
    
    public carta(String simbolo) {
        this.simbolo = simbolo;
    }
    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }
    public String getSimbolo() {
        return simbolo;
    }
    public boolean getVolteada() {
        return volteada;
    }
    public void setVolteada(boolean volteada) {
        this.volteada = volteada;
    }
}