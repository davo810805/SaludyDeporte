package app.desoft.cu.saludydeporte.ui.miselaneas;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

import app.desoft.cu.saludydeporte.R;

public class AyudaActivity extends AppCompatActivity {

    private final List<TextView> sectionBodies = new ArrayList<>();
    private final List<TextView> sectionArrows = new ArrayList<>();

    private static final String[][] HELP_SECTIONS = {
            {"1. Bienvenido a Salud y Deporte",
                    "Esta aplicación reúne información educativa sobre actividad física, hábitos saludables y prevención de enfermedades no transmisibles. Su propósito es ayudarte a consultar contenidos y orientaciones para adoptar una vida más activa y cuidar tu salud."},
            {"2. Cómo moverte por la aplicación",
                    "Abre el menú lateral desde el icono de la esquina superior. Selecciona el tema que deseas consultar y utiliza las opciones de cada apartado para avanzar por sus contenidos. Puedes regresar al menú en cualquier momento para explorar otra sección."},
            {"3. Deporte, actividad física y salud",
                    "En los apartados Deporte y Salud, Deporte y Comunidad y Actividad y Salud encontrarás información sobre la importancia del movimiento, sus beneficios y su papel en el bienestar individual y colectivo."},
            {"4. Contenidos sobre enfermedades",
                    "Las secciones de asma bronquial, diabetes mellitus, hipertensión arterial y obesidad reúnen conceptos, recomendaciones, objetivos y orientaciones para la práctica de actividad física. Lee las indicaciones de cada apartado y respeta las recomendaciones dirigidas a cada condición."},
            {"5. Espacios biosaludables",
                    "En Biosaludable puedes conocer los aparatos, sus beneficios y ejemplos de ejercicios. Consulta las rutinas ilustradas y adapta la actividad a tus capacidades. No fuerces un movimiento ni utilices un equipo si no conoces su funcionamiento."},
            {"6. Encuestas y herramientas",
                    "El menú de encuestas permite responder cuestionarios educativos sobre obesidad, hipertensión, diabetes y asma. También puedes consultar el glosario para aclarar términos, la bibliografía para conocer las fuentes y la calculadora disponible en el apartado correspondiente."},
            {"7. Recomendaciones para usar la app con seguridad",
                    "La información de la aplicación es educativa y no sustituye la valoración de un profesional de la salud. Si tienes una enfermedad crónica o vas a comenzar un programa de ejercicios, consulta previamente con personal cualificado. Ajusta la intensidad a tu condición física y detén la actividad si aparecen síntomas de alarma."},
            {"8. Ayuda y contacto",
                    "Si encuentras un problema técnico o deseas enviar una sugerencia sobre la aplicación, puedes escribir a: david810805@gmail.com. Describe brevemente el inconveniente y, si es posible, indica en qué sección ocurrió."}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ayuda);

        View root = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        LinearLayout actions = findViewById(R.id.helpActions);
        LinearLayout sections = findViewById(R.id.helpSections);
        addActionButton(actions, "Expandir todo", true);
        addActionButton(actions, "Contraer todo", false);

        for (String[] section : HELP_SECTIONS) {
            addExpandableSection(sections, section[0], section[1]);
        }
    }

    private void addActionButton(LinearLayout parent, String label, boolean expand) {
        MaterialButton button = new MaterialButton(this);
        button.setText(label);
        button.setTextSize(12);
        button.setAllCaps(false);
        button.setCornerRadius(dp(18));
        button.setInsetTop(0);
        button.setInsetBottom(0);
        button.setBackgroundTintList(ColorStateList.valueOf(
                expand ? Color.rgb(52, 160, 100) : Color.rgb(8, 110, 135)));
        button.setTextColor(Color.WHITE);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                0, dp(44), 1f);
        params.setMargins(dp(4), 0, dp(4), 0);
        parent.addView(button, params);
        button.setOnClickListener(v -> setAllSectionsExpanded(expand));
    }

    private void addExpandableSection(LinearLayout parent, String title, String description) {
        MaterialCardView card = new MaterialCardView(this);
        card.setRadius(dp(15));
        card.setCardElevation(dp(2));
        card.setUseCompatPadding(true);
        card.setCardBackgroundColor(Color.WHITE);
        card.setStrokeWidth(dp(1));
        card.setStrokeColor(Color.rgb(76, 192, 157));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        cardParams.setMargins(dp(3), dp(4), dp(3), dp(5));

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(16), dp(15), dp(16), dp(15));

        TextView heading = new TextView(this);
        heading.setText(title);
        heading.setTextColor(Color.rgb(8, 110, 135));
        heading.setTextSize(16);
        heading.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        heading.setGravity(Gravity.CENTER_VERTICAL);
        header.addView(heading, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        TextView arrow = new TextView(this);
        arrow.setText("+");
        arrow.setTextColor(Color.rgb(52, 160, 100));
        arrow.setTextSize(24);
        arrow.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        arrow.setGravity(Gravity.CENTER);
        header.addView(arrow, new LinearLayout.LayoutParams(dp(32),
                LinearLayout.LayoutParams.WRAP_CONTENT));

        TextView body = new TextView(this);
        body.setText(description);
        body.setTextColor(Color.rgb(45, 59, 61));
        body.setTextSize(15);
        body.setLineSpacing(dp(3), 1.08f);
        body.setPadding(dp(16), 0, dp(16), dp(18));
        body.setVisibility(View.GONE);

        content.addView(header);
        content.addView(body);
        card.addView(content);
        parent.addView(card, cardParams);

        sectionBodies.add(body);
        sectionArrows.add(arrow);

        View.OnClickListener toggle = v -> setSectionExpanded(body, arrow,
                body.getVisibility() != View.VISIBLE);
        card.setOnClickListener(toggle);
        card.setClickable(true);
        card.setFocusable(true);
        card.setContentDescription(title + ". Toca para mostrar u ocultar la información.");
    }

    private void setAllSectionsExpanded(boolean expanded) {
        for (int i = 0; i < sectionBodies.size(); i++) {
            setSectionExpanded(sectionBodies.get(i), sectionArrows.get(i), expanded);
        }
    }

    private void setSectionExpanded(TextView body, TextView arrow, boolean expanded) {
        body.setVisibility(expanded ? View.VISIBLE : View.GONE);
        arrow.setText(expanded ? "−" : "+");
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
