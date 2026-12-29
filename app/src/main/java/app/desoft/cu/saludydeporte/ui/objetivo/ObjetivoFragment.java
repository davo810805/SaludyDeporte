package app.desoft.cu.saludydeporte.ui.objetivo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentObjetivoBinding;
import app.desoft.cu.saludydeporte.databinding.FragmentObjetivoBinding;

public class ObjetivoFragment extends Fragment {

    private FragmentObjetivoBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        ObjetivoViewModel objetivoViewModel =
                new ViewModelProvider(this).get(ObjetivoViewModel.class);

        binding = FragmentObjetivoBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textObjetivo;
        objetivoViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}