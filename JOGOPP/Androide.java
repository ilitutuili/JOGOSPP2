public class Androide implements Personagem {
    private Arma arma;

    public Androide(Arma arma) {
        this.arma = arma;
    }

    @Override
    public void atacar() {
        System.out.println("Androide ataca disparando seu Laser!");
        arma.usar();
    }

    @Override
    public void defender() {
        System.out.println("Androide ativa escudo de energia!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Personagem: Androide | Tema: Futurista");
    }

    public void guardarArma() {
        arma.guardar();
    }
}