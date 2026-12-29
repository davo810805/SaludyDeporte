package app.desoft.cu.saludydeporte.ui.actividad_fisica;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ActividadFisicaViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public ActividadFisicaViewModel() {
        mText = new MutableLiveData<>();

    }

    public LiveData<String> getText() {
        return mText;
    }
}