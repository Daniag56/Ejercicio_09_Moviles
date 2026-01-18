public class Terminal {
    int numTlf;
    int tiempoHablado;

    public Terminal(int numTlf) {
        this.numTlf = numTlf;
        this.tiempoHablado = 0;
    }

    public int getNumTlf() {
        return numTlf;
    }

    public void setNumTlf(int numTlf) {
        this.numTlf = numTlf;
    }

    public int getTiempoHablado() {
        return tiempoHablado;
    }

    public void setTiempoHablado(int tiempoHablado) {
        this.tiempoHablado = tiempoHablado;
    }

    public void llama(Terminal t, int tiempoLlamada) {
        this.tiempoHablado += tiempoLlamada;
        t.tiempoHablado += tiempoLlamada;
        
    }

    @Override
    public String toString() {
        return "No " + numTlf + "-" + tiempoHablado + "s de conversacion";
    }


}
