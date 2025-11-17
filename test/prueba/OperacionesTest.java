package prueba;

import calculadora.Operaciones;
import org.junit.Assert;
import org.junit.Test;

public class OperacionesTest {

    @Test
    public void testMultiplicar() {
        Operaciones op = new Operaciones();
        Assert.assertEquals(6, op.multiplicar(2, 3));
        Assert.assertEquals(0, op.multiplicar(0, 5));
    }

    @Test
    public void testEsPar() {
        Operaciones op = new Operaciones();
        Assert.assertTrue(op.esPar(4));
        Assert.assertTrue(!op.esPar(7));
    }

}
