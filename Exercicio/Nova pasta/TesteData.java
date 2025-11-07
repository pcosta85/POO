package Exercicio;

public class TesteData {

    public static void main(String[] args) {
        Data d1 = new Data(31, 12, 2025);
        System.out.println("Data válida: " + d1.exibirData());

        Data d2 = new Data(29, 2, 2024); // ano bissexto
        System.out.println("Data válida (bissexto): " + d2.exibirData());

        Data d3 = new Data(31, 4, 2023); // abril tem 30 dias
        System.out.println("Data inválida corrigida: " + d3.exibirData());

        // Testando alteração de data
        d1.setData(30, 2, 2025); // inválida
        System.out.println("Após tentativa inválida: " + d1.exibirData());

        d1.setData(1, 3, 2025); // válida
        System.out.println("Após alteração válida: " + d1.exibirData());
    }

}
