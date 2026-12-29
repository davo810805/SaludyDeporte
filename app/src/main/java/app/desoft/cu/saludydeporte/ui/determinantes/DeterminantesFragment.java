package app.desoft.cu.saludydeporte.ui.determinantes;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentDeterminantesBinding;

public class DeterminantesFragment extends Fragment {

    private FragmentDeterminantesBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        DeterminantesViewModel viewModel =
                new ViewModelProvider(this).get(DeterminantesViewModel.class);

        binding = FragmentDeterminantesBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textdeterminantes;
        viewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
