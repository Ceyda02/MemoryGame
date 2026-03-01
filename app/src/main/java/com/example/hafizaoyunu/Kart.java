package com.example.hafizaoyunu;

import android.content.Context;
import android.graphics.drawable.Drawable;

import androidx.appcompat.widget.AppCompatButton;

public class Kart extends AppCompatButton {
    int kartNo;
    Context cnt;
    Drawable onPlan;
    Drawable arkaPlan;
    int resId;
    public static enum Durum{
        ACIK, KAPALI
    }
    Durum mevcutDurum;
    public Kart(Context context, int kartId, int resimId) {

        super(context);
        resId = resimId;
        kartNo = kartId;
        setId(kartId);
        this.setText(String.valueOf(kartId));
        cnt = context;
        onPlan = cnt.getDrawable(R.drawable.kart0);
        this.setBackground(onPlan);
        mevcutDurum = Durum.KAPALI;

        if(resimId == 0){
            arkaPlan = cnt.getDrawable(R.drawable.kart1);
        }
        if(resimId == 2){
            arkaPlan = cnt.getDrawable(R.drawable.kart2);
        }
        if(resimId == 4){
            arkaPlan = cnt.getDrawable(R.drawable.kart3);
        }
        if(resimId == 6){
            arkaPlan = cnt.getDrawable(R.drawable.kart4);
        }
        if(resimId == 8){
            arkaPlan = cnt.getDrawable(R.drawable.kart5);
        }
        if(resimId == 10){
            arkaPlan = cnt.getDrawable(R.drawable.kart6);
        }
    }
    public void dondur(){
        if(mevcutDurum == Durum.KAPALI){
            setBackground(arkaPlan);
            mevcutDurum = Durum.ACIK;
        }else{
            setBackground(onPlan);
            mevcutDurum=Durum.KAPALI;
        }
    }
}
