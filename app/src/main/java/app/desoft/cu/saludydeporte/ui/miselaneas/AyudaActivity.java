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
            {"1. ¿Qué es Salud y Deporte?",
                    "Salud y Deporte es una aplicación educativa para consultar contenidos sobre actividad física, deporte, hábitos saludables y prevención de enfermedades no transmisibles. Está organizada por temas para facilitar el aprendizaje y la consulta."},
            {"2. Cómo navegar por la aplicación",
                    "Desde la página principal puedes entrar a los accesos destacados. También puedes abrir el menú lateral con el icono de navegación para ver las secciones disponibles. Selecciona un apartado para consultar sus contenidos. Para regresar al inicio, abre nuevamente el menú lateral y elige Página principal. El botón Atrás del dispositivo permite volver a la pantalla anterior."},
            {"3. Página principal y objetivos",
                    "La página principal reúne accesos directos a Actividad y Salud, Deporte y Salud, Deporte y Comunidad y Objetivo. El apartado Objetivo explica la finalidad educativa de la aplicación y su enfoque en la promoción de estilos de vida activos y saludables."},
            {"4. Actividad física, deporte y comunidad",
                    "En Actividad y Salud encontrarás información sobre qué es la actividad física, sus tipos, beneficios y recomendaciones. Deporte y Salud aborda la relación entre ejercicio y bienestar. Deporte y Comunidad destaca la participación social y comunitaria como apoyo para mantener hábitos activos."},
            {"5. Secciones sobre enfermedades",
                    "Los apartados de obesidad, hipertensión arterial, diabetes mellitus y asma bronquial reúnen información educativa sobre cada condición, sus características, recomendaciones y relación con la actividad física. Explora los submenús de cada tema para consultar sus contenidos específicos."},
            {"6. Programas y rutinas de ejercicios",
                    "En las secciones correspondientes se presentan objetivos, etapas, orientaciones metodológicas y ejercicios recomendados. Algunas rutinas incluyen imágenes demostrativas y propuestas para diferentes condiciones. Lee las indicaciones antes de realizar los ejercicios, respeta tus capacidades y no avances a una actividad más exigente si no estás preparado."},
            {"7. Parques y equipos biosaludables",
                    "El apartado Biosaludable explica qué son estos espacios, sus beneficios y los equipos disponibles. En las fichas de los aparatos puedes consultar su función, los grupos musculares o articulaciones implicados, indicaciones, precauciones y formas de utilización. Realiza los movimientos de manera controlada y utiliza cada equipo según sus indicaciones."},
            {"8. Nutrición y vida saludable",
                    "Consulta los apartados de Nutrición, Prevención y Vida Saludable para ampliar información sobre alimentación equilibrada, hidratación, actividad física y otros hábitos que contribuyen al bienestar. Los contenidos son orientativos y no sustituyen una valoración individual."},
            {"9. Calculadora y recursos de consulta",
                    "La aplicación incluye una calculadora relacionada con el índice de masa corporal (IMC). Introduce los datos solicitados y revisa el resultado como una referencia orientativa, no como un diagnóstico. El Glosario permite consultar términos y la Bibliografía reúne fuentes utilizadas en los contenidos."},
            {"10. Cuestionarios y encuestas",
                    "En el menú de conocimiento puedes acceder a los cuestionarios sobre obesidad, asma, diabetes e hipertensión. Lee cada pregunta con atención y selecciona la respuesta que consideres correcta. Estos cuestionarios tienen finalidad educativa y de autoevaluación; no constituyen un diagnóstico médico."},
            {"11. Cómo volver al inicio desde cualquier sección",
                    "Si accediste a un contenido desde el menú lateral, abre de nuevo el Drawer y selecciona Página principal. Si entraste desde una tarjeta de la página principal, utiliza Atrás para regresar. Si una pantalla secundaria se abrió como actividad independiente, utiliza su botón de regreso o la navegación del dispositivo."},
            {"12. Recomendaciones de seguridad",
                    "La información de esta aplicación es educativa y no sustituye la consulta con profesionales de la salud. Si tienes una enfermedad crónica, síntomas o dudas sobre qué ejercicios realizar, solicita orientación profesional antes de comenzar. Aumenta la actividad de forma gradual, hidrátate y detente ante dolor en el pecho, mareo intenso, dificultad respiratoria inusual u otros síntomas preocupantes."},
            {"13. Plan semanal y Entrenador personal",
                    "En el menú lateral encontrarás Plan semanal de ejercicios y Entrenador personal. En el plan semanal escribe la actividad y tu meta en minutos, marca los días previstos, registra los minutos realizados y selecciona «Hecho» al completar cada sesión. El apartado de progreso muestra los minutos y días completados; puedes guardar o borrar la planificación. El Entrenador personal permite introducir edad, peso, estatura, experiencia, objetivo, condiciones de salud, disponibilidad y equipamiento para generar una propuesta inicial organizada por días. También puedes guardar, compartir o borrar la rutina. Las cuatro rutinas de ejercicios incluyen controles para iniciar, pausar, reanudar, reiniciar y finalizar, además de un registro acumulado del tiempo de las sesiones."},
            {"14. Funciones propuestas para futuras versiones",
                    "Entre las mejoras que podrían incorporarse más adelante están un buscador interno, favoritos, registro de hidratación, descanso y alimentación, consejos y retos, logros e insignias y notificaciones configurables. Estas propuestas no deben confundirse con funciones que ya estén disponibles en la versión actual."},
            {"15. Ayuda y sugerencias",
                    "Para comunicar un problema, indica el nombre de la sección donde ocurrió y describe qué estabas haciendo. Así será más fácil localizar y corregir el inconveniente. Revisa también que estés utilizando la versión más reciente disponible de la aplicación."}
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
