package app.desoft.cu.saludydeporte;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NavUtils;

/**
 * Activa la navegación Up en las pantallas que declaran una actividad padre.
 * AppCompatActivity procesa android.R.id.home mediante su implementación
 * estándar de onSupportNavigateUp(), respetando el comportamiento de cada pantalla.
 */
public class SaludDeporteApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                if (!(activity instanceof AppCompatActivity)
                        || NavUtils.getParentActivityIntent(activity) == null) {
                    return;
                }

                ActionBar actionBar =
                        ((AppCompatActivity) activity).getSupportActionBar();
                if (actionBar != null) {
                    actionBar.setDisplayHomeAsUpEnabled(true);
                    actionBar.setHomeButtonEnabled(true);
                }
            }

            @Override public void onActivityStarted(Activity activity) { }
            @Override public void onActivityResumed(Activity activity) { }
            @Override public void onActivityPaused(Activity activity) { }
            @Override public void onActivityStopped(Activity activity) { }
            @Override public void onActivitySaveInstanceState(Activity activity, Bundle outState) { }
            @Override public void onActivityDestroyed(Activity activity) { }
        });
    }
}
