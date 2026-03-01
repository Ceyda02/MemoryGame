package com.example.hafizaoyunu;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import androidx.gridlayout.widget.GridLayout;
import android.widget.TextView;


public class oyunActivity extends AppCompatActivity {
    int suankiKart = 0;
    Kart oncekiKart;
    boolean bekle = false;
    int puan = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_oyun);
        Intent in = getIntent();
        String oyuncuIsmi = in.getStringExtra("oyuncuIsmi");
        TextView oIsımTxt = findViewById(R.id.OyuncuIsmiTxt);
        oIsımTxt.setText(oyuncuIsmi);
        GridLayout grd = findViewById(R.id.gridLyt);
        int satir = 4;
        int sutun = 3;
        int toplamSayi = satir * sutun;
        grd.setRowCount(satir);
        grd.setColumnCount(sutun);
        suankiKart = 0;
        for(int i=0;i<toplamSayi;i++){
            Kart k;
            if(i%2 == 0){
                k = new Kart(getApplicationContext(), i+100, i);
            }else{
                k = new Kart(getApplicationContext(), i+100, i-1);
            }

            k.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(bekle == true){
                        return;
                    }
                    if(suankiKart == 0){
                        k.dondur();
                        suankiKart = k.kartNo;
                    }else{
                        oncekiKart = findViewById(suankiKart);
                        if(oncekiKart.mevcutDurum == Kart.Durum.ACIK && k.mevcutDurum == Kart.Durum.ACIK){
                            return;
                        }
                        bekle = true;
                        k.dondur();
                        if(k.resId != oncekiKart.resId){
                            Handler h1 = new Handler();
                            h1.postDelayed(new Runnable() {
                                @Override
                                public void run() {
                                    bekle = false;
                                    k.dondur();
                                    oncekiKart.dondur();
                                    suankiKart = 0;
                                }
                            }, 2000);
                        }else{
                            bekle = false;
                            suankiKart = 0;
                        }
                    }
                }
            });
            grd.addView(k);
        }



    }
}