import org.example.leetcode.Palidromo;
import org.junit.Assert;
import org.junit.Test;

public class PalidromoTest {
    private final Palidromo palidromo = new Palidromo();

    @Test
    public void isPalindrome() {
        var arrNumerosPalidromos = new int[]{121, -121, 10, -101, 12321, 123321};
        var arrResultados = new boolean[]{true, false, false, false, true, true};

        for (int i = 0; i < arrNumerosPalidromos.length; i++){
            Assert.assertEquals(palidromo.isPalindrome(arrNumerosPalidromos[i]), arrResultados[i]);
        }
    }

    @Test
    public void isNotPalidrome(){
        var arrNumerosPalidromos = new int[]{121, -121, 10, -101, 12321, 123321};
        var arrResultados = new boolean[]{true, false, false, false, true, true};

        for (int i = 0; i < arrNumerosPalidromos.length; i++){
            Assert.assertNotEquals(palidromo.isPalindrome(arrNumerosPalidromos[i]), !arrResultados[i]);
        }
    }
}