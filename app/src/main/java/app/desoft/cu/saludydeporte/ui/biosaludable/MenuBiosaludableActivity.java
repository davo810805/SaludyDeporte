package app.desoft.cu.saludydeporte.ui.biosaludable;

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
import app.desoft.cu.saludydeporte.ui.asma.AgentesFactoresAsmaActivity;
import app.desoft.cu.saludydeporte.ui.asma.ComienzoEnfermedadActivity;
import app.desoft.cu.saludydeporte.ui.asma.ConceptoAsmaActivity;
import app.desoft.cu.saludydeporte.ui.asma.EjercicioRiesgoAsmaActivity;
import app.desoft.cu.saludydeporte.ui.asma.EjerciciosRecomendadoAsmaActivity;
import app.desoft.cu.saludydeporte.ui.asma.EtapasProgramaAsmaActivity;
import app.desoft.cu.saludydeporte.ui.asma.EvolucionClinicaAsmaActivity;
import app.desoft.cu.saludydeporte.ui.asma.MenuAsmaBronquialActivity;
import app.desoft.cu.saludydeporte.ui.asma.ObjetivoContenidoAsmaActivity;
import app.desoft.cu.saludydeporte.ui.asma.ObjetivoGeneralAsmaActivity;
import app.desoft.cu.saludydeporte.ui.asma.OrientacionesMetodologicasAsmaActivity;
import app.desoft.cu.saludydeporte.ui.asma.TratamientoAsmaticoActivity;

public class MenuBiosaludableActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_biosaludable);

        ListView listView = (ListView) findViewById(R.id.listview);

        List<String> list = new ArrayList<>();
        list.add("\nQue son los parques biosaludables\n");
        list.add("\nSurgimiento de los biosaludables en Cuba\n");
        list.add("\nBeneficios integrales de los biosaludables\n");
        list.add("\nVentajas del biosaludable\n");
        list.add("\nAlgunos aparatos en parques biosaludables\n");
        list.add("\nQue se conoce como ejercicio biosaludables\n");
        list.add("\nBeneficios del ejercicio biosaludables\n");
        list.add("\nTipos de equipos para el ejercicios biosaludables\n");
        list.add("\nRutinas de ejercicios biosaludables para obesos\n");
        list.add("\nRutinas de ejercicios biosaludables para hipertensos\n");
        list.add("\nRutinas de ejercicios biosaludables para diabeticos\n");
        list.add("\nRutinas de ejercicios biosaludables para asmaticos\n\n");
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
                    //clicked Que son los parques biosaludables

                    openSection(new Intent(MenuBiosaludableActivity.this, ParqueBiosaludableActivity.class));

                }else if (position==1) {
                    //clicked Surgimiento de los biosaludables en Cuba

                    openSection(new Intent(MenuBiosaludableActivity.this, SurgimientoBiosaludablesActivity.class));

                }else if (position==2) {
                    //clicked Beneficios integrales de los biosaludables

                    openSection(new Intent(MenuBiosaludableActivity.this, BeneficioaIntegralesBiosaludablesActivity.class));

                }else if (position==3) {
                    //clicked Ventajas del biosaludable

                    openSection(new Intent(MenuBiosaludableActivity.this, VentajasBiosaludableActivity.class));

                }else if (position==4) {
                    //clicked Algunos aparatos en parques biosaludables

                    openSection(new Intent(MenuBiosaludableActivity.this, AparatosBiosaludablesActivity.class));

                }else if (position==5) {
                    //clicked Que se conoce como ejercicio biosaludables

                    openSection(new Intent(MenuBiosaludableActivity.this, QueSeConoceActivity.class));


                }else if (position==6) {
                    //clicked Beneficios del ejercicio biosaludables

                    openSection(new Intent(MenuBiosaludableActivity.this, BeneficiosEjercicioActivity.class));

                }else if (position==7) {
                    //clicked Tipos de ejercicios biosaludables

                    openSection(new Intent(MenuBiosaludableActivity.this, MenuEquiposActivity.class));

                }else if (position==8) {
                    //clicked Ejercicios biosaludables para obesidad

                    openSection(new Intent(MenuBiosaludableActivity.this, RutinaObesidadActivity.class));

                }else if (position==9) {
                    //clicked Ejercicios biosaludables para hipertensos

                        openSection(new Intent(MenuBiosaludableActivity.this, RutinaHipertensosActivity.class));

                }else if (position==10) {
                    //clicked Ejercicios biosaludables para diabetes

                        openSection(new Intent(MenuBiosaludableActivity.this, RutinaDiabeticosActivity.class));

                }else if (position==11) {
                    //clicked Ejercicios biosaludables para asma

                        openSection(new Intent(MenuBiosaludableActivity.this, RutinaAsmaActivity.class));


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
