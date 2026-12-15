public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, Ryhmä P!");
    }
}


class Puhelin {
    private String merkki;

    public Puhelin(String uusiMerkki) {
        merkki = uusiMerkki;
    }

    public String getMerkki() {
        return merkki;
    }

    public void soita() {
        System.out.println("Puhelimella soitetaan.");
    }
}
