package com.example.ejerciciopelota;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private PelotaView pelotaView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        pelotaView = findViewById(R.id.pelotaView);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        findViewById(R.id.btnArriba).setOnClickListener(v -> pelotaView.moverArriba());
        findViewById(R.id.btnAbajo).setOnClickListener(v -> pelotaView.moverAbajo());
        findViewById(R.id.btnIzquierda).setOnClickListener(v -> pelotaView.moverIzquierda());
        findViewById(R.id.btnDerecha).setOnClickListener(v -> pelotaView.moverDerecha());
    }


}
