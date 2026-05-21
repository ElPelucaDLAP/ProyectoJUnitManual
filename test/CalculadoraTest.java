import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    static Calculadora calc = new Calculadora();
    static int resultado = 0;
    @BeforeEach
    public void before (){
        resultado++;
    }
    @AfterEach
    public void limpiar (){
        resultado=0;
    }
    @Test

    public void testSuma() {
        resultado += calc.sumar(2, 3);
        assertEquals(7, resultado);
    }
    //@Disabled
    @Test
    public void testSumas(){
        resultado += calc.sumar(4,3);
        assertNotEquals(13, resultado);
    }

}
