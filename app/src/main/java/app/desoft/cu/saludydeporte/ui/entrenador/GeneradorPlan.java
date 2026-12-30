package app.desoft.cu.saludydeporte.ui.entrenador;

import java.util.ArrayList;
import java.util.List;

/**
 * Genera una propuesta educativa y progresiva de actividad física.
 * No sustituye una prescripción clínica ni una valoración profesional.
 */
public final class GeneradorPlan {

    private GeneradorPlan() { }

    public static List<String> generar(PerfilPracticante perfil) {
        List<String> sesiones = new ArrayList<>();
        int dias = perfil.getDiasDisponiblesPorSemana();
        int minutos = perfil.getMinutosPorSesion();
        boolean principiante = perfil.getExperiencia() == PerfilPracticante.Experiencia.PRINCIPIANTE;
        boolean ocasional = perfil.getExperiencia() == PerfilPracticante.Experiencia.OCASIONAL;
        int minutosAerobicos = Math.max(5, minutos - 10);

        String[] diasElegidos = elegirDias(dias);
        String horario = horario(perfil.getMomentoPreferido());

        for (int i = 0; i < dias; i++) {
            int tipo = i % 3;
            StringBuilder s = new StringBuilder();
            s.append(diasElegidos[i]).append(" · ").append(horario).append("\n");
            boolean objetivoMovilidad = perfil.getObjetivo()
                    == PerfilPracticante.Objetivo.MOVILIDAD_FLEXIBILIDAD;
            boolean objetivoFuerza = perfil.getObjetivo() == PerfilPracticante.Objetivo.FUERZA;
            boolean sesionFuerza = objetivoFuerza
                    ? (dias <= 2 || i == 0 || i == 2)
                    : (perfil.getObjetivo() != PerfilPracticante.Objetivo.RESISTENCIA && tipo == 1);
            boolean sesionMovilidad = objetivoMovilidad
                    || (!objetivoFuerza && tipo == 2);

            if (sesionMovilidad) {
                s.append("Movilidad y recuperación activa: movilidad suave de hombros, ")
                        .append("cadera y tobillos, equilibrio con apoyo y paseo cómodo. ")
                        .append(minutosAerobicos).append(" min.");
            } else if (sesionFuerza) {
                int series = principiante ? 1 : 2;
                int repeticiones = principiante ? 8 : (ocasional ? 10 : 12);
                s.append("Fuerza general: sentarse y levantarse de una silla, ")
                        .append("flexiones contra la pared, elevaciones de talones y ");
                if (perfil.tieneEquipamiento()) {
                    s.append("remo con banda elástica o mancuernas ligeras. ");
                } else {
                    s.append("remo con una botella ligera. ");
                }
                s.append(series).append(series == 1 ? " serie de " : " series de ").append(repeticiones)
                        .append(" repeticiones, con movimientos controlados y sin llegar al agotamiento.");
            } else {
                s.append("Actividad aeróbica de bajo impacto: caminar a ritmo cómodo, ")
                        .append("bicicleta estática suave o baile tranquilo. ")
                        .append(minutosAerobicos).append(" min.");
            }
            s.append("\nEnfoque de la sesión: ").append(enfoque(perfil.getObjetivo()));
            s.append("\nEstructura: 5 min de calentamiento + actividad principal + ")
                    .append("5 min de vuelta a la calma. Descansa 60–90 s entre ejercicios ");
            s.append("de fuerza; si necesitas recuperar el aliento, añade pausas breves de 1–2 min. ");
            s.append("Detente si aparece malestar.");
            sesiones.add(s.toString());
        }

        int objetivoInicial = principiante ? 60 : (ocasional ? 90 : 120);
        int estimado = Math.min(dias * minutos, objetivoInicial);
        sesiones.add("OBJETIVO Y PROGRESIÓN\n"
                + "Esta primera propuesta es de adaptación: alrededor de " + estimado
                + " minutos semanales como máximo orientativo, según tolerancia. "
                + "Aumenta el tiempo poco a poco si terminas las sesiones sin molestias. "
                + "Como referencia general para adultos, las recomendaciones de salud "
                + "pública plantean progresar hacia 150–300 minutos semanales de actividad "
                + "moderada y ejercicios de fuerza al menos 2 días; no es necesario "
                + "alcanzarlo de inmediato.");

        sesiones.addAll(recomendacionesSalud(perfil));
        return sesiones;
    }

    private static String enfoque(PerfilPracticante.Objetivo objetivo) {
        switch (objetivo) {
            case RESISTENCIA:
                return "mantén un ritmo continuo y cómodo; prioriza la regularidad.";
            case FUERZA:
                return "prioriza movimientos controlados y técnica; deja recuperación entre sesiones.";
            case MOVILIDAD_FLEXIBILIDAD:
                return "realiza movimientos suaves, sin rebotes ni dolor.";
            case COMPOSICION_CORPORAL:
                return "combina actividad aeróbica y fuerza progresiva; evita metas rápidas.";
            default:
                return "desarrolla el hábito y la condición física general de forma gradual.";
        }
    }

    private static String[] elegirDias(int cantidad) {
        String[][] distribuciones = {
                {},
                {"Miércoles"},
                {"Lunes", "Jueves"},
                {"Lunes", "Miércoles", "Viernes"},
                {"Lunes", "Martes", "Jueves", "Sábado"},
                {"Lunes", "Martes", "Miércoles", "Viernes", "Sábado"},
                {"Lunes", "Martes", "Miércoles", "Viernes", "Sábado", "Domingo"},
                {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"}
        };
        return distribuciones[cantidad].clone();
    }

    private static String horario(PerfilPracticante.MomentoPreferido momento) {
        switch (momento) {
            case MANANA: return "Mañana";
            case TARDE: return "Tarde";
            case NOCHE: return "Noche";
            default: return "Horario flexible";
        }
    }

    private static List<String> recomendacionesSalud(PerfilPracticante perfil) {
        List<String> notas = new ArrayList<>();
        notas.add("PAUTAS DE SEGURIDAD\n"
                + "Mantén un ritmo que te permita hablar mientras te ejercitas. "
                + "Hidrátate, usa ropa y calzado adecuados, respeta los descansos y "
                + "evita aumentar duración e intensidad al mismo tiempo. "
                + "Si aparece dolor en el pecho, mareo intenso, desmayo o falta de aire "
                + "inusual, detén la actividad y solicita atención médica.");
        if (perfil.getCondiciones().contains(PerfilPracticante.CondicionSalud.ASMA)) {
            notas.add("ASMA: realiza un calentamiento gradual, identifica los desencadenantes "
                    + "y sigue el plan de acción y las indicaciones sobre medicación que te "
                    + "haya dado tu profesional de salud.");
        }
        if (perfil.getCondiciones().contains(PerfilPracticante.CondicionSalud.HIPERTENSION)) {
            notas.add("HIPERTENSIÓN: prioriza intensidad moderada, respira de forma continua "
                    + "y evita contener la respiración o hacer esfuerzos máximos. Sigue el "
                    + "control y las indicaciones de tu equipo sanitario.");
        }
        if (perfil.getCondiciones().contains(PerfilPracticante.CondicionSalud.DIABETES)) {
            notas.add("DIABETES: sigue las pautas personales recibidas para controlar la "
                    + "glucosa alrededor del ejercicio, reconoce los síntomas de hipoglucemia "
                    + "y revisa tus pies después de la actividad.");
        }
        if (perfil.getCondiciones().contains(PerfilPracticante.CondicionSalud.OBESIDAD)) {
            notas.add("OBESIDAD: prioriza actividades de bajo impacto, aumenta la carga "
                    + "gradualmente y utiliza pausas cuando las necesites. El IMC no se usa "
                    + "por sí solo para decidir la rutina.");
        }
        if (perfil.getCondiciones().contains(PerfilPracticante.CondicionSalud.OTRA)) {
            notas.add("OTRA CONDICIÓN: confirma con un profesional qué actividades, "
                    + "intensidades y precauciones son adecuadas para tu situación.");
        }
        if (!perfil.tieneEquipamiento()) {
            notas.add("MATERIAL: la propuesta puede realizarse sin máquinas; usa una silla "
                    + "estable y una pared como apoyo. No utilices objetos inestables.");
        }
        return notas;
    }
}
