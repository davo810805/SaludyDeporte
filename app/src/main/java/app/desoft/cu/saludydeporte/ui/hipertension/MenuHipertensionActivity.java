package app.desoft.cu.saludydeporte.ui.hipertension;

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
import app.desoft.cu.saludydeporte.ui.obesidad.AspectosCotrolarObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.AspectosTratamientoObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.Caracteristica01Activity;
import app.desoft.cu.saludydeporte.ui.obesidad.Caracteristica02Activity;
import app.desoft.cu.saludydeporte.ui.obesidad.Caracteristica03Activity;
import app.desoft.cu.saludydeporte.ui.obesidad.ClasificacionObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.ConceptoObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.ContenidoProgramaObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.CuadroClinicoObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.EF_BasesFisiologicasActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.EfectoEF_OBActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.EjerciciosRecomendadosObActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.EtapasProgramaObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.GradoSobrepesoObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.IndicacionesMetodologicasObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.IndiceCinturaObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.MenuObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.ObjetivosGeneralesObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.PilatesObesidadActivity;
import app.desoft.cu.saludydeporte.ui.obesidad.TiposObesidadActivity;

public class MenuHipertensionActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_hipertension);

        ListView listView = (ListView) findViewById(R.id.listview);

        List<String> list = new ArrayList<>();
        list.add("\nConcepto de hipertensión arterial\n");
        list.add("\nClasificación de la HTA\n");
        list.add("\nAspecto a tener en cuenta\n");
        list.add("\nPautas del tratamiento de la HTA\n");
        list.add("\nFactores de riesgo de la HTA\n");
        list.add("\nControl para los hipertensos\n");
        list.add("\nEstructura del programa\n");
        list.add("\nEtapa de familiarización\n");
        list.add("\nEtapa de desarrollo\n");
        list.add("\nEtapa de mantenimiento\n");
        list.add("\nObjetivo general del programa\n");
        list.add("\nModificación del estilo de vida\n");
        list.add("\nImportancia del entrenamiento fisico sistemático\n");
        list.add("\nContenido del Programa\n");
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
                    //clicked Concepto de hipertensión arterial

                    openSection(new Intent(MenuHipertensionActivity.this, ConceptoHipertensionActivity.class));

                }else if (position==1) {
                    //clicked Clasificación de la hipertension

                    openSection(new Intent(MenuHipertensionActivity.this, ClasificacionHipertencionActivity.class));

                }else if (position==2) {
                    //clicked Aspecto hipertension

                    openSection(new Intent(MenuHipertensionActivity.this, AspectoHipertensionActivity.class));

                }else if (position==3) {
                    //clicked Pautas del tratamiento de la HTA

                    openSection(new Intent(MenuHipertensionActivity.this, PautasHipertensionActivity.class));

                }else if (position==4) {
                    //clicked Factores de riesgo de la HTA

                    openSection(new Intent(MenuHipertensionActivity.this, FactoresHipertensionActivity.class));

                }else if (position==5) {
                    //clicked Control para los hipertensos

                    openSection(new Intent(MenuHipertensionActivity.this, ControlHipertensosActivity.class));


                }else if (position==6) {
                    //clicked Estructura del programa

                    openSection(new Intent(MenuHipertensionActivity.this, EstructuraProgramaActivity.class));

                }else if (position==7) {
                    //clicked Etapa de familiarización

                    openSection(new Intent(MenuHipertensionActivity.this, EtapaFamiliarizacionHipertensionActivity.class));

                }else if (position==8) {
                    //clicked Etapa de desarrollo

                    openSection(new Intent(MenuHipertensionActivity.this, EtapaDesarrolloHipertensionActivity.class));

                }else if (position==9) {
                    //clicked Etapa de mantenimiento

                    openSection(new Intent(MenuHipertensionActivity.this, EtapaMantenimientoHipertensionActivity.class));

                }else if (position==10) {
                    //clicked Objetivo General del Programa

                    openSection(new Intent(MenuHipertensionActivity.this, ObjetivoGeneralProgramaActivity.class));

                }else if (position==11) {
                    //clicked Modificación del estilo de vida

                    openSection(new Intent(MenuHipertensionActivity.this, ModificacionEstiloVidaActivity.class));

                }else if (position==12) {
                    //clicked Importancia del entrenamiento físico sistemático

                    openSection(new Intent(MenuHipertensionActivity.this, EntrenamientoFisicoHipertensionActivity.class));

                }else if (position==13) {
                    //clicked Contenido del Programa para hipertensos

                    openSection(new Intent(MenuHipertensionActivity.this, ContenidoProgramaHipertensosActivity.class));

                }else if (position==14) {
                    //clicked Ejercicios Recomendados

                    openSection(new Intent(MenuHipertensionActivity.this, EjerciciosRecomendadosHipertensionActivity.class));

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
