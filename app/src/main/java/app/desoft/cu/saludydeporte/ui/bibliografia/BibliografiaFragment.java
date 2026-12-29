package app.desoft.cu.saludydeporte.ui.bibliografia;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentBibliografiaBinding;
import app.desoft.cu.saludydeporte.databinding.FragmentGlosarioBinding;
import app.desoft.cu.saludydeporte.ui.glosario.GlosarioViewModel;

public class BibliografiaFragment extends Fragment {

    private FragmentBibliografiaBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        BibliografiaViewModel bibliografiaViewModel =
                new ViewModelProvider(this).get(BibliografiaViewModel.class);

        binding = FragmentBibliografiaBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textBibliografia;
        bibliografiaViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}