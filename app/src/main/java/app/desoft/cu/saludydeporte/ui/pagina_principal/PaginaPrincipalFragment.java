package app.desoft.cu.saludydeporte.ui.pagina_principal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import app.desoft.cu.saludydeporte.databinding.FragmentPaginaPrincipalBinding;

public class PaginaPrincipalFragment extends Fragment {

    private FragmentPaginaPrincipalBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        PaginalPrincipaViewModel PaginaPrincipalViewModel =
                new ViewModelProvider(this).get(PaginalPrincipaViewModel.class);

        binding = FragmentPaginaPrincipalBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textPaginaPrincipal;
        PaginaPrincipalViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}