package padroesestruturais.facade;

public class TesteFisico extends Teste {

    private static TesteFisico testeFisico = new TesteFisico();

    private TesteFisico() {};

    public static TesteFisico getInstancia() {
        return testeFisico;
    }
}
