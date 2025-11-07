public class TesteTempo {
    public static void main(String[] args) {
        Tempo t1 = new Tempo(10, 30, 45);
        Tempo t2 = new Tempo(23, 15, 59);
        Tempo t3 = new Tempo(0, 0, 0);

        //System.out.println("Tempo 1 (24h): " + t1.mostrarTempo24h());
        System.out.println("Tempo 1 (12h): " + t1.mostrarTempo12h());

        //System.out.println("Tempo 2 (24h): " + t2.mostrarTempo24h());
        System.out.println("Tempo 2 (12h): " + t2.mostrarTempo12h());

        //System.out.println("Tempo 3 (24h): " + t3.mostrarTempo24h());
        System.out.println("Tempo 3 (12h): " + t3.mostrarTempo12h());
    }
}
