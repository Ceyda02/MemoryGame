package com.example.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btn = findViewById(R.id.baslaBtn);
        EditText isimTxt = findViewById(R.id.isimEdtTxt);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String isim = isimTxt.getText().toString();
                Intent intnt = new Intent(MainActivity.this,oyunActivity.class);
                intnt.putExtra("oyuncuIsmi", isim);
                startActivity(intnt);
            }
        });

    }
}