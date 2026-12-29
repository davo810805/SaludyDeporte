package app.desoft.cu.saludydeporte.ui.plan;

import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.Locale;

import app.desoft.cu.saludydeporte.R;

/** Plan semanal personalizable; el usuario define su actividad y su propia meta. */
public class PlanEjercicioActivity extends AppCompatActivity {
    private static final String PREFS = "plan_ejercicio_semanal";
    private static final String[] DAYS = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
    private EditText activityInput, goalInput;
    private TextView progressText;
    private LinearLayout daysContainer;
    private final CheckBox[] planned = new CheckBox[7];
    private final CheckBox[] completed = new CheckBox[7];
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

        Calendar calendar = Calendar.getInstance();
        weekKey = String.format(Locale.ROOT, "%d_%d", calendar.get(Calendar.YEAR),
                calendar.get(Calendar.WEEK_OF_YEAR));
        loadPlan();
        buildDayRows();
        save.setOnClickListener(v -> savePlan());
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
            final int day = i;
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(4, 6, 4, 6);

            CheckBox plan = new CheckBox(this);
            plan.setText(DAYS[i]);
            plan.setTextColor(getColor(R.color.azuloscuro));
            plan.setLayoutParams(new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            CheckBox done = new CheckBox(this);
            done.setText("Realizado");
            done.setTextColor(getColor(R.color.verdeoscuro));
            done.setEnabled(false);

            String base = weekKey + "_day_" + i;
            plan.setChecked(p.getBoolean(base + "_planned", false));
            done.setChecked(p.getBoolean(base + "_done", false));
            done.setEnabled(plan.isChecked());
            plan.setOnCheckedChangeListener((button, checked) -> {
                done.setEnabled(checked);
                if (!checked) done.setChecked(false);
                p.edit().putBoolean(base + "_planned", checked)
                        .putBoolean(base + "_done", checked && done.isChecked()).apply();
                updateProgress();
            });
            done.setOnCheckedChangeListener((button, checked) -> {
                if (plan.isChecked()) {
                    p.edit().putBoolean(base + "_done", checked).apply();
                    updateProgress();
                }
            });
            planned[i] = plan;
            completed[i] = done;
            row.addView(plan);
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

    private void updateProgress() {
        android.content.SharedPreferences p = getSharedPreferences(PREFS, MODE_PRIVATE);
        int selected = 0, done = 0;
        for (int i = 0; i < DAYS.length; i++) {
            String base = weekKey + "_day_" + i;
            if (p.getBoolean(base + "_planned", false)) {
                selected++;
                if (p.getBoolean(base + "_done", false)) done++;
            }
        }
        int goal = p.getInt("goal", 0);
        String activity = p.getString("activity", "");
        String detail = activity.isEmpty() ? "Aún no has definido una actividad." : "Actividad: " + activity;
        String target = goal > 0 ? "Meta semanal: " + goal + " minutos." : "Define tu meta semanal en minutos.";
        progressText.setText(detail + "\n" + target + "\nDías completados: " + done + " de " + selected
                + " planificados esta semana.");
    }

    @Override public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
