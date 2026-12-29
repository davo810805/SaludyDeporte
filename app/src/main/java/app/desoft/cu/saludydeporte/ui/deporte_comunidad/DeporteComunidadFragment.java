package app.desoft.cu.saludydeporte.ui.deporte_comunidad;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentDeporteComunidadBinding;

public class DeporteComunidadFragment extends Fragment {

    private FragmentDeporteComunidadBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        DeporteComunidadViewModel DeporteComunidadViewModel =
                new ViewModelProvider(this).get(DeporteComunidadViewModel.class);

        binding = FragmentDeporteComunidadBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textdeportecomunidad;
        DeporteComunidadViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}