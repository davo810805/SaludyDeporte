package app.desoft.cu.saludydeporte.ui.nutricion;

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

public class MenuNutricionActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_nutricion);

        ListView listView = (ListView) findViewById(R.id.listview);

        List<String> list = new ArrayList<>();
        list.add("\nAlimentación equilibrada\n");
        list.add("\nConsumo de frutas y vegetales\n");
        list.add("\nHidratación\n");
        list.add("\nReducción del consumo de sal\n");
        list.add("\nControl del consumo de azúcares\n");
        list.add("\nAlimentación y prevención de las ENT\n\n");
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
                    //clicked Alimentación equilibrada

                    openSection(new Intent(MenuNutricionActivity.this, AlimentacionEquilibradaActivity.class));

                }else if (position==1) {
                    //clicked Consumo de frutas y vegetales

                    openSection(new Intent(MenuNutricionActivity.this, ConsumoDeAlimentosActivity.class));

                }else if (position==2) {
                    //clicked Hidratación

                    openSection(new Intent(MenuNutricionActivity.this, HidratacionActivity.class));

                }else if (position==3) {
                    //clicked Reducción del consumo de sal

                    openSection(new Intent(MenuNutricionActivity.this, ReduccionConsumoSalActivity.class));

                }else if (position==4) {
                    //clicked Control del consumo de azúcares

                    openSection(new Intent(MenuNutricionActivity.this, ConsumoDeAzucaresActivity.class));

                }else if (position==5) {
                    //clicked Alimentación y prevención de las ENT

                    openSection(new Intent(MenuNutricionActivity.this, AlimentacionPrevencionActivity.class));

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
