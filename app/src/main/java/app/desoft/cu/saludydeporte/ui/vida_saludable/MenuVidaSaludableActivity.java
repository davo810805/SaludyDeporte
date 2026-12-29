package app.desoft.cu.saludydeporte.ui.vida_saludable;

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

public class MenuVidaSaludableActivity extends BaseMenuActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_vida_saludable);

        ListView listView = (ListView) findViewById(R.id.listview);

        List<String> list = new ArrayList<>();
        list.add("\nDescanso y sueño\n");
        list.add("\nControl del estrés\n");
        list.add("\nEvitar el tabaquismo\n");
        list.add("\nEvitar el sedentarismo\n");
        list.add("\nActividad física sistemática\n");
        list.add("\nAutocuidado y responsabilidad individual\n\n");
        list.add("\nMensaje educativo para los usuarios\n\n");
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
                    //clicked Descanso y sueño

                     openSection(new Intent(MenuVidaSaludableActivity.this, DescansoActivity.class));

                }else if (position==1) {
                    //clicked Control del estrés

                    openSection(new Intent(MenuVidaSaludableActivity.this, ControlEstresActivity.class));

                }else if (position==2) {
                    //clicked Evitar el tabaquismo

                    openSection(new Intent(MenuVidaSaludableActivity.this, EvitarTabaquismoActivity.class));

                }else if (position==3) {
                    //clicked Evitar el sedentarismo

                    openSection(new Intent(MenuVidaSaludableActivity.this, EvitarSedentarismoActivity.class));

                }else if (position==4) {
                    //clicked Actividad física sistemática

                    openSection(new Intent(MenuVidaSaludableActivity.this, ActividadFisicaSistematicaActivity.class));

                }else if (position==5) {
                    //clicked Autocuidado y responsabilidad individual

                    openSection(new Intent(MenuVidaSaludableActivity.this, AutocuidadoResponsabilidadActivity.class));

                }else if (position==6) {
                    //clicked Autocuidado y responsabilidad individual

                    openSection(new Intent(MenuVidaSaludableActivity.this, MensajeVidaSaludableActivity.class));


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
