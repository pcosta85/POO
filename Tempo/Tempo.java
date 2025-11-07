package Tempo;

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
        this.hora = validar(hora, 23);
        this.minuto = validar(minuto, 59);
        this.segundo = validar(segundo, 59);
    }

    // Getters
    public int getHora() { return hora; }
    public int getMinuto() { return minuto; }
    public int getSegundo() { return segundo; }

    // Setters
    public void setHora(int hora) { this.hora = validar(hora, 23); }
    public void setMinuto(int minuto) { this.minuto = validar(minuto, 59); }
    public void setSegundo(int segundo) { this.segundo = validar(segundo, 59); }

    // Método privado de validação: se inválido, retorna 0
    private int validar(int valor, int max) {
        return (valor >= 0 && valor <= max) ? valor : 0;
    }

    // Exibição do tempo formatado
    public String exibirTempo() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
}
