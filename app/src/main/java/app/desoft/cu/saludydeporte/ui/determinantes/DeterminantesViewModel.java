package app.desoft.cu.saludydeporte.ui.determinantes;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class DeterminantesViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public DeterminantesViewModel() {
        mText = new MutableLiveData<>();
    }

    public LiveData<String> getText() {
        return mText;
    }
}
