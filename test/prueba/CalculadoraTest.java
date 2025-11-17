package prueba;
import calculadora.Calculadora;
import org.junit.Assert;
import org.junit.Test;



public class CalculadoraTest {
    @Test
    public void testSumar() {
        Calculadora calc = new Calculadora();
        // Prueba 1: 2 + 3 = 5
        Assert.assertEquals(5, calc.sumar(2, 3));
        // Prueba 2: -2 + 2 = 0
        Assert.assertEquals(0, calc.sumar(-2, 2));
        // Prueba 3: 0 + 0 = 0
        Assert.assertEquals(0, calc.sumar(0, 0));
    }
    @Test
    public void testEsPar() {
        Calculadora calc = new Calculadora();
        // Números pares deben retornar true
        Assert.assertTrue(calc.esPar(2));
        Assert.assertTrue(calc.esPar(0));
        Assert.assertTrue(calc.esPar(-4));
        // Números impares deben retornar false
        Assert.assertTrue(!calc.esPar(3));
        Assert.assertTrue(!calc.esPar(-5));
    }
}