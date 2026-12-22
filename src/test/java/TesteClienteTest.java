import org.example.ebac.testes_unitarios.modulo1.TesteCliente;
import org.junit.Assert;
import org.junit.Test;

public class TesteClienteTest {
    private final TesteCliente testeCliente = new TesteCliente();

    @Test
    public void getNome() {
        testeCliente.adicionaNome("Junior");
        Assert.assertNotNull(testeCliente.getNome());
        Assert.assertEquals("Junior", testeCliente.getNome());
    }

    @Test
    public void setNome() {

    }
}