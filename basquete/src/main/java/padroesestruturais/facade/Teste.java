package padroesestruturais.facade;

import java.util.ArrayList;
import java.util.List;

public abstract class Teste {

    private List<Jogador> jogadoresReprovados = new ArrayList<Jogador>();

    public void addJogadorReprovado(Jogador jogador) {
        this.jogadoresReprovados.add(jogador);
    }

    public boolean verificarJogadorReprovado(Jogador jogador) {
        return this.jogadoresReprovados.contains(jogador);
    }

}
