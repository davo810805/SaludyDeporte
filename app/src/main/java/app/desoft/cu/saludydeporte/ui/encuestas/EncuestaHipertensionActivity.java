package app.desoft.cu.saludydeporte.ui.encuestas;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import app.desoft.cu.saludydeporte.R;

public class EncuestaHipertensionActivity extends AppCompatActivity {

    public static final String CORRECT_ANSWER = "correct_answer";
    public static final String CURRENT_QUESTION = "current_question";
    public static final String ANSWER_IS_CORRECT = "answer_is_correct";
    public static final String ANSWER = "answer";

    private int ids_answers[] = {
            R.id.answer1_hipertension, R.id.answer2_hipertension, R.id.answer3_hipertension, R.id.answer4_hipertension
    };
    private String[] encuesta_hipertension;

    private TextView text_question;
    private TextView text_progress;
    private RadioGroup group;
    private Button btn_next, btn_prev;

    private int correct_answer;
    private int current_question;
    private boolean[] answer_is_correct;
    private int[] answer;


    @Override
    protected void onSaveInstanceState(Bundle outState) {
        Log.i("lifecycle", "onSaveInstanceState");
        super.onSaveInstanceState(outState);
        outState.putInt(CORRECT_ANSWER, correct_answer);
        outState.putInt(CURRENT_QUESTION, current_question);
        outState.putBooleanArray(ANSWER_IS_CORRECT, answer_is_correct);
        outState.putIntArray(ANSWER, answer);
    }

    @Override
    protected void onStop() {
        Log.i("lifecycle", "onStop");
        super.onStop();
    }

    @Override
    protected void onStart() {
        Log.i("lifecycle", "onStart");
        super.onStart();
    }

    @Override
    protected void onDestroy() {
        Log.i("lifecycle", "onDestroy");
        super.onDestroy();
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_encuesta_hipertension);

        text_question = (TextView) findViewById(R.id.text_question_hipertension);
        text_progress = (TextView) findViewById(R.id.progress_question_hipertension);
        group = (RadioGroup) findViewById(R.id.answer_group_hipertension);
        btn_next = (Button) findViewById(R.id.btn_check_hipertension);
        btn_prev = (Button) findViewById(R.id.btn_prev_hipertension);

        encuesta_hipertension = getResources().getStringArray(R.array.encuesta_hipertension);

        if (savedInstanceState == null) {
            startOver();
        } else {
            Bundle state = savedInstanceState;
            correct_answer = state.getInt(CORRECT_ANSWER);
            current_question = state.getInt(CURRENT_QUESTION);
            answer_is_correct = state.getBooleanArray(ANSWER_IS_CORRECT);
            answer = state.getIntArray(ANSWER);
            showQuestion();
        }

        btn_next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
                showAnswerFeedback();
                if (current_question < encuesta_hipertension.length-1) {
                    current_question++;
                    showQuestion();
                } else {
                    checkResults();
                }
            }
        });

        btn_prev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
                if (current_question > 0) {
                    current_question--;
                    showQuestion();
                }
            }
        });
    }

    private void startOver() {
        answer_is_correct = new boolean[encuesta_hipertension.length];
        answer = new int[encuesta_hipertension.length];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = -1;
        }
        current_question = 0;
        showQuestion();
    }

    private void checkResults() {
        int correctas = 0, incorrectas = 0, nocontestadas = 0;
        for (int i = 0; i < encuesta_hipertension.length; i++) {
            if (answer_is_correct[i]) correctas++;
            else if (answer[i] == -1) nocontestadas++;
            else incorrectas++;
        }

        // TODO: Permitir traducción de este texto:
        String message =
                String.format("Correctas: %d\nIncorrectas: %d\nNo contestadas: %d\n",
                        correctas, incorrectas, nocontestadas);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.results);
        builder.setMessage(message);
        builder.setCancelable(false);
        builder.setPositiveButton(R.string.finish, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        });
        builder.setNegativeButton(R.string.start_over, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                startOver();
            }
        });
        builder.create().show();
    }

    private void checkAnswer() {
        int id = group.getCheckedRadioButtonId();
        int ans = -1;
        for (int i = 0; i < ids_answers.length; i++) {
            if (ids_answers[i] == id) {
                ans = i;
            }
        }
        answer_is_correct[current_question] = ans != -1 && correct_answer >= 0 && ans == correct_answer;
        answer[current_question] = ans;
    }

    private void showAnswerFeedback() {
        int selectedAnswer = answer[current_question];
        String message;

        if (selectedAnswer == -1) {
            message = "Pregunta sin responder.";
            if (correct_answer >= 0) {
                RadioButton correctOption = findViewById(ids_answers[correct_answer]);
                message += " Respuesta correcta: " + correctOption.getText();
            }
        } else if (answer_is_correct[current_question]) {
            message = "¡Muy bien! Respuesta correcta.";
        } else if (correct_answer >= 0) {
            RadioButton correctOption = findViewById(ids_answers[correct_answer]);
            message = "Respuesta incorrecta. La correcta es: " + correctOption.getText();
        } else {
            message = "Respuesta registrada.";
        }

        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    private void showQuestion() {
        correct_answer = -1;
        String q = encuesta_hipertension[current_question];
        String[] parts = q.split(";", -1);

        group.clearCheck();

        text_question.setText(parts[0]);
        text_progress.setText("Pregunta " + (current_question + 1) + " de " + encuesta_hipertension.length);
        for (int i = 0; i < ids_answers.length; i++) {
            RadioButton rb = (RadioButton) findViewById(ids_answers[i]);
            String ans = parts[i+1];
            if (!ans.isEmpty() && ans.charAt(0) == '*') {
                correct_answer = i;
                ans = ans.substring(1);
            }
            rb.setText(ans);
            if (answer[current_question] == i) {
                rb.setChecked(true);
            }
        }
        if (current_question == 0) {
            btn_prev.setVisibility(View.GONE);
        } else {
            btn_prev.setVisibility(View.VISIBLE);
        }
        if (current_question == encuesta_hipertension.length-1) {
            btn_next.setText(R.string.finish);
        } else {
            btn_next.setText(R.string.next);
        }
    }
}
