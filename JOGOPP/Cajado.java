public class Cajado implements Arma {

    @Override
    public void usar() {
        System.out.println("Cajado libera energia mágica!");
    }

    @Override
    public void guardar() {
        System.out.println("Mago guarda Cajado.");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Arma: Cajado | Tipo: Mágico");
    }
}