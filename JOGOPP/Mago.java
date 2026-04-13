public class Mago implements Personagem {
    private Arma arma;

    public Mago(Arma arma) {
        this.arma = arma;
    }

    @Override
    public void atacar() {
        System.out.println("Mago lança feitiços com seu Cajado!");
        arma.usar();
    }

    @Override
    public void defender() {
        System.out.println("Mago cria um escudo mágico!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Personagem: Mago | Tema: Fantasia");
    }

    public void guardarArma() {
        arma.guardar();
    }
}