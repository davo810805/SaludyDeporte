package app.desoft.cu.saludydeporte.ui.desencadenantes;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class DesencadenantesViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public DesencadenantesViewModel() {
        mText = new MutableLiveData<>();

    }

    public LiveData<String> getText() {
        return mText;
    }
}