package app.desoft.cu.saludydeporte;

import android.content.Context;
import android.content.res.Resources;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/** Pruebas instrumentadas de identidad de la app e integridad de sus encuestas. */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {
    @Test
    public void useAppContext() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("app.desoft.cu.saludydeporte", appContext.getPackageName());
    }

    @Test
    public void conservaLas57PreguntasYUnaRespuestaCorrectaPorPregunta() {
        Resources resources = InstrumentationRegistry.getInstrumentation()
                .getTargetContext().getResources();

        String[][] encuestas = {
                resources.getStringArray(R.array.encuesta_asma),
                resources.getStringArray(R.array.encuesta_diabetes),
                resources.getStringArray(R.array.encuesta_hipertension),
                resources.getStringArray(R.array.all_questions01)
        };
        int[] cantidadesEsperadas = {12, 21, 11, 13};
        int total = 0;

        for (int encuesta = 0; encuesta < encuestas.length; encuesta++) {
            assertEquals(cantidadesEsperadas[encuesta], encuestas[encuesta].length);
            total += encuestas[encuesta].length;

            for (int pregunta = 0; pregunta < encuestas[encuesta].length; pregunta++) {
                String[] partes = encuestas[encuesta][pregunta].split(";", -1);
                assertEquals("Cada pregunta debe conservar cuatro opciones",
                        5, partes.length);
                int marcadas = 0;
                for (int opcion = 1; opcion < partes.length; opcion++) {
                    if (partes[opcion].startsWith("*")) marcadas++;
                }
                assertEquals("Debe existir exactamente una respuesta correcta marcada en encuesta "
                                + encuesta + ", pregunta " + (pregunta + 1),
                        1, marcadas);
            }
        }
        assertEquals(57, total);
    }
}
