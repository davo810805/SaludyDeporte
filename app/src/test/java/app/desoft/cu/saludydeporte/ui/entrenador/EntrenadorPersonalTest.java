package app.desoft.cu.saludydeporte.ui.entrenador;

import org.junit.Test;

import java.util.EnumSet;
import java.util.List;

import app.desoft.cu.saludydeporte.ui.calculadora.CalculadoraSalud;

import static org.junit.Assert.*;

/** Pruebas de validación del perfil y generación básica del plan personal. */
public class EntrenadorPersonalTest {

    private PerfilPracticante crearPerfil(
            int edad,
            int minutos,
            PerfilPracticante.Experiencia experiencia,
            PerfilPracticante.MomentoPreferido horario,
            boolean equipo,
            EnumSet<PerfilPracticante.CondicionSalud> condiciones,
            boolean lesion,
            boolean sintomas,
            boolean controlProfesional) {
        return new PerfilPracticante(
                edad, 70.0, 170.0, CalculadoraSalud.Sexo.HOMBRE,
                null, null, experiencia, PerfilPracticante.Objetivo.SALUD_GENERAL,
                condiciones, lesion, sintomas, controlProfesional,
                3, minutos, horario, equipo);
    }

    @Test
    public void rechazaMenoresDeEdadEnLaVersionAutomatica() {
        PerfilPracticante perfil = crearPerfil(
                17, 30, PerfilPracticante.Experiencia.PRINCIPIANTE,
                PerfilPracticante.MomentoPreferido.MANANA, false,
                EnumSet.noneOf(PerfilPracticante.CondicionSalud.class),
                false, false, false);

        assertNotNull(perfil.validar());
    }

    @Test
    public void aceptaDuracionMinimaDeQuinceMinutos() {
        PerfilPracticante perfil = crearPerfil(
                30, 15, PerfilPracticante.Experiencia.PRINCIPIANTE,
                PerfilPracticante.MomentoPreferido.MANANA, false,
                EnumSet.noneOf(PerfilPracticante.CondicionSalud.class),
                false, false, false);

        assertNull(perfil.validar());
    }

    @Test
    public void exigeLasDosMedidasParaCalcularIcc() {
        PerfilPracticante perfil = new PerfilPracticante(
                30, 70, 170, CalculadoraSalud.Sexo.HOMBRE,
                85.0, null, PerfilPracticante.Experiencia.PRINCIPIANTE,
                PerfilPracticante.Objetivo.SALUD_GENERAL,
                EnumSet.noneOf(PerfilPracticante.CondicionSalud.class),
                false, false, false, 3, 30,
                PerfilPracticante.MomentoPreferido.INDISTINTO, false);

        assertTrue(perfil.validar().contains("tanto la cintura como la cadera"));
    }

    @Test
    public void bloqueaGeneracionCuandoHaySintomasOCondicionNoControlada() {
        PerfilPracticante conSintomas = crearPerfil(
                35, 30, PerfilPracticante.Experiencia.OCASIONAL,
                PerfilPracticante.MomentoPreferido.TARDE, false,
                EnumSet.noneOf(PerfilPracticante.CondicionSalud.class),
                false, true, false);
        PerfilPracticante conAsmaNoControlada = crearPerfil(
                35, 30, PerfilPracticante.Experiencia.OCASIONAL,
                PerfilPracticante.MomentoPreferido.TARDE, false,
                EnumSet.of(PerfilPracticante.CondicionSalud.ASMA),
                false, false, false);

        assertTrue(conSintomas.requiereValoracionProfesional());
        assertTrue(conAsmaNoControlada.requiereValoracionProfesional());
    }

    @Test
    public void generaLosDiasElegidosYRecomendacionesDeSeguridad() {
        PerfilPracticante perfil = crearPerfil(
                35, 30, PerfilPracticante.Experiencia.PRINCIPIANTE,
                PerfilPracticante.MomentoPreferido.NOCHE, false,
                EnumSet.of(PerfilPracticante.CondicionSalud.OBESIDAD),
                false, false, false);

        List<String> plan = GeneradorPlan.generar(perfil);

        assertEquals(7, plan.size()); // 3 sesiones + progresión + seguridad + obesidad + material.
        assertTrue(plan.get(0).contains("Lunes · Noche"));
        assertTrue(plan.get(1).contains("Miércoles · Noche"));
        assertTrue(plan.get(2).contains("Viernes · Noche"));
        assertTrue(plan.toString().contains("PAUTAS DE SEGURIDAD"));
        assertTrue(plan.toString().contains("OBESIDAD"));
        assertTrue(plan.toString().contains("sin máquinas"));
    }

    @Test
    public void priorizaEjerciciosDeFuerzaCuandoEseEsElObjetivo() {
        PerfilPracticante perfil = new PerfilPracticante(
                35, 70, 170, CalculadoraSalud.Sexo.HOMBRE, null, null,
                PerfilPracticante.Experiencia.PRINCIPIANTE,
                PerfilPracticante.Objetivo.FUERZA,
                EnumSet.noneOf(PerfilPracticante.CondicionSalud.class),
                false, false, false, 1, 30,
                PerfilPracticante.MomentoPreferido.MANANA, false);

        List<String> plan = GeneradorPlan.generar(perfil);

        assertTrue(plan.get(0).contains("Fuerza general"));
        assertTrue(plan.get(0).contains("1 series de 8"));
    }

    @Test
    public void priorizaMovilidadCuandoEseEsElObjetivo() {
        PerfilPracticante perfil = new PerfilPracticante(
                35, 70, 170, CalculadoraSalud.Sexo.HOMBRE, null, null,
                PerfilPracticante.Experiencia.OCASIONAL,
                PerfilPracticante.Objetivo.MOVILIDAD_FLEXIBILIDAD,
                EnumSet.noneOf(PerfilPracticante.CondicionSalud.class),
                false, false, false, 3, 30,
                PerfilPracticante.MomentoPreferido.TARDE, false);

        List<String> plan = GeneradorPlan.generar(perfil);

        assertTrue(plan.get(0).contains("Movilidad y recuperación activa"));
        assertTrue(plan.get(1).contains("Movilidad y recuperación activa"));
        assertTrue(plan.get(2).contains("Movilidad y recuperación activa"));
    }

    @Test
    public void adaptaElEjercicioDeFuerzaAlEquipamiento() {
        PerfilPracticante sinEquipo = crearPerfil(
                35, 30, PerfilPracticante.Experiencia.FRECUENTE,
                PerfilPracticante.MomentoPreferido.INDISTINTO, false,
                EnumSet.noneOf(PerfilPracticante.CondicionSalud.class),
                false, false, false);
        PerfilPracticante conEquipo = crearPerfil(
                35, 30, PerfilPracticante.Experiencia.FRECUENTE,
                PerfilPracticante.MomentoPreferido.INDISTINTO, true,
                EnumSet.noneOf(PerfilPracticante.CondicionSalud.class),
                false, false, false);

        assertTrue(GeneradorPlan.generar(sinEquipo).get(1).contains("botella ligera"));
        assertTrue(GeneradorPlan.generar(conEquipo).get(1).contains("banda elástica"));
    }
}
