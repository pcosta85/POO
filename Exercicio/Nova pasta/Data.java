package Exercicio;

public class Data {

    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        if (!setData(dia, mes, ano)) {
            System.out.println("Data inválida! Usando padrão 01/01/2000.");
            this.dia = 1;
            this.mes = 1;
            this.ano = 2000;
        }
    }

    public boolean setData(int dia, int mes, int ano) {
        if (mes >= 1 && mes <= 12 && dia >= 1 && dia <= diasNoMes(mes, ano)) {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
            return true;
        } else {
            System.out.println("Data inválida! Mantendo valores anteriores.");
            return false;
        }
    }

    private int diasNoMes(int mes, int ano) {
        return switch (mes) {
            case 2 -> (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0) ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
    }

    public String exibirData() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }

    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAno() { return ano; }
}
