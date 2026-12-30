package app.desoft.cu.saludydeporte;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.Menu;


import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.navigation.NavigationView;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import app.desoft.cu.saludydeporte.databinding.ActivityMainBinding;
import app.desoft.cu.saludydeporte.databinding.FragmentAutorBinding;
import app.desoft.cu.saludydeporte.ui.ayuda.AyudaFragment;
import app.desoft.cu.saludydeporte.ui.miselaneas.AcercadeActivity;
import app.desoft.cu.saludydeporte.ui.miselaneas.AyudaActivity;
import app.desoft.cu.saludydeporte.ui.miselaneas.InfoAutorActivity;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar);
      //  binding.appBarMain.fab.setOnClickListener(new View.OnClickListener() {
       //     @Override
       //     public void onClick(View view) {
           //     Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
              //          .setAction("Action", null)
              //          .setAnchorView(R.id.fab).show();
       //     }
     //   });
        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;
        navigationView.setItemIconTintList(null);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_pagina_principal, R.id.nav_objetivo, R.id.nav_deportesalud, R.id.nav_deportecomunidad,R.id.nav_actividadsalud,R.id.nav_Determinantes_salud,R.id.nav_Desencadenates_Salud,R.id.nav_Condicionantes_Salud,R.id.nav_info,R.id.nav_acercade,R.id.nav_ayuda,R.id.nav_glosario,R.id.nav_bibligrafia,R.id.nav_tareavida)
                .setOpenableLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        navigationView.setNavigationItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_plan_ejercicio) {
                startActivity(new Intent(MainActivity.this,
                        app.desoft.cu.saludydeporte.ui.plan.PlanEjercicioActivity.class));
                drawer.closeDrawers();
                return true;
            }
            if (item.getItemId() == R.id.nav_entrenador_personal) {
                startActivity(new Intent(MainActivity.this,
                        app.desoft.cu.saludydeporte.ui.entrenador.EntrenadorPersonalActivity.class));
                drawer.closeDrawers();
                return true;
            }
            if (item.getItemId() == R.id.nav_acercade) {
                startActivity(new Intent(MainActivity.this, AcercadeActivity.class));
                drawer.closeDrawers();
                return true;
            }
            if (item.getItemId() == R.id.nav_ayuda) {
                startActivity(new Intent(MainActivity.this, AyudaActivity.class));
                drawer.closeDrawers();
                return true;
            }
            boolean handled = NavigationUI.onNavDestinationSelected(item, navController);
            if (handled) {
                drawer.closeDrawers();
            }
            return handled;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_ayuda) {
            Intent ayuda = new Intent(MainActivity.this, AyudaActivity.class);
            startActivity(ayuda);
            return true;
        }
        if (id == R.id.action_acerca) {
            Intent acercade = new Intent(MainActivity.this, AcercadeActivity.class);
            startActivity(acercade);
            return true;
        }
        if (id == R.id.action_info) {
           Intent autor = new Intent(MainActivity.this, InfoAutorActivity.class);
            startActivity(autor);
            return true;
       }
        if (id == R.id.action_salir){
            new AlertDialog.Builder(this)
                    .setTitle("Confirmar salida")
                    .setMessage("¿De verdad quieres salir de la aplicación?")
                    .setPositiveButton("Sí, salir", (dialog, which) -> finish())
                    .setNegativeButton("No, continuar", (dialog, which) -> dialog.dismiss())
                    .setCancelable(true)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();


    }
}