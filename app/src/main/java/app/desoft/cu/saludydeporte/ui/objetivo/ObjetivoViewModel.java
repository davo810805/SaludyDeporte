package app.desoft.cu.saludydeporte.ui.objetivo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ObjetivoViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public ObjetivoViewModel() {
        mText = new MutableLiveData<>();
        
    }

    public LiveData<String> getText() {
        return mText;
    }
}