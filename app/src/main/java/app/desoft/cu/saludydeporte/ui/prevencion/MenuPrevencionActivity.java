package app.desoft.cu.saludydeporte.ui.prevencion;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;

import java.util.ArrayList;
import java.util.List;

import app.desoft.cu.saludydeporte.R;
import app.desoft.cu.saludydeporte.ui.common.InteractiveMenuAdapter;
import app.desoft.cu.saludydeporte.ui.common.BaseMenuActivity;
import app.desoft.cu.saludydeporte.ui.nutricion.CuadroComparativoActivity;

public class MenuPrevencionActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_prevencion);

        ListView listView = (ListView) findViewById(R.id.listview);

        List<String> list = new ArrayList<>();
        list.add("\nRecomendaciones generales para practicar actividad física de forma segura\n");
        list.add("\nCuándo se debe detener la actividad física\n");
        list.add("\nPrevención y señales de alarma en personas con obesidad\n");
        list.add("\nPrevención y señales de alarma en personas con diabetes mellitus\n");
        list.add("\nPrevención y señales de alarma en personas con hipertensión arterial\n");
        list.add("\nPrevención y señales de alarma en personas con asma\n");
        list.add("\nCuadro comparativo de las principales señales de alarma\n");
        list.add("\nMensaje educativo final para los usuarios de la aplicación\n\n");
        InteractiveMenuAdapter menuAdapter = new InteractiveMenuAdapter(this, list);
        listView.setAdapter(menuAdapter);
        listView.setDivider(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
        listView.setDividerHeight(dpMenu(8));
        listView.setSelector(android.R.color.transparent);
        listView.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        listView.setPadding(0, dpMenu(6), 0, dpMenu(12));
        listView.setClipToPadding(false);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position==0) {
                    //clicked Recomendaciones generales para practicar actividad física de forma segura

                     openSection(new Intent(MenuPrevencionActivity.this, RecomendacionesGeneralesActivity.class));

                }else if (position==1) {
                    //clicked Cuándo se debe detener la actividad física

                    openSection(new Intent(MenuPrevencionActivity.this, DetenerActividadFisicaActivity.class));

                }else if (position==2) {
                    //clicked Prevención y señales de alarma en personas con obesidad

                    openSection(new Intent(MenuPrevencionActivity.this, AlarmaObesidadActivity.class));

                }else if (position==3) {
                    //clicked Prevención y señales de alarma en personas con diabetes mellitus

                    openSection(new Intent(MenuPrevencionActivity.this, AlarmaDiabetesActivity.class));

                }else if (position==4) {
                    //clicked Prevención y señales de alarma en personas con hipertensión arterial

                    openSection(new Intent(MenuPrevencionActivity.this, AlarmaHipertensosActivity.class));

                }else if (position==5) {
                    //clicked Prevención y señales de alarma en personas con asma

                    openSection(new Intent(MenuPrevencionActivity.this, AlarmaAsmaActivity.class));

                }else if (position==6) {
                    //clicked Cuadro comparativo de las principales señales de alarma

                    openSection(new Intent(MenuPrevencionActivity.this, CuadroComparativoActivity.class));

                }else if (position==7) {
                    //clicked Mensaje educativo final para los usuarios de la aplicación

                    openSection(new Intent(MenuPrevencionActivity.this, MensajePrevencionActivity.class));

                }else {
                }
            }

        });
    }

    private int dpMenu(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void openSection(Intent intent) {
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
