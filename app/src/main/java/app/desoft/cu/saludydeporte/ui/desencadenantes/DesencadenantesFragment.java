package app.desoft.cu.saludydeporte.ui.desencadenantes;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentDesencadenantesBinding;
import app.desoft.cu.saludydeporte.ui.desencadenantes.DesencadenantesViewModel;

public class DesencadenantesFragment extends Fragment {

    private FragmentDesencadenantesBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        DesencadenantesViewModel DesencadenantesViewModel =
                new ViewModelProvider(this).get(DesencadenantesViewModel.class);

        binding = FragmentDesencadenantesBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textdesencadenantes;
        DesencadenantesViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}