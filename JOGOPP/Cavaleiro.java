public class Cavaleiro implements Personagem, Transporte {
    private Arma arma;

    public Cavaleiro(Arma arma) {
        this.arma = arma;
    }

    @Override
    public void atacar() {
        System.out.println("Cavaleiro ataca com sua Espada!");
        if (arma != null) {
            arma.usar();
        }
    }

    @Override
    public void defender() {
        System.out.println("Cavaleiro levanta seu escudo!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Personagem: Cavaleiro | Tema: Medieval");
    }

    @Override
    public void mover() {
        System.out.println("Cavalo galopa rapidamente!");
    }

    @Override
    public void parar() {
        System.out.println("Cavalo para.");
    }

    public void guardarArma() {
        if (arma != null) {
            arma.guardar();
        }
    }
}