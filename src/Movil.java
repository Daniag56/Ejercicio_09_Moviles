public class Movil extends Terminal {
    String tarifa;
    double costeLlamada;

    public Movil(int numTlf, String tarifa) {
        super(numTlf);
        this.tarifa = tarifa;
        this.costeLlamada = 0;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public void llama(Terminal t, int tiempoLlamada) {
        this.tiempoHablado += tiempoLlamada;
        t.tiempoHablado += tiempoLlamada;
        int minutos = tiempoHablado / 60;
        if (tarifa.equals("rata")) {
            costeLlamada = minutos * 0.06;
        }else if (tarifa.equals("mono")) {
            costeLlamada = minutos * 0.12;
        }else if (tarifa.equals("bisonte")) {
            costeLlamada = minutos * 0.30;
        }
    }

    @Override
    public String toString() {
        return "No " + numTlf + "-" + tiempoHablado + "s de conversacion" + "- tarificados " + costeLlamada+ " euros";
    }

}
