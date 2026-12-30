package app.desoft.cu.saludydeporte.ui.entrenador;

import java.io.Serializable;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

import app.desoft.cu.saludydeporte.ui.calculadora.CalculadoraSalud;

/**
 * Datos declarados por la persona para personalizar una propuesta de actividad física.
 *
 * Esta clase no diagnostica enfermedades ni prescribe por sí sola una intensidad.
 * Los datos de IMC e ICC son referencias complementarias y nunca sustituyen
 * una valoración profesional.
 */
public final class PerfilPracticante implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum Experiencia {
        PRINCIPIANTE,
        OCASIONAL,
        FRECUENTE
    }

    public enum Objetivo {
        SALUD_GENERAL,
        RESISTENCIA,
        FUERZA,
        MOVILIDAD_FLEXIBILIDAD,
        COMPOSICION_CORPORAL
    }

    public enum CondicionSalud {
        ASMA,
        HIPERTENSION,
        DIABETES,
        OBESIDAD,
        OTRA
    }

    public enum MomentoPreferido {
        MANANA,
        TARDE,
        NOCHE,
        INDISTINTO
    }

    private final int edad;
    private final double pesoKg;
    private final double estaturaCm;
    private final CalculadoraSalud.Sexo sexo;
    private final Double cinturaCm;
    private final Double caderaCm;
    private final Experiencia experiencia;
    private final Objetivo objetivo;
    private final Set<CondicionSalud> condiciones;
    private final boolean tieneLesionOLimitacion;
    private final boolean presentaSintomasAlEsfuerzo;
    private final boolean condicionControladaPorProfesional;
    private final int diasDisponiblesPorSemana;
    private final int minutosPorSesion;
    private final MomentoPreferido momentoPreferido;
    private final boolean tieneEquipamiento;

    public PerfilPracticante(
            int edad,
            double pesoKg,
            double estaturaCm,
            CalculadoraSalud.Sexo sexo,
            Double cinturaCm,
            Double caderaCm,
            Experiencia experiencia,
            Objetivo objetivo,
            Set<CondicionSalud> condiciones,
            boolean tieneLesionOLimitacion,
            boolean presentaSintomasAlEsfuerzo,
            boolean condicionControladaPorProfesional,
            int diasDisponiblesPorSemana,
            int minutosPorSesion,
            MomentoPreferido momentoPreferido,
            boolean tieneEquipamiento) {

        this.edad = edad;
        this.pesoKg = pesoKg;
        this.estaturaCm = estaturaCm;
        this.sexo = sexo;
        this.cinturaCm = cinturaCm;
        this.caderaCm = caderaCm;
        this.experiencia = experiencia;
        this.objetivo = objetivo;
        this.condiciones = condiciones == null || condiciones.isEmpty()
                ? Collections.unmodifiableSet(EnumSet.noneOf(CondicionSalud.class))
                : Collections.unmodifiableSet(EnumSet.copyOf(condiciones));
        this.tieneLesionOLimitacion = tieneLesionOLimitacion;
        this.presentaSintomasAlEsfuerzo = presentaSintomasAlEsfuerzo;
        this.condicionControladaPorProfesional = condicionControladaPorProfesional;
        this.diasDisponiblesPorSemana = diasDisponiblesPorSemana;
        this.minutosPorSesion = minutosPorSesion;
        this.momentoPreferido = momentoPreferido;
        this.tieneEquipamiento = tieneEquipamiento;
    }

    /**
     * Devuelve null cuando los datos básicos son válidos; en caso contrario,
     * devuelve un mensaje breve que puede mostrarse en la pantalla.
     */
    public String validar() {
        if (edad < 18 || edad > 100) {
            return "El entrenador automático está preparado inicialmente para personas adultas de 18 a 100 años.";
        }
        if (!Double.isFinite(pesoKg) || pesoKg < 20.0 || pesoKg > 500.0) {
            return "Introduce un peso válido entre 20 y 500 kg.";
        }
        if (!Double.isFinite(estaturaCm) || estaturaCm < 90.0 || estaturaCm > 250.0) {
            return "Introduce una estatura válida entre 90 y 250 cm.";
        }
        if (sexo == null || experiencia == null || objetivo == null || momentoPreferido == null) {
            return "Completa el sexo, la experiencia, el objetivo y el horario preferido.";
        }
        if (diasDisponiblesPorSemana < 1 || diasDisponiblesPorSemana > 7) {
            return "Selecciona entre 1 y 7 días disponibles por semana.";
        }
        if (minutosPorSesion < 15 || minutosPorSesion > 240) {
            return "El tiempo por sesión debe estar entre 15 y 240 minutos para incluir calentamiento y vuelta a la calma.";
        }
        if ((cinturaCm == null) != (caderaCm == null)) {
            return "Para calcular el ICC debes introducir tanto la cintura como la cadera.";
        }
        if (cinturaCm != null && CalculadoraSalud.calcularIcc(cinturaCm, caderaCm, sexo) == null) {
            return "Revisa las medidas de cintura y cadera.";
        }
        return null;
    }

    /**
     * Impide generar una rutina automática cuando la información declarada
     * señala una posible situación que requiere valoración individual.
     */
    public boolean requiereValoracionProfesional() {
        boolean requiereControl = condiciones.contains(CondicionSalud.ASMA)
                || condiciones.contains(CondicionSalud.HIPERTENSION)
                || condiciones.contains(CondicionSalud.DIABETES)
                || condiciones.contains(CondicionSalud.OTRA);
        return presentaSintomasAlEsfuerzo
                || tieneLesionOLimitacion
                || (requiereControl && !condicionControladaPorProfesional);
    }

    public CalculadoraSalud.ResultadoImc calcularImc() {
        return CalculadoraSalud.calcularImc(pesoKg, estaturaCm);
    }

    /** Devuelve null si no se registraron ambas medidas. */
    public CalculadoraSalud.ResultadoIcc calcularIcc() {
        if (cinturaCm == null || caderaCm == null) {
            return null;
        }
        return CalculadoraSalud.calcularIcc(cinturaCm, caderaCm, sexo);
    }

    public int getEdad() { return edad; }
    public double getPesoKg() { return pesoKg; }
    public double getEstaturaCm() { return estaturaCm; }
    public CalculadoraSalud.Sexo getSexo() { return sexo; }
    public Double getCinturaCm() { return cinturaCm; }
    public Double getCaderaCm() { return caderaCm; }
    public Experiencia getExperiencia() { return experiencia; }
    public Objetivo getObjetivo() { return objetivo; }
    public Set<CondicionSalud> getCondiciones() { return condiciones; }
    public boolean tieneLesionOLimitacion() { return tieneLesionOLimitacion; }
    public boolean presentaSintomasAlEsfuerzo() { return presentaSintomasAlEsfuerzo; }
    public boolean isCondicionControladaPorProfesional() { return condicionControladaPorProfesional; }
    public int getDiasDisponiblesPorSemana() { return diasDisponiblesPorSemana; }
    public int getMinutosPorSesion() { return minutosPorSesion; }
    public MomentoPreferido getMomentoPreferido() { return momentoPreferido; }
    public boolean tieneEquipamiento() { return tieneEquipamiento; }
}
