package padroesestruturais.facade;

public class TestePsicologico extends Teste {

    private static TestePsicologico testePsicologico = new TestePsicologico();

    private TestePsicologico() {};

    public static TestePsicologico getInstancia() {
        return testePsicologico;
    }
}
