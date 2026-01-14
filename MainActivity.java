package com.example.haslo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;

import com.example.haslo.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        binding.make.setOnClickListener(view1 -> createPassword());
    }

    private void createPassword() {
        StringBuilder password = new StringBuilder();
        int rand=0;
        Random random = new Random();
        for (int i = 0; i < Integer.parseInt(binding.count.getText().toString()) ; i++) {
            rand = random.nextInt(3+1);
            switch (rand)
            {
                case 0:
                    password.append((char)(96 +random.nextInt(25)));
                    break;
                case 1:
                    if (!binding.duze.isChecked()){i--;continue;}
                    password.append((char)(65 +random.nextInt(25)));
                    break;
                case 2:
                    if (!binding.cyfry.isChecked()){i--;continue;}
                    password.append((char)(48 +random.nextInt(9)));
                    break;
                case 3:
                    if (!binding.znaki.isChecked()){i--;continue;}
                    password.append((char)(33 +random.nextInt(14)));
                    break;
            }
        }
        calculateStengh();
        binding.out.setText(password.toString());
    }

    private void calculateStengh() {
        String str ="";
        int lenght = Integer.parseInt(binding.count.getText().toString());
        if (lenght>=12&&binding.duze.isChecked()&&binding.cyfry.isChecked()&&binding.znaki.isChecked())
        {
            str ="Silne";
        }
        else if (lenght>=12&&(binding.duze.isChecked()||binding.cyfry.isChecked()||binding.znaki.isChecked()))
        {
            str ="Niezłe";
        }
        else
        {
            str ="Słabe";
        }
        binding.strenght.setText(str);
    }
}