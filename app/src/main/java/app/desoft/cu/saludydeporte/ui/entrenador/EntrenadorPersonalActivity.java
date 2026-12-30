package app.desoft.cu.saludydeporte.ui.entrenador;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import app.desoft.cu.saludydeporte.R;
import app.desoft.cu.saludydeporte.ui.calculadora.CalculadoraSalud;

/** Pantalla de creación, guardado, exportación y borrado de una rutina orientativa. */
public class EntrenadorPersonalActivity extends AppCompatActivity {

    private static final String PREFS = "entrenador_personal";
    private EditText edad, peso, estatura, cintura, cadera;
    private EditText minutos;
    private Spinner experiencia, objetivo, dias, horario;
    private RadioGroup sexo;
    private CheckBox asma, hipertension, diabetes, obesidad, otra;
    private CheckBox lesion, sintomas, controlProfesional, equipamiento;
    private TextView resultado;
    private String planActual = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entrenador_personal);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        enlazarVistas();
        configurarSpinners();
        resultado.setText(getSharedPreferences(PREFS, MODE_PRIVATE)
                .getString("plan", "Completa tu perfil y pulsa «Crear mi rutina»."));
        planActual = getSharedPreferences(PREFS, MODE_PRIVATE).getString("plan", "");

        findViewById(R.id.btnGenerarRutina).setOnClickListener(v -> generar());
        findViewById(R.id.btnGuardarRutina).setOnClickListener(v -> guardar());
        findViewById(R.id.btnExportarRutina).setOnClickListener(v -> exportar());
        findViewById(R.id.btnBorrarRutina).setOnClickListener(v -> confirmarBorrado());
    }

    private void enlazarVistas() {
        edad = findViewById(R.id.etEdadEntrenador);
        peso = findViewById(R.id.etPesoEntrenador);
        estatura = findViewById(R.id.etEstaturaEntrenador);
        cintura = findViewById(R.id.etCinturaEntrenador);
        cadera = findViewById(R.id.etCaderaEntrenador);
        minutos = findViewById(R.id.etMinutosEntrenador);
        experiencia = findViewById(R.id.spExperiencia);
        objetivo = findViewById(R.id.spObjetivo);
        dias = findViewById(R.id.spDias);
        horario = findViewById(R.id.spHorario);
        sexo = findViewById(R.id.rgSexoEntrenador);
        asma = findViewById(R.id.cbAsma);
        hipertension = findViewById(R.id.cbHipertension);
        diabetes = findViewById(R.id.cbDiabetes);
        obesidad = findViewById(R.id.cbObesidad);
        otra = findViewById(R.id.cbOtraCondicion);
        lesion = findViewById(R.id.cbLesion);
        sintomas = findViewById(R.id.cbSintomas);
        controlProfesional = findViewById(R.id.cbControlProfesional);
        equipamiento = findViewById(R.id.cbEquipamiento);
        resultado = findViewById(R.id.tvResultadoEntrenador);
    }

    private void configurarSpinners() {
        adaptar(experiencia, new String[]{"Principiante", "Ocasional", "Frecuente"});
        adaptar(objetivo, new String[]{"Salud general", "Resistencia", "Fuerza",
                "Movilidad y flexibilidad", "Composición corporal"});
        adaptar(dias, new String[]{"1", "2", "3", "4", "5", "6", "7"});
        adaptar(horario, new String[]{"Indistinto", "Mañana", "Tarde", "Noche"});
    }

    private void adaptar(Spinner spinner, String[] opciones) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, opciones);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void generar() {
        Integer edadValor = entero(edad);
        Double pesoValor = decimal(peso);
        Double estaturaValor = decimal(estatura);
        Double cinturaValor = opcional(cintura);
        Double caderaValor = opcional(cadera);
        Integer minutosValor = entero(minutos);
        if (edadValor == null || pesoValor == null || estaturaValor == null || minutosValor == null) {
            mostrarError("Completa edad, peso, estatura y minutos por sesión con valores válidos.");
            return;
        }
        if (cintura.getText().toString().trim().isEmpty()) cinturaValor = null;
        if (cadera.getText().toString().trim().isEmpty()) caderaValor = null;

        Set<PerfilPracticante.CondicionSalud> condiciones =
                EnumSet.noneOf(PerfilPracticante.CondicionSalud.class);
        if (asma.isChecked()) condiciones.add(PerfilPracticante.CondicionSalud.ASMA);
        if (hipertension.isChecked()) condiciones.add(PerfilPracticante.CondicionSalud.HIPERTENSION);
        if (diabetes.isChecked()) condiciones.add(PerfilPracticante.CondicionSalud.DIABETES);
        if (obesidad.isChecked()) condiciones.add(PerfilPracticante.CondicionSalud.OBESIDAD);
        if (otra.isChecked()) condiciones.add(PerfilPracticante.CondicionSalud.OTRA);

        CalculadoraSalud.Sexo sexoValor = sexo.getCheckedRadioButtonId() == R.id.rbHombreEntrenador
                ? CalculadoraSalud.Sexo.HOMBRE : CalculadoraSalud.Sexo.MUJER;
        PerfilPracticante perfil = new PerfilPracticante(
                edadValor, pesoValor, estaturaValor, sexoValor, cinturaValor, caderaValor,
                PerfilPracticante.Experiencia.values()[experiencia.getSelectedItemPosition()],
                PerfilPracticante.Objetivo.values()[objetivo.getSelectedItemPosition()],
                condiciones, lesion.isChecked(), sintomas.isChecked(),
                controlProfesional.isChecked(), dias.getSelectedItemPosition() + 1,
                minutosValor, momentoSeleccionado(),
                equipamiento.isChecked());

        String error = perfil.validar();
        if (error != null) {
            mostrarError(error);
            return;
        }
        if (perfil.requiereValoracionProfesional()) {
            mostrarError("Por seguridad, no se generará una rutina automática. "
                    + "Los síntomas al esfuerzo, las lesiones o una condición no controlada "
                    + "requieren valoración y orientación individual de un profesional sanitario.");
            return;
        }

        List<String> secciones = GeneradorPlan.generar(perfil);
        StringBuilder texto = new StringBuilder("TU PROPUESTA DE ENTRENAMIENTO\n\n");
        texto.append("Objetivo: ").append(nombreObjetivo(perfil.getObjetivo())).append("\n");
        texto.append("Experiencia: ").append(nombreExperiencia(perfil.getExperiencia())).append("\n");
        texto.append("Frecuencia: ").append(perfil.getDiasDisponiblesPorSemana())
                .append(" días por semana · ").append(perfil.getMinutosPorSesion())
                .append(" min por sesión\n");
        CalculadoraSalud.ResultadoImc imc = perfil.calcularImc();
        if (imc != null) {
            texto.append("IMC orientativo: ").append(String.format(Locale.forLanguageTag("es"), "%.1f", imc.imc))
                    .append(" (").append(imc.categoria.nombre)
                    .append("). Es un dato complementario, no determina la rutina.\n");
        }
        CalculadoraSalud.ResultadoIcc icc = perfil.calcularIcc();
        if (icc != null) {
            texto.append("ICC orientativo: ").append(String.format(Locale.forLanguageTag("es"), "%.2f", icc.icc))
                    .append(" (").append(icc.riesgo.nombre).append(").\n");
        }
        texto.append("\n");
        for (String seccion : secciones) texto.append(seccion).append("\n\n");
        texto.append("Nota: propuesta general de carácter educativo. Ajusta la actividad "
                + "a tu capacidad y sigue las indicaciones de tu profesional de salud.");
        planActual = texto.toString();
        resultado.setText(planActual);
        Toast.makeText(this, "Rutina creada. Revísala antes de realizarla.", Toast.LENGTH_LONG).show();
    }

    private PerfilPracticante.MomentoPreferido momentoSeleccionado() {
        switch (horario.getSelectedItemPosition()) {
            case 1: return PerfilPracticante.MomentoPreferido.MANANA;
            case 2: return PerfilPracticante.MomentoPreferido.TARDE;
            case 3: return PerfilPracticante.MomentoPreferido.NOCHE;
            default: return PerfilPracticante.MomentoPreferido.INDISTINTO;
        }
    }

    private String nombreObjetivo(PerfilPracticante.Objetivo o) {
        switch (o) {
            case RESISTENCIA: return "Resistencia";
            case FUERZA: return "Fuerza";
            case MOVILIDAD_FLEXIBILIDAD: return "Movilidad y flexibilidad";
            case COMPOSICION_CORPORAL: return "Composición corporal";
            default: return "Salud general";
        }
    }

    private String nombreExperiencia(PerfilPracticante.Experiencia e) {
        switch (e) {
            case OCASIONAL: return "Ocasional";
            case FRECUENTE: return "Frecuente";
            default: return "Principiante";
        }
    }

    private Integer entero(EditText campo) {
        try { return Integer.parseInt(campo.getText().toString().trim()); }
        catch (Exception e) { return null; }
    }

    private Double decimal(EditText campo) {
        try { return Double.parseDouble(campo.getText().toString().trim().replace(',', '.')); }
        catch (Exception e) { return null; }
    }

    private Double opcional(EditText campo) {
        String valor = campo.getText().toString().trim();
        if (valor.isEmpty()) return null;
        try { return Double.parseDouble(valor.replace(',', '.')); }
        catch (Exception e) { return Double.NaN; }
    }

    private void mostrarError(String mensaje) {
        new AlertDialog.Builder(this).setTitle("Revisar perfil")
                .setMessage(mensaje).setPositiveButton("Entendido", null).show();
    }

    private void guardar() {
        if (planActual.trim().isEmpty()) {
            Toast.makeText(this, "Primero crea una rutina.", Toast.LENGTH_SHORT).show();
            return;
        }
        getSharedPreferences(PREFS, MODE_PRIVATE).edit().putString("plan", planActual).apply();
        Toast.makeText(this, "Rutina guardada en este dispositivo.", Toast.LENGTH_SHORT).show();
    }

    private void exportar() {
        if (planActual.trim().isEmpty()) {
            Toast.makeText(this, "Primero crea o carga una rutina.", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent compartir = new Intent(Intent.ACTION_SEND);
        compartir.setType("text/plain");
        compartir.putExtra(Intent.EXTRA_SUBJECT, "Mi rutina de entrenamiento - Salud y Deporte");
        compartir.putExtra(Intent.EXTRA_TEXT, planActual);
        startActivity(Intent.createChooser(compartir, "Exportar rutina"));
    }

    private void confirmarBorrado() {
        new AlertDialog.Builder(this).setTitle("Borrar rutina")
                .setMessage("¿Deseas eliminar la rutina guardada?")
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Borrar", (dialog, which) -> {
                    getSharedPreferences(PREFS, MODE_PRIVATE).edit().clear().apply();
                    planActual = "";
                    resultado.setText("Completa tu perfil y pulsa «Crear mi rutina».");
                    Toast.makeText(this, "Rutina eliminada.", Toast.LENGTH_SHORT).show();
                }).show();
    }

    @Override public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
