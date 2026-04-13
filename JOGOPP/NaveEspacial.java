public class NaveEspacial implements Transporte {

    @Override
    public void mover() {
        System.out.println("Nave espacial decola em alta velocidade!");
    }

    @Override
    public void parar() {
        System.out.println("Nave espacial pousa.");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Nave Espacial | Tipo: Aéreo");
    }
}