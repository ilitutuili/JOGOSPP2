
public class FuturistaFactory implements TemaFactory {

    @Override
    public Personagem criarPersonagem() {
        return new Androide(criarArma());
    }

    @Override
    public Arma criarArma() {
        return new Laser();
    }

    @Override
    public Transporte criarTransporte() {
        return new NaveEspacial();
    }
}
