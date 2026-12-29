package app.desoft.cu.saludydeporte.ui.biosaludable;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import app.desoft.cu.saludydeporte.R;

/**
 * Comportamiento compartido del temporizador y registro local de las cuatro rutinas.
 * El cronómetro es opcional y no prescribe duración ni intensidad del ejercicio.
 */
public abstract class BaseRutinaActivity extends AppCompatActivity {

    private static final String STATE_ELAPSED = "rutina_elapsed";
    private static final String STATE_RUNNING = "rutina_running";
    private static final String PREFS_STATS = "rutina_stats";

    private Chronometer chronometer;
    private long elapsedMillis = 0L;
    private boolean running = false;
    private TextView summary;

    protected abstract int getLayoutResId();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(getLayoutResId());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        chronometer = findViewById(R.id.chronometerRutina);
        Button start = findViewById(R.id.btnIniciarRutina);
        Button pause = findViewById(R.id.btnPausarRutina);
        Button reset = findViewById(R.id.btnReiniciarRutina);
        Button finish = findViewById(R.id.btnFinalizarRutina);
        summary = findViewById(R.id.txtResumenRutina);

        if (savedInstanceState != null) {
            elapsedMillis = savedInstanceState.getLong(STATE_ELAPSED, 0L);
            running = savedInstanceState.getBoolean(STATE_RUNNING, false);
        }

        chronometer.setFormat("Tiempo: %s");
        updateChronometerBase();
        if (running) {
            chronometer.start();
        }
        updateSummary();

        start.setOnClickListener(v -> {
            if (!running) {
                updateChronometerBase();
                chronometer.start();
                running = true;
            }
        });

        pause.setOnClickListener(v -> {
            if (running) {
                elapsedMillis = SystemClock.elapsedRealtime() - chronometer.getBase();
                chronometer.stop();
                running = false;
            }
        });

        reset.setOnClickListener(v -> {
            chronometer.stop();
            elapsedMillis = 0L;
            running = false;
            updateChronometerBase();
        });

        finish.setOnClickListener(v -> saveCompletedSession());
    }

    private void updateChronometerBase() {
        chronometer.setBase(SystemClock.elapsedRealtime() - elapsedMillis);
    }

    private void saveCompletedSession() {
        if (running) {
            elapsedMillis = SystemClock.elapsedRealtime() - chronometer.getBase();
            chronometer.stop();
            running = false;
        }

        if (elapsedMillis <= 0L) {
            Toast.makeText(this, "Inicia la actividad antes de guardar una sesión.", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences preferences = getSharedPreferences(PREFS_STATS, MODE_PRIVATE);
        String key = getClass().getSimpleName();
        int sessions = preferences.getInt(key + "_sessions", 0) + 1;
        long totalMillis = preferences.getLong(key + "_total_millis", 0L) + elapsedMillis;

        preferences.edit()
                .putInt(key + "_sessions", sessions)
                .putLong(key + "_total_millis", totalMillis)
                .apply();

        elapsedMillis = 0L;
        updateChronometerBase();
        updateSummary();
        Toast.makeText(this, "Sesión guardada. ¡Buen trabajo!", Toast.LENGTH_SHORT).show();
    }

    private void updateSummary() {
        SharedPreferences preferences = getSharedPreferences(PREFS_STATS, MODE_PRIVATE);
        String key = getClass().getSimpleName();
        int sessions = preferences.getInt(key + "_sessions", 0);
        long totalSeconds = preferences.getLong(key + "_total_millis", 0L) / 1000L;
        long minutes = totalSeconds / 60L;
        long seconds = totalSeconds % 60L;
        summary.setText("Tu progreso: " + sessions + " sesiones guardadas · "
                + minutes + " min " + seconds + " s acumulados");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        if (running && chronometer != null) {
            elapsedMillis = SystemClock.elapsedRealtime() - chronometer.getBase();
        }
        outState.putLong(STATE_ELAPSED, elapsedMillis);
        outState.putBoolean(STATE_RUNNING, running);
        super.onSaveInstanceState(outState);
    }
}
