package app.desoft.cu.saludydeporte.ui.calculadora;

import org.junit.Test;

import static org.junit.Assert.*;

public class CalculadoraSaludTest {

    @Test
    public void calcularImcAceptaValoresValidos() {
        CalculadoraSalud.ResultadoImc resultado = CalculadoraSalud.calcularImc(70.0, 170.0);

        assertNotNull(resultado);
        assertEquals(24.22, resultado.imc, 0.02);
        assertEquals(CalculadoraSalud.CategoriaImc.NORMAL, resultado.categoria);
    }

    @Test
    public void calcularImcEnSobrepesoNoIndicaQueDebeSalirDeObesidad() {
        double estatura = 170.0;
        double peso = 28.5 * Math.pow(estatura / 100.0, 2);
        CalculadoraSalud.ResultadoImc resultado =
                CalculadoraSalud.calcularImc(peso, estatura);

        assertNotNull(resultado);
        assertEquals(CalculadoraSalud.CategoriaImc.SOBREPESO, resultado.categoria);
        assertTrue(resultado.imc < 30.0);
        assertTrue(resultado.bajarParaSalirDeObesidadKg < 0.0);
    }

    @Test
    public void calcularImcEnObesidadCalculaCuantoBajarParaSalirDelRango() {
        double estatura = 170.0;
        double peso = 31.0 * Math.pow(estatura / 100.0, 2);
        CalculadoraSalud.ResultadoImc resultado =
                CalculadoraSalud.calcularImc(peso, estatura);

        assertNotNull(resultado);
        assertEquals(CalculadoraSalud.CategoriaImc.OBESIDAD_1, resultado.categoria);
        assertTrue(resultado.imc >= 30.0);
        assertTrue(resultado.bajarParaSalirDeObesidadKg > 0.0);
    }

    @Test
    public void calcularImcRechazaValoresNoFinitos() {
        assertNull(CalculadoraSalud.calcularImc(Double.NaN, 170.0));
        assertNull(CalculadoraSalud.calcularImc(70.0, Double.POSITIVE_INFINITY));
        assertNull(CalculadoraSalud.calcularImc(Double.NEGATIVE_INFINITY, 170.0));
    }

    @Test
    public void calcularImcIdentificaBajoPesoYDevuelveRangoSaludable() {
        CalculadoraSalud.ResultadoImc resultado = CalculadoraSalud.calcularImc(50.0, 170.0);

        assertNotNull(resultado);
        assertEquals(CalculadoraSalud.CategoriaImc.BAJO_PESO, resultado.categoria);
        assertTrue(resultado.pesoSanoMinKg > 50.0);
        assertTrue(resultado.pesoSanoMaxKg > resultado.pesoSanoMinKg);
    }

    @Test
    public void calcularIccAceptaValoresValidos() {
        CalculadoraSalud.ResultadoIcc resultado = CalculadoraSalud.calcularIcc(
                80.0, 100.0, CalculadoraSalud.Sexo.HOMBRE);

        assertNotNull(resultado);
        assertEquals(0.80, resultado.icc, 0.001);
        assertEquals(CalculadoraSalud.RiesgoIcc.BAJO, resultado.riesgo);
    }

    @Test
    public void calcularIccRechazaValoresNoValidos() {
        assertNull(CalculadoraSalud.calcularIcc(
                Double.NaN, 100.0, CalculadoraSalud.Sexo.HOMBRE));
        assertNull(CalculadoraSalud.calcularIcc(
                80.0, Double.POSITIVE_INFINITY, CalculadoraSalud.Sexo.MUJER));
        assertNull(CalculadoraSalud.calcularIcc(80.0, 100.0, null));
    }
}
