package app.desoft.cu.saludydeporte;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NavUtils;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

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
                        boolean alreadyWrapped = callback != null
                                && Proxy.isProxyClass(callback.getClass())
                                && Proxy.getInvocationHandler(callback) instanceof UpNavigationHandler;
                        if (callback != null && !alreadyWrapped) {
                            Window.Callback wrapped = (Window.Callback) Proxy.newProxyInstance(
                                    activity.getClassLoader(),
                                    new Class<?>[]{Window.Callback.class},
                                    new UpNavigationHandler(callback, activity));
                            window.setCallback(wrapped);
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
     * Intercepta únicamente el botón Home/Up y delega el resto de eventos
     * exactamente en el callback original de la ventana.
     */
    private static final class UpNavigationHandler implements InvocationHandler {
        private final Window.Callback delegate;
        private final Activity activity;

        UpNavigationHandler(Window.Callback delegate, Activity activity) {
            this.delegate = delegate;
            this.activity = activity;
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            if ("onMenuItemSelected".equals(method.getName())
                    && args != null
                    && args.length == 2
                    && args[1] instanceof MenuItem) {
                MenuItem item = (MenuItem) args[1];
                if (item.getItemId() == android.R.id.home
                        && NavUtils.getParentActivityIntent(activity) != null) {
                    NavUtils.navigateUpFromSameTask(activity);
                    return true;
                }
            }

            try {
                return method.invoke(delegate, args);
            } catch (InvocationTargetException exception) {
                throw exception.getCause();
            }
        }
    }
}
