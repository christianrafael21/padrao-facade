package padroesestruturais.facade;

public class JogadorFacade {

    public static boolean verificarAprovacaoTestes(Jogador jogador) {
        if (TesteFisico.getInstancia().verificarJogadorReprovado(jogador)) {
            return false;
        }
        if (TesteTecnico.getInstancia().verificarJogadorReprovado(jogador)) {
            return false;
        }
        if (TestePsicologico.getInstancia().verificarJogadorReprovado(jogador)) {
            return false;
        }
        return true;
    }
}
