package padroesestruturais.facade;

public class Jogador {

    public boolean aprovado() {
        return JogadorFacade.verificarAprovacaoTestes(this);
    }
}
