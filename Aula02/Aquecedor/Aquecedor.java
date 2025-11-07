package Aula02.Aquecedor;

public class Aquecedor {

    // Campo de dados (atributo)
    private int temperatura;

    // Construtor sem parâmetros
    public Aquecedor() {
        temperatura = 15; // valor inicial definido
    }

    // Método opcional para exibir ou acessar a temperatura
    public int getTemperatura() {
        return temperatura;
    }

    // (Opcional) Método para alterar a temperatura, se quiser testar
    public void setTemperatura(int novaTemperatura) {
        this.temperatura = novaTemperatura;
    }

    // (Opcional) Método main para testar a classe
    public static void main(String[] args) {
        Aquecedor a = new Aquecedor();
        System.out.println("Temperatura inicial: " + a.getTemperatura());
    }
}
