package app.desoft.cu.saludydeporte.ui.actividad_salud;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import app.desoft.cu.saludydeporte.R;

public class MenuActividadSaludActivity extends AppCompatActivity {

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


            ArrayAdapter arrayAdapter = new ArrayAdapter(getApplicationContext(),android.R.layout.simple_list_item_1,list);
            listView.setAdapter(arrayAdapter);

            listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    if (position==0) {
                        //clicked Que es la actividad física

                        startActivity(new Intent(MenuActividadSaludActivity.this, QueEsActFisActivity.class));

                    }else if (position==1) {
                        //clicked Beneficios de la actividad física

                        startActivity(new Intent(MenuActividadSaludActivity.this, BeneficiosActividadFisica02Activity.class));

                    }else if (position==2) {
                        //clicked Beneficios de la actividad física en asma bronquial

                        startActivity(new Intent(MenuActividadSaludActivity.this, BeneficiosAFAsmaBronquialActivity.class));

                    }else if (position==3) {
                        //clicked Beneficios de la actividad física en la hipertensión arterial

                        startActivity(new Intent(MenuActividadSaludActivity.this, BeneficiosHiertensionArterialActivity.class));

                    }else if (position==4) {
                        //clicked Beneficios de la actividad física en la obesidad

                        startActivity(new Intent(MenuActividadSaludActivity.this, BeneficiosAFObesidadActivity.class));

                    }else if (position==5) {
                        //clicked Beneficios de la actividad física en la diabetes mellitus

                        startActivity(new Intent(MenuActividadSaludActivity.this, BeneficiosAFDiabetesActivity.class));


                    }else if (position==6) {
                        //clicked Beneficios de la actividad física en la prevención de enfermedades endocrinas

                        startActivity(new Intent(MenuActividadSaludActivity.this, BeneficiosEnfermedadesEndocrinasActivity.class));

                    }else if (position==7) {
                        //clicked Beneficios de la actividad física en enfermedades infecciosas

                        startActivity(new Intent(MenuActividadSaludActivity.this, BeneficiosActividadFIsicaPrevencionActivity.class));

                    }else if (position==8) {
                        //clicked Beneficios preventivos en enfermedades neurológicas

                        startActivity(new Intent(MenuActividadSaludActivity.this, BeneficiosPreventivosActivity.class));

                    }else if (position==9) {
                        //clicked Beneficios de la actividad física preventivos en Ginecoobstetricia

                        startActivity(new Intent(MenuActividadSaludActivity.this, BeneficiosActividadFisicaActivity.class));


                    }else {
                    }
                }

        });
    }
}