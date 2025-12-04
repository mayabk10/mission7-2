package com.example.mission7_tictactoe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
private Button againstPlayer;
private Button againstComputer;
private EditText player1;
private EditText player2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        againstPlayer = findViewById(R.id.button);
        againstComputer = findViewById(R.id.button4);
        player1 = findViewById(R.id.editTextText2);
        player2 = findViewById(R.id.editTextText3);

        againstComputer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),AgainstComputer.class);
                startActivity(intent);
            }
        });
        againstPlayer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),MainActivity.class);
                intent.putExtra("player1", player1.getText().toString());
                intent.putExtra("player2", player2.getText().toString());
                startActivity(intent);
            }
        });
    }
}