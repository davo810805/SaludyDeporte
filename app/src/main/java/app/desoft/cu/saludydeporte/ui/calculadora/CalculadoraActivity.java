package app.desoft.cu.saludydeporte.ui.calculadora;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import app.desoft.cu.saludydeporte.R;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class CalculadoraActivity extends AppCompatActivity {

    private static final Locale ES = Locale.forLanguageTag("es");

    private TextInputEditText etPeso, etEstatura, etCintura, etCadera;
    private RadioButton rbHombre;
    private TextView tvErrorImc, tvErrorIcc;
    private MaterialCardView cardImc, cardIcc;
    private TextView tvImcValor, tvImcCategoria, tvPesoSano, tvSalirObesidad, tvPesoNormal;
    private TextView tvIccValor, tvIccRiesgo, tvIccReferencia;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculadora);

        View root = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        etPeso = findViewById(R.id.etPeso);
        etEstatura = findViewById(R.id.etEstatura);
        etCintura = findViewById(R.id.etCintura);
        etCadera = findViewById(R.id.etCadera);
        rbHombre = findViewById(R.id.rbHombre);
        tvErrorImc = findViewById(R.id.tvErrorImc);
        tvErrorIcc = findViewById(R.id.tvErrorIcc);
        cardImc = findViewById(R.id.cardImc);
        cardIcc = findViewById(R.id.cardIcc);
        tvImcValor = findViewById(R.id.tvImcValor);
        tvImcCategoria = findViewById(R.id.tvImcCategoria);
        tvPesoSano = findViewById(R.id.tvPesoSano);
        tvSalirObesidad = findViewById(R.id.tvSalirObesidad);
        tvPesoNormal = findViewById(R.id.tvPesoNormal);
        tvIccValor = findViewById(R.id.tvIccValor);
        tvIccRiesgo = findViewById(R.id.tvIccRiesgo);
        tvIccReferencia = findViewById(R.id.tvIccReferencia);

        ((MaterialButton) findViewById(R.id.btnImc)).setOnClickListener(v -> calcularImc());
        ((MaterialButton) findViewById(R.id.btnIcc)).setOnClickListener(v -> calcularIcc());
        ((RadioGroup) findViewById(R.id.rgSexo)).setOnCheckedChangeListener((group, id) -> cardIcc.setVisibility(View.GONE));
    }

    private void calcularImc() {
        Double peso = aDecimal(etPeso.getText());
        Double estatura = aDecimal(etEstatura.getText());
        CalculadoraSalud.ResultadoImc r = (peso == null || estatura == null)
                ? null : CalculadoraSalud.calcularImc(peso, estatura);
        if (r == null) {
            cardImc.setVisibility(View.GONE);
            tvErrorImc.setText("Revisa el peso (kg) y la estatura (cm).");
            tvErrorImc.setVisibility(View.VISIBLE);
            return;
        }
        tvErrorImc.setVisibility(View.GONE);
        tvImcValor.setText(f(r.imc, 1));
        tvImcCategoria.setText(r.categoria.nombre);
        tvPesoSano.setText("Peso saludable para tu estatura: " + f(r.pesoSanoMinKg, 1) + " – " + f(r.pesoSanoMaxKg, 1) + " kg");
        if (r.imc >= 30.0) {
            tvSalirObesidad.setText("Para salir del rango de obesidad (IMC inferior a 30): bajar "
                    + f(r.bajarParaSalirDeObesidadKg, 1) + " kg.");
        } else {
            tvSalirObesidad.setText("No estás en el rango de obesidad según el IMC.");
        }
        if (r.imc < 18.5) {
            double aumentarKg = r.pesoSanoMinKg - peso;
            tvPesoNormal.setText("Para entrar en el rango de peso saludable (IMC 18,5): "
                    + "aumentar aproximadamente " + f(aumentarKg, 1) + " kg.");
        } else if (r.bajarParaPesoNormalKg > 0) {
            tvPesoNormal.setText("Para alcanzar el límite superior del rango saludable "
                    + "(IMC 24,9): bajar " + f(r.bajarParaPesoNormalKg, 1) + " kg.");
        } else {
            tvPesoNormal.setText("Ya estás dentro del rango saludable de IMC.");
        }
        cardImc.setVisibility(View.VISIBLE);
    }

    private void calcularIcc() {
        Double cintura = aDecimal(etCintura.getText());
        Double cadera = aDecimal(etCadera.getText());
        CalculadoraSalud.Sexo sexo = rbHombre.isChecked() ? CalculadoraSalud.Sexo.HOMBRE : CalculadoraSalud.Sexo.MUJER;
        CalculadoraSalud.ResultadoIcc r = (cintura == null || cadera == null)
                ? null : CalculadoraSalud.calcularIcc(cintura, cadera, sexo);
        if (r == null) {
            cardIcc.setVisibility(View.GONE);
            tvErrorIcc.setText("Revisa cintura y cadera (cm).");
            tvErrorIcc.setVisibility(View.VISIBLE);
            return;
        }
        tvErrorIcc.setVisibility(View.GONE);
        tvIccValor.setText(f(r.icc, 2));
        tvIccRiesgo.setText(r.riesgo.nombre);
        tvIccReferencia.setText(r.referencia);
        cardIcc.setVisibility(View.VISIBLE);
    }

    private static Double aDecimal(CharSequence texto) {
        if (texto == null) return null;
        String s = texto.toString().trim().replace(',', '.');
        if (s.isEmpty()) return null;
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static String f(double valor, int decimales) {
        return String.format(ES, "%." + decimales + "f", valor);
    }
}

