package app.desoft.cu.saludydeporte.ui.condicionantes;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentCondicionantesBinding;
import app.desoft.cu.saludydeporte.ui.condicionantes.CondicionantesViewModel;

public class CondicionantesFragment extends Fragment {

    private FragmentCondicionantesBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        CondicionantesViewModel CondicionantesViewModel =
                new ViewModelProvider(this).get(CondicionantesViewModel.class);

        binding = FragmentCondicionantesBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textcondicionantes;
        CondicionantesViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}