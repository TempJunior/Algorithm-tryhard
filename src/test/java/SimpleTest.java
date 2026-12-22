import org.junit.Assert;
import org.junit.Test;

public class SimpleTest {
    @Test
    public void testeNomePassed(){
        String nome = "João";
        Assert.assertEquals(nome, "João");
    }

    @Test
    public void testeNomeFailed(){
        String nome = "João";
        Assert.assertNotEquals(nome, "Maria");
    }
}
