package com.example.cleanenergies;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class CleanLanding extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        // Habilita la flecha de retroceso en la ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.app_name);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Regresa a CleanLogin
        return true;
    }
}