package kp.etasc.guessnumber.fragments;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.google.android.material.textfield.TextInputLayout;

import java.util.Random;

import kp.etasc.guessnumber.R;
import kp.etasc.guessnumber.databinding.FragmentGameBinding;

public class GameFragment extends Fragment {

    private FragmentGameBinding binding;
    private NavController navController;
    private Random random = new Random();
    private int level = -1;
    private int tries = 7;
    private int bound = 0;
    private int numToGuess = -1;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentGameBinding.inflate(getLayoutInflater());
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        navController = Navigation.findNavController(requireActivity(), R.id.nav_host_fragment);
        if (getArguments() != null) {
            level = getArguments().getInt(MainFragment.KEY_FOR_LEVEL);
        }

        if (level > -1) {
            setGameData();
        }

        binding.btnCheck.setOnClickListener(v -> {
            if (binding.btnCheck.getText().toString().equals("Назад")) {
                navController.navigateUp();
            } else {
                check();
            }
        });

        binding.btnBack.setOnClickListener(v -> navController.navigateUp());

        binding.etNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!s.toString().isEmpty()) {
                    try {
                        int num = Integer.parseInt(s.toString());
                        if (num < 0 || num > bound) {
                            Toast.makeText(binding.etNumber.getContext(), "Введите число от 0 до " + bound, Toast.LENGTH_SHORT).show();
                        }
                    } catch (NumberFormatException e) {
                        Toast.makeText(binding.etNumber.getContext(), "Введите только число", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void check() {
        String input = binding.etNumber.getText().toString().trim();
        if (input.isEmpty()) {
            Toast.makeText(requireContext(), "Введите число", Toast.LENGTH_SHORT).show();
            return;
        }
        int userNumber = Integer.parseInt(input);
        if (userNumber == numToGuess) {
            binding.lottieView.playAnimation();
            binding.btnCheck.setText("Назад");
            binding.tvTries.setText("Вы победили, чыгып кет бол");
            binding.tvTries.setTextColor(Color.GREEN);
        } else {
            --tries;
            if (tries == 0) {
                binding.btnCheck.setText("Назад");
                binding.tvTries.setText("Вы проиграли, чыгып кет бол");
                binding.tvTries.setTextColor(Color.RED);
            } else {
                setGameData();
            }
            if (Integer.parseInt(binding.etNumber.getText().toString()) > numToGuess) {
                showError(binding.tilNumber, "Ваше число больше загадонного числа");
            } else if (Integer.parseInt(binding.etNumber.getText().toString()) < numToGuess) {
                showError(binding.tilNumber, "Ваше число меньше загадонного числа");
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private void setGameData() {
        switch (level) {
            case 0:
                if (numToGuess == -1) {
                    numToGuess = random.nextInt(11);
                    Log.d("NUM", "setGameData: NUM:" + numToGuess);
                    tries = 4;
                }
                binding.tvTitle.setText("Уровень\n'Легкий'");
                binding.tvDescription.setText("Вы должны отгадать число который я загадал,\nв диапазоне от 0 по 10");
                binding.tvTries.setText("У вас " + tries + " попыток");
                bound = 10;
                break;
            case 1:
                if (numToGuess == -1) {
                    numToGuess = random.nextInt(101);
                    Log.d("NUM", "setGameData: NUM:" + numToGuess);
                    tries = 7;
                }
                binding.tvTitle.setText("Уровень\n'Средний'");
                binding.tvDescription.setText("Вы должны отгадать число который я загадал,\nв диапазоне от 0 по 100");
                binding.tvTries.setText("У вас " + tries + " попыток");
                bound = 100;
                break;
            case 2:
                if (numToGuess == -1) {
                    numToGuess = random.nextInt(1001);
                    Log.d("NUM", "setGameData: NUM:" + numToGuess);
                    tries = 10;
                }
                binding.tvTitle.setText("Уровень\n'Сложный'");
                binding.tvDescription.setText("Вы должны отгадать число который я загадал,\nв диапазоне от 0 по 1000");
                binding.tvTries.setText("У вас " + tries + " попыток");
                bound = 1000;
                break;
        }
    }

    private void showError(TextInputLayout layout, String msg) {
        layout.setError(msg);
        if (layout.getEditText() != null) {
            layout.getEditText().addTextChangedListener(new android.text.TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    // ничего не делаем
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    layout.setError(null); // убираем ошибку при изменении текста
                }

                @Override
                public void afterTextChanged(android.text.Editable s) {
                    // ничего не делаем
                }
            });
        }
    }
}