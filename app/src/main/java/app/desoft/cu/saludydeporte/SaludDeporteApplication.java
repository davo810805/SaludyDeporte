package app.desoft.cu.saludydeporte;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;

import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NavUtils;

/**
 * Habilita y conecta la navegación hacia la actividad padre en las pantallas
 * que utilizan la barra de acciones de AppCompat.
 */
public class SaludDeporteApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                if (activity instanceof AppCompatActivity) {
                    ActionBar actionBar =
                            ((AppCompatActivity) activity).getSupportActionBar();
                    if (actionBar != null
                            && NavUtils.getParentActivityIntent(activity) != null) {
                        actionBar.setDisplayHomeAsUpEnabled(true);
                        actionBar.setHomeButtonEnabled(true);

                        Window window = activity.getWindow();
                        Window.Callback callback = window.getCallback();
                        if (callback != null && !(callback instanceof UpNavigationCallback)) {
                            window.setCallback(new UpNavigationCallback(callback, activity));
                        }
                    }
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

    /**
     * Conecta el botón de navegación de la barra de acciones con el padre
     * declarado en el Manifest, sin exigir que cada pantalla repita el código.
     */
    private static final class UpNavigationCallback extends WindowCallbackWrapper {
        private final Activity activity;

        UpNavigationCallback(Window.Callback wrapped, Activity activity) {
            super(wrapped);
            this.activity = activity;
        }

        @Override
        public boolean onMenuItemSelected(int featureId, MenuItem item) {
            if (item != null && item.getItemId() == android.R.id.home) {
                if (NavUtils.getParentActivityIntent(activity) != null) {
                    NavUtils.navigateUpFromSameTask(activity);
                    return true;
                }
            }
            return super.onMenuItemSelected(featureId, item);
        }
    }
}
