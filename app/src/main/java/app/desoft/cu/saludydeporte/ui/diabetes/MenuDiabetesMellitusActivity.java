package app.desoft.cu.saludydeporte.ui.diabetes;


import androidx.activity.EdgeToEdge;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;


import java.util.ArrayList;
import java.util.List;

import app.desoft.cu.saludydeporte.R;
import app.desoft.cu.saludydeporte.ui.common.InteractiveMenuAdapter;
import app.desoft.cu.saludydeporte.ui.common.BaseMenuActivity;

import app.desoft.cu.saludydeporte.ui.hipertension.AspectoHipertensionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.ClasificacionHipertencionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.ConceptoHipertensionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.ContenidoProgramaHipertensosActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.ControlHipertensosActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.EjerciciosRecomendadosHipertensionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.EntrenamientoFisicoHipertensionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.EstructuraProgramaActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.EtapaDesarrolloHipertensionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.EtapaFamiliarizacionHipertensionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.EtapaMantenimientoHipertensionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.FactoresHipertensionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.MenuHipertensionActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.ModificacionEstiloVidaActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.ObjetivoGeneralProgramaActivity;
import app.desoft.cu.saludydeporte.ui.hipertension.PautasHipertensionActivity;

public class MenuDiabetesMellitusActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_diabetes_mellitus);

        ListView listView = (ListView) findViewById(R.id.listview);

        List<String> list = new ArrayList<>();
        list.add("\nConcepto de diabetes mellitus\n");
        list.add("\nQue es diabetes tipo (I) o insulinodependientes\n");
        list.add("\nCaracterísticas diabetes tipo (I) o insulinodependientes\n");
        list.add("\nQue es diabetes tipo (II) no insulinodependientes \n");
        list.add("\nCaracterísticas diabetes tipo (II) no insulinodependientes\n");
        list.add("\nActividad física y su base fisiológica\n");
        list.add("\nBeneficios de la actividad física\n");
        list.add("\nObjetivos Generales\n");
        list.add("\nIndicaciones metodológicas para la práctica del ejercicio físico\n");
        list.add("\nEfecto agudo del ejercicio físico en el diabéticoo\n");
        list.add("\nEfecto del entrenamiento en el diabético\n");
        list.add("\nQue tener siempre en cuenta un diabético\n");
        list.add("\nEjercicios recomendados para un diabético\n\n");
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
                    //clicked Concepto de diabetes mellitus

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, ConceptoDiabetesMellitusActivity.class));

                }else if (position==1) {
                    //clicked Que es diabetes tipo (I) o insulinodependientes

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, DiabetesTipo1Activity.class));

                }else if (position==2) {
                    //clicked Características diabetes tipo (I) o insulinodependientes

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, CaracteristicasTipo1Activity.class));

                }else if (position==3) {
                    //clicked Que es diabetes tipo (II) insulinodependientes

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, DiabetesTipo2Activity.class));

                }else if (position==4) {
                    //clicked Características diabetes tipo (II) no insulinodependientes

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, CaracteristicasTipo2Activity.class));

                }else if (position==5) {
                    //clicked Actividad física y su base fisiológica

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, ActividadFisicaDiabeticoActivity.class));


                }else if (position==6) {
                    //clicked Beneficios de la actividad física

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, Beneficios_AF_DiabeticoActivity.class));

                }else if (position==7) {
                    //clicked Objetivos Generales del diabético

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, ObjetivosGeneralesDiabeticoActivity.class));

                }else if (position==8) {
                    //clicked Indicaciones metodológicas para la práctica del ejercicio físico

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, IndicacionesMDiabeticoActivity.class));

                }else if (position==9) {
                    //clicked Efecto agudo del ejercicio físico en el diabético

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, EfectoAgudoDiabeticoActivity.class));

                }else if (position==10) {
                    //clicked Efecto del entrenamiento en el diabético

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, EntrenamientoDiabeticoActivity.class));

                }else if (position==11) {
                    //clicked Que tener siempre en cuenta un diabético

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, TenerEncuentaDiabeticoActivity.class));

                }else if (position==12) {
                    //clicked Ejercicios Recomendados para un diabético

                    openSection(new Intent(MenuDiabetesMellitusActivity.this, EjerciciosRecomendadosDiabeticoActivity.class));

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
