package app.desoft.cu.saludydeporte.ui.pagina_principal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.navigation.NavOptions;

import app.desoft.cu.saludydeporte.R;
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

        NavOptions cardTransition = new NavOptions.Builder()
                .setEnterAnim(android.R.anim.fade_in)
                .setExitAnim(android.R.anim.fade_out)
                .setPopEnterAnim(android.R.anim.fade_in)
                .setPopExitAnim(android.R.anim.fade_out)
                .build();

        binding.cardActividadSalud.setOnClickListener(v ->
                Navigation.findNavController(root).navigate(R.id.nav_actividadsalud, null, cardTransition));
        binding.cardDeporteSalud.setOnClickListener(v ->
                Navigation.findNavController(root).navigate(R.id.nav_deportesalud, null, cardTransition));
        binding.cardDeporteComunidad.setOnClickListener(v ->
                Navigation.findNavController(root).navigate(R.id.nav_deportecomunidad, null, cardTransition));
        binding.cardObjetivo.setOnClickListener(v ->
                Navigation.findNavController(root).navigate(R.id.nav_objetivo, null, cardTransition));

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}