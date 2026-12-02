
package com.example.mr_potato;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView arms, ears, eyebrows, eyes, glasses, hat, mouth, mustache, nose, shoes;

    CheckBox checkarms, checkears, checkeyebrows, checkeyes,
            checkglasses, checkhat, checkmouth, checkmustache,
            checknose, checkshoes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        arms = findViewById(R.id.arms);
        ears = findViewById(R.id.ears);
        eyebrows = findViewById(R.id.eyebrows);
        eyes = findViewById(R.id.eyes);
        glasses = findViewById(R.id.glasses);
        hat = findViewById(R.id.hat);
        mouth = findViewById(R.id.mouth);
        mustache = findViewById(R.id.mustache);
        nose = findViewById(R.id.nose);
        shoes = findViewById(R.id.shoes);


        checkarms = findViewById(R.id.checkarms);
        checkears = findViewById(R.id.checkears);
        checkeyebrows = findViewById(R.id.checkeyebrows);
        checkeyes = findViewById(R.id.checkeyes);
        checkglasses = findViewById(R.id.checkglasses);
        checkhat = findViewById(R.id.checkhat);
        checkmouth = findViewById(R.id.checkmouth);
        checkmustache = findViewById(R.id.checkmustache);
        checknose = findViewById(R.id.checknose);
        checkshoes = findViewById(R.id.checkshoes);


        arms.setVisibility(View.GONE);
        ears.setVisibility(View.GONE);
        eyebrows.setVisibility(View.GONE);
        eyes.setVisibility(View.GONE);
        glasses.setVisibility(View.GONE);
        hat.setVisibility(View.GONE);
        mouth.setVisibility(View.GONE);
        mustache.setVisibility(View.GONE);
        nose.setVisibility(View.GONE);
        shoes.setVisibility(View.GONE);


        checkarms.setOnCheckedChangeListener((buttonView, isChecked) -> {
            arms.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        checkears.setOnCheckedChangeListener((buttonView, isChecked) -> {
            ears.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        checkeyebrows.setOnCheckedChangeListener((buttonView, isChecked) -> {
            eyebrows.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        checkeyes.setOnCheckedChangeListener((buttonView, isChecked) -> {
            eyes.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        checkglasses.setOnCheckedChangeListener((buttonView, isChecked) -> {
            glasses.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        checkhat.setOnCheckedChangeListener((buttonView, isChecked) -> {
            hat.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        checkmouth.setOnCheckedChangeListener((buttonView, isChecked) -> {
            mouth.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        checkmustache.setOnCheckedChangeListener((buttonView, isChecked) -> {
            mustache.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        checknose.setOnCheckedChangeListener((buttonView, isChecked) -> {
            nose.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        checkshoes.setOnCheckedChangeListener((buttonView, isChecked) -> {
            shoes.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });
    }
}
