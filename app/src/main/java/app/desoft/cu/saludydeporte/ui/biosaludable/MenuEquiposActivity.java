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
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoAscensorActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoBicicletaActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoCaballoActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoCaminadoraActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoColumpioActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoDiscosActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoElipticaActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoEmpujeActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoMasajeActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoParalelasActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoRemoActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoSkyActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoSurfActivity;
import app.desoft.cu.saludydeporte.ui.biosaludable.equipos.EquipoTimonActivity;

public class MenuEquiposActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_equipos);

        ListView listView = (ListView) findViewById(R.id.listview);

        List<String> list = new ArrayList<>();
        list.add("\nEquipo el ascensor\n");
        list.add("\nEquipo rueda de hombro o timón\n");
        list.add("\nEquipo discos giratorios\n");
        list.add("\nEquipo el caballo\n");
        list.add("\nEquipo bicicleta\n");
        list.add("\nEquipo el columpio\n");
        list.add("\nEquipo el surf\n");
        list.add("\nEquipo ski o cintura\n");
        list.add("\nEquipo andador o caminadora\n");
        list.add("\nEquipo elíptica\n");
        list.add("\nEquipo pararelas\n");
        list.add("\nEquipo maquina de masajes\n");
        list.add("\nEquipo silla de empuje horizontal\n");
        list.add("\nEquipo de remo\n\n");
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
                    //clicked Equipo ascensores

                        openSection(new Intent(MenuEquiposActivity.this, EquipoAscensorActivity.class));

                }else if (position==1) {
                    //clicked Equipo rueda de hombro o timón

                        openSection(new Intent(MenuEquiposActivity.this, EquipoTimonActivity.class));

                }else if (position==2) {
                    //clicked Equipo discos giratorios

                        openSection(new Intent(MenuEquiposActivity.this, EquipoDiscosActivity.class));

                }else if (position==3) {
                    //clicked Equipo el caballo

                         openSection(new Intent(MenuEquiposActivity.this, EquipoCaballoActivity.class));

                }else if (position==4) {
                    //clicked Equipo bicicleta

                        openSection(new Intent(MenuEquiposActivity.this, EquipoBicicletaActivity.class));

                }else if (position==5) {
                    //clicked Equipo el columpio

                        openSection(new Intent(MenuEquiposActivity.this, EquipoColumpioActivity.class));


                }else if (position==6) {
                    //clicked Equipo el surf

                        openSection(new Intent(MenuEquiposActivity.this, EquipoSurfActivity.class));

                }else if (position==7) {
                    //clicked Equipo ski o cintura

                        openSection(new Intent(MenuEquiposActivity.this, EquipoSkyActivity.class));

                }else if (position==8) {
                    //clicked Equipo andador o caminadora

                        openSection(new Intent(MenuEquiposActivity.this, EquipoCaminadoraActivity.class));

                }else if (position==9) {
                    //clicked Equipo elíptica

                        openSection(new Intent(MenuEquiposActivity.this, EquipoElipticaActivity.class));

                }else if (position==10) {
                    //clicked Equipo pararelas

                        openSection(new Intent(MenuEquiposActivity.this, EquipoParalelasActivity.class));

                }else if (position==11) {
                    //clicked Equipo maquina de masajes

                        openSection(new Intent(MenuEquiposActivity.this, EquipoMasajeActivity.class));

                }else if (position==12) {
                    //clicked Equipo silla de empuje horizontal

                    openSection(new Intent(MenuEquiposActivity.this, EquipoEmpujeActivity.class));

                }else if (position==13) {
                    //clicked Equipo maquina de masajes

                    openSection(new Intent(MenuEquiposActivity.this, EquipoRemoActivity.class));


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
