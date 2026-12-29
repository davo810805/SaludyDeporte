package app.desoft.cu.saludydeporte.ui.deporte_salud;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class DeporteSaludViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public DeporteSaludViewModel() {
        mText = new MutableLiveData<>();

    }

    public LiveData<String> getText() {
        return mText;
    }
}