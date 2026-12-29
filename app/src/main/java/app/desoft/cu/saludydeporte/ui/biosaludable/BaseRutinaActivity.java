package app.desoft.cu.saludydeporte.ui.biosaludable;

import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.Chronometer;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import app.desoft.cu.saludydeporte.R;

/**
 * Comportamiento compartido del temporizador de las cuatro rutinas.
 * El cronómetro es opcional y no prescribe duración ni intensidad del ejercicio.
 */
public abstract class BaseRutinaActivity extends AppCompatActivity {

    private static final String STATE_ELAPSED = "rutina_elapsed";
    private static final String STATE_RUNNING = "rutina_running";

    private Chronometer chronometer;
    private long elapsedMillis = 0L;
    private boolean running = false;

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

        if (savedInstanceState != null) {
            elapsedMillis = savedInstanceState.getLong(STATE_ELAPSED, 0L);
            running = savedInstanceState.getBoolean(STATE_RUNNING, false);
        }

        chronometer.setFormat("Tiempo: %s");
        updateChronometerBase();
        if (running) {
            chronometer.start();
        }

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
    }

    private void updateChronometerBase() {
        chronometer.setBase(SystemClock.elapsedRealtime() - elapsedMillis);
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
