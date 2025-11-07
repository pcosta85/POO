package Exercicio;

public class TesteTempo {
    public static void main(String[] args) {
        Tempo t1 = new Tempo(); // tudo inicia com 0
        System.out.println("Tempo padrão: " + t1.exibirTempo());

        Tempo t2 = new Tempo(15, 45, 30);
        System.out.println("Tempo válido: " + t2.exibirTempo());

        Tempo t3 = new Tempo(25, 70, -5); // valores inválidos, tudo será 0
        System.out.println("Tempo inválido corrigido: " + t3.exibirTempo());

        t2.setHora(23);
        t2.setMinuto(59);
        t2.setSegundo(60); // inválido, será 0
        System.out.println("Após alterações: " + t2.exibirTempo());
    }
}
