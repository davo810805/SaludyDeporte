package app.desoft.cu.saludydeporte.ui.condicionantes;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CondicionantesViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public CondicionantesViewModel() {
        mText = new MutableLiveData<>();

    }

    public LiveData<String> getText() {
        return mText;
    }
}