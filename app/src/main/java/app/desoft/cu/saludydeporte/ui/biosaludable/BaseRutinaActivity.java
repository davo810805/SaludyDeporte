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

        Chronometer chronometer = findViewById(R.id.chronometerRutina);
        Button start = findViewById(R.id.btnIniciarRutina);
        Button pause = findViewById(R.id.btnPausarRutina);
        Button reset = findViewById(R.id.btnReiniciarRutina);

        chronometer.setBase(SystemClock.elapsedRealtime());
        chronometer.setFormat("Tiempo: %s");

        start.setOnClickListener(v -> chronometer.start());
        pause.setOnClickListener(v -> chronometer.stop());
        reset.setOnClickListener(v -> {
            chronometer.stop();
            chronometer.setBase(SystemClock.elapsedRealtime());
        });
    }
}
