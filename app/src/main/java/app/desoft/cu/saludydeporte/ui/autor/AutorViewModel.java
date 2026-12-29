package app.desoft.cu.saludydeporte.ui.autor;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class AutorViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public AutorViewModel() {
        mText = new MutableLiveData<>();
        
    }

    public LiveData<String> getText() {
        return mText;
    }
}