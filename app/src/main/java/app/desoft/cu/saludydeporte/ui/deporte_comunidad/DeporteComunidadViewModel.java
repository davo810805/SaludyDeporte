package app.desoft.cu.saludydeporte.ui.deporte_comunidad;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class DeporteComunidadViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public DeporteComunidadViewModel() {
        mText = new MutableLiveData<>();

    }

    public LiveData<String> getText() {
        return mText;
    }
}