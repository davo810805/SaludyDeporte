package app.desoft.cu.saludydeporte.ui.acercade;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentAcercaBinding;
import app.desoft.cu.saludydeporte.databinding.FragmentAutorBinding;
import app.desoft.cu.saludydeporte.ui.autor.AutorViewModel;

public class AcercaFragment extends Fragment {

    private FragmentAcercaBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        AcercaViewModel acercaViewModel =
                new ViewModelProvider(this).get(AcercaViewModel.class);

        binding = FragmentAcercaBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textAcercade;
        acercaViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}