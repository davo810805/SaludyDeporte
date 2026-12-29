package app.desoft.cu.saludydeporte.ui.pagina_principal;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PaginalPrincipaViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public PaginalPrincipaViewModel() {
        mText = new MutableLiveData<>();

    }

    public LiveData<String> getText() {
        return mText;
    }
}