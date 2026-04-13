public class FantasiaFactory implements TemaFactory {

    @Override
    public Personagem criarPersonagem() {
        return new Mago(criarArma());
    }

    @Override
    public Arma criarArma() {
        return new Cajado();
    }

    @Override
    public Transporte criarTransporte() {
        return new Dragao();
    }
}