package app.desoft.cu.saludydeporte.ui.actividad_salud;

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

public class MenuActividadSaludActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_actividad_salud);

            ListView listView = (ListView) findViewById(R.id.listview);

            List<String> list = new ArrayList<>();
            list.add("\nQue es la actividad física\n");
            list.add("\nBeneficios de la actividad física\n");
            list.add("\nBeneficios de la actividad física en asma bronquial\n");
            list.add("\nBeneficios de la actividad física en la hipertensión arterial\n");
            list.add("\nBeneficios de la actividad física en la obesidad\n");
            list.add("\nBeneficios de la actividad diabetes mellitus\n");
            list.add("\nBeneficios de la actividad física en la prevención de enfermedades endocrinas\n");
            list.add("\nBeneficios de la actividad física en enfermedades infecciosas\n");
            list.add("\nBeneficios preventivos en enfermedades neurológicas\n");
            list.add("\nBeneficios de la actividad física preventivos en Ginecoobstetricia\n");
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
                        //clicked Que es la actividad física

                        openSection(new Intent(MenuActividadSaludActivity.this, QueEsActFisActivity.class));

                    }else if (position==1) {
                        //clicked Beneficios de la actividad física

                        openSection(new Intent(MenuActividadSaludActivity.this, BeneficiosActividadFisica02Activity.class));

                    }else if (position==2) {
                        //clicked Beneficios de la actividad física en asma bronquial

                        openSection(new Intent(MenuActividadSaludActivity.this, BeneficiosAFAsmaBronquialActivity.class));

                    }else if (position==3) {
                        //clicked Beneficios de la actividad física en la hipertensión arterial

                        openSection(new Intent(MenuActividadSaludActivity.this, BeneficiosHiertensionArterialActivity.class));

                    }else if (position==4) {
                        //clicked Beneficios de la actividad física en la obesidad

                        openSection(new Intent(MenuActividadSaludActivity.this, BeneficiosAFObesidadActivity.class));

                    }else if (position==5) {
                        //clicked Beneficios de la actividad física en la diabetes mellitus

                        openSection(new Intent(MenuActividadSaludActivity.this, BeneficiosAFDiabetesActivity.class));


                    }else if (position==6) {
                        //clicked Beneficios de la actividad física en la prevención de enfermedades endocrinas

                        openSection(new Intent(MenuActividadSaludActivity.this, BeneficiosEnfermedadesEndocrinasActivity.class));

                    }else if (position==7) {
                        //clicked Beneficios de la actividad física en enfermedades infecciosas

                        openSection(new Intent(MenuActividadSaludActivity.this, BeneficiosActividadFIsicaPrevencionActivity.class));

                    }else if (position==8) {
                        //clicked Beneficios preventivos en enfermedades neurológicas

                        openSection(new Intent(MenuActividadSaludActivity.this, BeneficiosPreventivosActivity.class));

                    }else if (position==9) {
                        //clicked Beneficios de la actividad física preventivos en Ginecoobstetricia

                        openSection(new Intent(MenuActividadSaludActivity.this, BeneficiosActividadFisicaActivity.class));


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
