package app.desoft.cu.saludydeporte.ui.obesidad;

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

public class MenuObesidadActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_obesidad);


        ListView listView = (ListView) findViewById(R.id.listview);

        List<String> list = new ArrayList<>();
        list.add("\nConcepto de obesidad\n");
        list.add("\nClasificación de la obesidad\n");
        list.add("\nTipos de Obesidad\n");
        list.add("\nAspecto para el tratamiento de la obesidad\n");
        list.add("\nEtapas del programa\n");
        list.add("\nCaracterísticas de la etapa I\n");
        list.add("\nCaracterísticas de la etapa II\n");
        list.add("\nCaracterísticas de la etapa III\n");
        list.add("\nObjetivos generales del programa para la obesidad\n");
        list.add("\nContenido del programa de actividad física para la obesidad\n");
        list.add("\nIndicaciones meteorológicas\n");
        list.add("\nAspectos a controlar\n");
        list.add("\nGrado de sobrepeso para la talla\n");
        list.add("\níndice de Cintura/Cadera (ICC)\n");
        list.add("\nCuadro clínico\n");
        list.add("\n4 Pilares para su tratamiento\n");
        list.add("\nEjercicio físico bases fisiológicas\n");
        list.add("\nEfectos del ejercicio físico en el obeso\n");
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
                    //clicked Concepto de obesidad

                   openSection(new Intent(MenuObesidadActivity.this, ConceptoObesidadActivity.class));

                }else if (position==1) {
                    //clicked Clasificación de la obesidad

                    openSection(new Intent(MenuObesidadActivity.this, ClasificacionObesidadActivity.class));

                }else if (position==2) {
                    //clicked Tipos de Obesidad

                    openSection(new Intent(MenuObesidadActivity.this, TiposObesidadActivity.class));

                }else if (position==3) {
                    //clicked Aspecto para el tratamiento de la obesidad

                    openSection(new Intent(MenuObesidadActivity.this, AspectosTratamientoObesidadActivity.class));

                }else if (position==4) {
                    //clicked Etapas del programa

                    openSection(new Intent(MenuObesidadActivity.this, EtapasProgramaObesidadActivity.class));

                }else if (position==5) {
                    //clicked BCaracterísticas de la etapa I

                    openSection(new Intent(MenuObesidadActivity.this, Caracteristica01Activity.class));


                }else if (position==6) {
                    //clicked Características de la etapa II

                    openSection(new Intent(MenuObesidadActivity.this, Caracteristica02Activity.class));

                }else if (position==7) {
                    //clicked Características de la etapa III

                    openSection(new Intent(MenuObesidadActivity.this,Caracteristica03Activity.class));

                }else if (position==8) {
                    //clicked Objetivos Generales del Programa para la Obesidad

                    openSection(new Intent(MenuObesidadActivity.this, ObjetivosGeneralesObesidadActivity.class));

                }else if (position==9) {
                    //clicked Contenido del programa de actividad física para la obesidad

                    openSection(new Intent(MenuObesidadActivity.this, ContenidoProgramaObesidadActivity.class));

                }else if (position==10) {
                    //clicked Indicaciones meteorológicas

                        openSection(new Intent(MenuObesidadActivity.this, IndicacionesMetodologicasObesidadActivity.class));

                }else if (position==11) {
                    //clicked Aspectos a controlar

                        openSection(new Intent(MenuObesidadActivity.this, AspectosCotrolarObesidadActivity.class));

                }else if (position==12) {
                    //clicked Grado de sobrepeso para la talla

                        openSection(new Intent(MenuObesidadActivity.this, GradoSobrepesoObesidadActivity.class));

                }else if (position==13) {
                    //clicked índice de Cintura/Cadera (ICC)

                        openSection(new Intent(MenuObesidadActivity.this, IndiceCinturaObesidadActivity.class));

                }else if (position==14) {
                    //clicked Cuadro clínico

                        openSection(new Intent(MenuObesidadActivity.this, CuadroClinicoObesidadActivity.class));

                }else if (position==15) {
                    //clicked 4 Pilares para su tratamiento

                        openSection(new Intent(MenuObesidadActivity.this, PilatesObesidadActivity.class));

                }else if (position==16) {
                    //clicked Ejercicio físico bases fisiológicas

                        openSection(new Intent(MenuObesidadActivity.this, EF_BasesFisiologicasActivity.class));

                }else if (position==17) {
                    //clicked Efectos del ejercicio físico en el obeso

                        openSection(new Intent(MenuObesidadActivity.this, EfectoEF_OBActivity.class));

                }else if (position==18) {
                    //clicked Ejercicios Recomendados

                        openSection(new Intent(MenuObesidadActivity.this, EjerciciosRecomendadosObActivity.class));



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
