import org.example.ebac.testes_unitarios.modulo2.ClienteDAO;
import org.example.ebac.testes_unitarios.modulo2.ClienteService;
import org.example.ebac.testes_unitarios.modulo2.IClienteDAO;
import org.example.ebac.testes_unitarios.modulo2.mock.ClienteDaoMock;
import org.junit.Assert;
import org.junit.Test;

public class ClienteServiceTest {
    private IClienteDAO clienteDAO = new ClienteDaoMock();
    private ClienteService service = new ClienteService(clienteDAO);

    @Test
    public void salvar() {
        var stringRetorno = service.salvar();
        Assert.assertEquals("sucesso", stringRetorno);
    }

    @Test(expected = RuntimeException.class)
    public void erroAoSalvar(){
        clienteDAO = new ClienteDAO();
        service = new ClienteService(clienteDAO);
        service.salvar();
    }
}