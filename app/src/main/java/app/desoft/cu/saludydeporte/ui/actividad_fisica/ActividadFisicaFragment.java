package app.desoft.cu.saludydeporte.ui.actividad_fisica;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentActividadFisicaBinding;
import app.desoft.cu.saludydeporte.databinding.FragmentDeporteComunidadBinding;
import app.desoft.cu.saludydeporte.ui.deporte_comunidad.DeporteComunidadViewModel;

public class ActividadFisicaFragment extends Fragment {

    private FragmentActividadFisicaBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        ActividadFisicaViewModel ActividadFisicaViewModel =
                new ViewModelProvider(this).get(ActividadFisicaViewModel.class);

        binding = FragmentActividadFisicaBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textactividadfisica;
        ActividadFisicaViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}