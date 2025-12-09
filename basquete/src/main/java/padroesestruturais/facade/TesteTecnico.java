package padroesestruturais.facade;

public class TesteTecnico extends Teste {

    private static TesteTecnico testeTecnico = new TesteTecnico();

    private TesteTecnico() {};

    public static TesteTecnico getInstancia() {
        return testeTecnico;
    }
}
