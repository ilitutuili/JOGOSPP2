public class Dragao implements Transporte {

    @Override
    public void mover() {
        System.out.println("Dragão voa pelos céus!");
    }

    @Override
    public void parar() {
        System.out.println("Dragão pousa.");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Dragão | Tipo: Aéreo Mágico");
    }
}