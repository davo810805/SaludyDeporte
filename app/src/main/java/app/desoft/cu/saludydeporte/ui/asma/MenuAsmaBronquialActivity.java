package app.desoft.cu.saludydeporte.ui.asma;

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
import app.desoft.cu.saludydeporte.ui.diabetes.ActividadFisicaDiabeticoActivity;
import app.desoft.cu.saludydeporte.ui.diabetes.Beneficios_AF_DiabeticoActivity;
import app.desoft.cu.saludydeporte.ui.diabetes.CaracteristicasTipo1Activity;
import app.desoft.cu.saludydeporte.ui.diabetes.CaracteristicasTipo2Activity;
import app.desoft.cu.saludydeporte.ui.diabetes.ConceptoDiabetesMellitusActivity;
import app.desoft.cu.saludydeporte.ui.diabetes.DiabetesTipo1Activity;
import app.desoft.cu.saludydeporte.ui.diabetes.DiabetesTipo2Activity;
import app.desoft.cu.saludydeporte.ui.diabetes.EfectoAgudoDiabeticoActivity;
import app.desoft.cu.saludydeporte.ui.diabetes.EjerciciosRecomendadosDiabeticoActivity;
import app.desoft.cu.saludydeporte.ui.diabetes.EntrenamientoDiabeticoActivity;
import app.desoft.cu.saludydeporte.ui.diabetes.IndicacionesMDiabeticoActivity;
import app.desoft.cu.saludydeporte.ui.diabetes.MenuDiabetesMellitusActivity;
import app.desoft.cu.saludydeporte.ui.diabetes.ObjetivosGeneralesDiabeticoActivity;
import app.desoft.cu.saludydeporte.ui.diabetes.TenerEncuentaDiabeticoActivity;

public class MenuAsmaBronquialActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_asma_bronquial);

        ListView listView = (ListView) findViewById(R.id.listview);

        List<String> list = new ArrayList<>();
        list.add("\nConcepto de asma bronquial\n");
        list.add("\nClasificación en cuanto a la evolución clínica\n");
        list.add("\nLa edad de comienzo de la enfermedad\n");
        list.add("\nAspecto para el tratamiento de asmáticos\n");
        list.add("\nEtapas del programa\n");
        list.add("\nObjetivos generales y específicos\n");
        list.add("\nObjetivo y contenido del programa\n");
        list.add("\nAgentes o factores estimulantes y desencadenantes de las crisis de asma\n");
        list.add("\nEjercicio físico con riesgo\n");
        list.add("\nOrientaciones metodológicas\n");
        list.add("\nEjercicios Recomendados\n\n");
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
                    //clicked Concepto de asma bronquial

                    openSection(new Intent(MenuAsmaBronquialActivity.this, ConceptoAsmaActivity.class));

                }else if (position==1) {
                    //clicked Clasificación en cuanto a la evolución clínica

                    openSection(new Intent(MenuAsmaBronquialActivity.this, EvolucionClinicaAsmaActivity.class));

                }else if (position==2) {
                    //clicked La edad de comienzo de la enfermedad

                    openSection(new Intent(MenuAsmaBronquialActivity.this, ComienzoEnfermedadActivity.class));

                }else if (position==3) {
                    //clicked Aspecto para el tratamiento de asmáticos

                    openSection(new Intent(MenuAsmaBronquialActivity.this, TratamientoAsmaticoActivity.class));

                }else if (position==4) {
                    //clicked Etapas del programa

                    openSection(new Intent(MenuAsmaBronquialActivity.this, EtapasProgramaAsmaActivity.class));

                }else if (position==5) {
                    //clicked Objetivos generales y específicos

                    openSection(new Intent(MenuAsmaBronquialActivity.this, ObjetivoGeneralAsmaActivity.class));


                }else if (position==6) {
                    //clicked Objetivo y contenido del programa

                    openSection(new Intent(MenuAsmaBronquialActivity.this, ObjetivoContenidoAsmaActivity.class));

                }else if (position==7) {
                    //clicked Agentes o factores estimulantes y desencadenantes de las crisis de asma

                    openSection(new Intent(MenuAsmaBronquialActivity.this, AgentesFactoresAsmaActivity.class));

                }else if (position==8) {
                    //clicked Ejercicio físico con riesgo

                    openSection(new Intent(MenuAsmaBronquialActivity.this, EjercicioRiesgoAsmaActivity.class));

                }else if (position==9) {
                    //clicked Orientaciones metodológicas

                    openSection(new Intent(MenuAsmaBronquialActivity.this, OrientacionesMetodologicasAsmaActivity.class));

                }else if (position==10) {
                    //clicked Ejercicios Recomendados

                    openSection(new Intent(MenuAsmaBronquialActivity.this, EjerciciosRecomendadoAsmaActivity.class));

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
