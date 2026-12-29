package app.desoft.cu.saludydeporte.ui.plan;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

import app.desoft.cu.saludydeporte.R;

/** Plan semanal personalizable con registro diario y minutos completados. */
public class PlanEjercicioActivity extends AppCompatActivity {
    private static final String PREFS = "plan_ejercicio_semanal";
    private static final String[] DAYS = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
    private EditText activityInput, goalInput;
    private TextView progressText;
    private LinearLayout daysContainer;
    private String weekKey;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_plan_ejercicio);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        activityInput = findViewById(R.id.inputTipoActividad);
        goalInput = findViewById(R.id.inputMetaSemanal);
        progressText = findViewById(R.id.textProgresoSemanal);
        daysContainer = findViewById(R.id.containerDias);
        Button save = findViewById(R.id.btnGuardarPlan);
        Button clear = findViewById(R.id.btnBorrarPlan);

        Calendar calendar = Calendar.getInstance();
        weekKey = String.format(Locale.ROOT, "%d_%d", calendar.getWeekYear(),
                calendar.get(Calendar.WEEK_OF_YEAR));
        loadPlan();
        buildDayRows();
        save.setOnClickListener(v -> savePlan());
        clear.setOnClickListener(v -> confirmClearPlan());
        updateProgress();
    }

    private void loadPlan() {
        android.content.SharedPreferences p = getSharedPreferences(PREFS, MODE_PRIVATE);
        activityInput.setText(p.getString("activity", ""));
        int goal = p.getInt("goal", 0);
        if (goal > 0) goalInput.setText(String.valueOf(goal));
    }

    private void buildDayRows() {
        android.content.SharedPreferences p = getSharedPreferences(PREFS, MODE_PRIVATE);
        for (int i = 0; i < DAYS.length; i++) {
            String base = weekKey + "_day_" + i;
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(2, 6, 2, 6);

            CheckBox plan = new CheckBox(this);
            plan.setText(DAYS[i]);
            plan.setTextColor(getColor(R.color.azuloscuro));
            plan.setLayoutParams(new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            EditText minutes = new EditText(this);
            minutes.setInputType(InputType.TYPE_CLASS_NUMBER);
            minutes.setSingleLine(true);
            minutes.setTextSize(14);
            minutes.setHint("min");
            minutes.setGravity(Gravity.CENTER);
            minutes.setEms(3);
            minutes.setContentDescription("Minutos realizados " + DAYS[i]);
            minutes.setText(String.valueOf(p.getInt(base + "_minutes", 0)));
            minutes.setEnabled(p.getBoolean(base + "_planned", false));

            CheckBox done = new CheckBox(this);
            done.setText("Hecho");
            done.setTextColor(getColor(R.color.verdeoscuro));
            done.setEnabled(false);

            plan.setChecked(p.getBoolean(base + "_planned", false));
            done.setChecked(p.getBoolean(base + "_done", false));
            done.setEnabled(plan.isChecked());

            plan.setOnCheckedChangeListener((button, checked) -> {
                done.setEnabled(checked);
                minutes.setEnabled(checked);
                if (!checked) done.setChecked(false);
                p.edit().putBoolean(base + "_planned", checked)
                        .putBoolean(base + "_done", checked && done.isChecked()).apply();
                updateProgress();
            });
            done.setOnCheckedChangeListener((button, checked) -> {
                if (plan.isChecked()) {
                    if (checked) {
                        int enteredMinutes = 0;
                        try {
                            enteredMinutes = Integer.parseInt(minutes.getText().toString());
                        } catch (NumberFormatException ignored) { }
                        if (enteredMinutes <= 0) {
                            done.setChecked(false);
                            Toast.makeText(this, "Registra los minutos realizados antes de marcar el día como hecho.",
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }
                    }
                    p.edit().putBoolean(base + "_done", checked).apply();
                    updateProgress();
                }
            });
            minutes.setOnFocusChangeListener((view, hasFocus) -> {
                if (!hasFocus) {
                    try {
                        int entered = Integer.parseInt(minutes.getText().toString());
                        if (entered > 1440) minutes.setText("1440");
                    } catch (NumberFormatException ignored) { }
                }
            });
            minutes.addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
                @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                    int value = 0;
                    try {
                        if (s.length() > 0) value = Math.min(Integer.parseInt(s.toString()), 1440);
                    } catch (NumberFormatException ignored) { }
                    p.edit().putInt(base + "_minutes", value).apply();
                    if (value <= 0 && done.isChecked()) {
                        done.setChecked(false);
                    }
                    updateProgress();
                }
                @Override public void afterTextChanged(Editable s) { }
            });

            row.addView(plan);
            row.addView(minutes, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            row.addView(done);
            daysContainer.addView(row);
            View divider = new View(this);
            divider.setBackgroundColor(getColor(R.color.verdeaqua));
            daysContainer.addView(divider, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 1));
        }
    }

    private void savePlan() {
        String activity = activityInput.getText().toString().trim();
        String goalText = goalInput.getText().toString().trim();
        if (activity.isEmpty()) {
            activityInput.setError("Escribe el tipo de actividad");
            return;
        }
        int goal;
        try {
            goal = Integer.parseInt(goalText);
            if (goal <= 0 || goal > 10000) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            goalInput.setError("Introduce una meta semanal válida en minutos");
            return;
        }
        getSharedPreferences(PREFS, MODE_PRIVATE).edit()
                .putString("activity", activity).putInt("goal", goal).apply();
        Toast.makeText(this, "Plan semanal guardado", Toast.LENGTH_SHORT).show();
        updateProgress();
    }

    private void confirmClearPlan() {
        new AlertDialog.Builder(this)
                .setTitle("Borrar mi plan")
                .setMessage("Se eliminarán la actividad, la meta y los registros semanales guardados. ¿Deseas continuar?")
                .setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss())
                .setPositiveButton("Borrar", (dialog, which) -> clearPlan())
                .show();
    }

    private void clearPlan() {
        getSharedPreferences(PREFS, MODE_PRIVATE).edit().clear().apply();
        activityInput.setText("");
        goalInput.setText("");
        daysContainer.removeAllViews();
        buildDayRows();
        updateProgress();
        Toast.makeText(this, "Plan y registros borrados", Toast.LENGTH_SHORT).show();
    }

    private void updateProgress() {
        android.content.SharedPreferences p = getSharedPreferences(PREFS, MODE_PRIVATE);
        int selected = 0, done = 0, totalMinutes = 0;
        for (int i = 0; i < DAYS.length; i++) {
            String base = weekKey + "_day_" + i;
            if (p.getBoolean(base + "_planned", false)) {
                selected++;
                if (p.getBoolean(base + "_done", false)) {
                    done++;
                    totalMinutes += p.getInt(base + "_minutes", 0);
                }
            }
        }
        int goal = p.getInt("goal", 0);
        String activity = p.getString("activity", "");
        String detail = activity.isEmpty() ? "Aún no has definido una actividad." : "Actividad: " + activity;
        String target = goal > 0 ? "Meta semanal: " + goal + " minutos." : "Define tu meta semanal en minutos.";
        String time = goal > 0 ? "Tiempo completado: " + totalMinutes + " de " + goal
                + " min (" + Math.min(100, totalMinutes * 100 / goal) + "%)." :
                "Tiempo completado: " + totalMinutes + " min.";
        progressText.setText(detail + "\n" + target + "\n" + time
                + "\nDías completados: " + done + " de " + selected + " planificados esta semana.");
    }

    @Override public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
