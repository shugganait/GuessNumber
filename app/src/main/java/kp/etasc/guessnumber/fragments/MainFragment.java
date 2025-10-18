package kp.etasc.guessnumber.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import kp.etasc.guessnumber.R;
import kp.etasc.guessnumber.databinding.FragmentMainBinding;

public class MainFragment extends Fragment {

    private FragmentMainBinding binding;
    public static final String KEY_FOR_LEVEL = "level_pos";
    private NavController navController;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentMainBinding.inflate(getLayoutInflater());
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        navController = Navigation.findNavController(requireActivity(), R.id.nav_host_fragment);
        binding.btnEasy.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putInt(KEY_FOR_LEVEL, 0);
            navController.navigate(R.id.gameFragment, bundle);
        });
        binding.btnMedium.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putInt(KEY_FOR_LEVEL, 1);
            navController.navigate(R.id.gameFragment, bundle);
        });
        binding.btnHard.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putInt(KEY_FOR_LEVEL, 2);
            navController.navigate(R.id.gameFragment, bundle);
        });
    }
}