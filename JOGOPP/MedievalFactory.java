public class MedievalFactory implements TemaFactory {

    @Override
    public Personagem criarPersonagem() {
        return (Personagem) new Cavaleiro(criarArma());
    }

    @Override
    public Arma criarArma() {
        return new Espada();
    }

    @Override
    public Transporte criarTransporte() {
        return new Cavaleiro(null);
    }
}