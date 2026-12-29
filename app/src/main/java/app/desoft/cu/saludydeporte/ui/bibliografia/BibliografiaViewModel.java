package app.desoft.cu.saludydeporte.ui.bibliografia;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class BibliografiaViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public BibliografiaViewModel() {
        mText = new MutableLiveData<>();
        
    }

    public LiveData<String> getText() {
        return mText;
    }
}