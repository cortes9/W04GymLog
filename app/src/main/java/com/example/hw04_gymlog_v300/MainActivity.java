package com.example.hw04_gymlog_v300;

import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hw04_gymlog_v300.databinding.ActivityMainBinding;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    public  static final String TAG ="DAC_GYMLOG";
    String mExercise;
    double mWeight;
    int mReps;

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.logDisplayTextView.setMovementMethod(new ScrollingMovementMethod());

        binding.logButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getInformationDisplay();
                updateDisplay();
            }
        });
    }

    private void updateDisplay() {
        String currentInfo = binding.logDisplayTextView.getText().toString();
        Log.d("DAC_GYMLOG", "current info: " + currentInfo);

        String newDisplay = String.format(
                Locale.US,
                "Exercise: %s%nWeight: %.2f%nReps: %d%n=-=-=-=-%n",
                mExercise,
                mWeight,
                mReps
        );

        binding.logDisplayTextView.setText(currentInfo + newDisplay);
    }

    private void getInformationDisplay() {
        mExercise = binding.exerciseInputEditText.getText().toString();

        try {
            mWeight = Double.parseDouble(binding.weightInputEditText.getText().toString());
        } catch (NumberFormatException e) {
            mWeight = 0;
            Log.d("DAC_GYMLOG", "Error reading value from Weight edit text.");
        }

        try {
            mReps = Integer.parseInt(binding.repInputEditText.getText().toString());
        } catch (NumberFormatException e) {
            mReps = 0;
            Log.d("DAC_GYMLOG", "Error reading value from Reps edit text.");
        }
    }
}