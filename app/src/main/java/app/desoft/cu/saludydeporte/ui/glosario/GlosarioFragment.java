package app.desoft.cu.saludydeporte.ui.glosario;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentGlosarioBinding;
import app.desoft.cu.saludydeporte.databinding.FragmentObjetivoBinding;
import app.desoft.cu.saludydeporte.ui.objetivo.ObjetivoViewModel;

public class GlosarioFragment extends Fragment {

    private FragmentGlosarioBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        GlosarioViewModel glosarioViewModel =
                new ViewModelProvider(this).get(GlosarioViewModel.class);

        binding = FragmentGlosarioBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textGlosario;
        glosarioViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}