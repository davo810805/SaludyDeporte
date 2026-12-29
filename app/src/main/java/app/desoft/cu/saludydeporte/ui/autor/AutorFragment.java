package app.desoft.cu.saludydeporte.ui.autor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentAutorBinding;
import app.desoft.cu.saludydeporte.databinding.FragmentObjetivoBinding;
import app.desoft.cu.saludydeporte.ui.objetivo.ObjetivoViewModel;

public class AutorFragment extends Fragment {

    private FragmentAutorBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        AutorViewModel autorViewModel =
                new ViewModelProvider(this).get(AutorViewModel.class);

        binding = FragmentAutorBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textAutor;
        autorViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}