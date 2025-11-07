public class Tempo {
    private int hora;
    private int minuto;
    private int segundo;

    // Construtor padrão
    public Tempo() {
        this(0, 0, 0);
    }

    // Construtor com parâmetros
    public Tempo(int hora, int minuto, int segundo) {
        setHora(hora);
        setMinuto(minuto);
        setSegundo(segundo);
    }

    // Métodos set com validação
    public void setHora(int hora) {
        if (hora >= 0 && hora < 24) {
            this.hora = hora;
        } else {
            this.hora = 0;
        }
    }

    public void setMinuto(int minuto) {
        if (minuto >= 0 && minuto < 60) {
            this.minuto = minuto;
        } else {
            this.minuto = 0;
        }
    }

    public void setSegundo(int segundo) {
        if (segundo >= 0 && segundo < 60) {
            this.segundo = segundo;
        } else {
            this.segundo = 0;
        }
    }

    // Métodos get
    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public int getSegundo() {
        return segundo;
    }

    // Exibição no formato 24h
    public String mostrarTempo24h() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }

    // Exibição no formato 12h (AM/PM)
    public String mostrarTempo12h() {
        int hora12 = hora % 12;
        if (hora12 == 0) hora12 = 12; // 0 e 12 são representados como 12
        String periodo = (hora < 12) ? "AM" : "PM";
        return String.format("%02d:%02d:%02d %s", hora12, minuto, segundo, periodo);
    }
}
