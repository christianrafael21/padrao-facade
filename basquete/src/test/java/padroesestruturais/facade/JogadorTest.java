package padroesestruturais.facade;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class JogadorTest {

    @Test
    void deveRetornarReprovacaoTesteFisico() {
        Jogador jogador = new Jogador();
        TesteFisico.getInstancia().addJogadorReprovado(jogador);

        assertEquals(false, jogador.aprovado());
    }

    @Test
    void deveRetornarReprovacaoTesteTecnico() {
        Jogador jogador = new Jogador();
        TesteTecnico.getInstancia().addJogadorReprovado(jogador);

        assertEquals(false, jogador.aprovado());
    }

    @Test
    void deveRetornarReprovacaoTestePsicologico() {
        Jogador jogador = new Jogador();
        TestePsicologico.getInstancia().addJogadorReprovado(jogador);

        assertEquals(false, jogador.aprovado());
    }

    @Test
    void deveRetornarJogadorAprovadoEmTodosTestes() {
        Jogador jogador = new Jogador();

        assertEquals(true, jogador.aprovado());
    }

}
