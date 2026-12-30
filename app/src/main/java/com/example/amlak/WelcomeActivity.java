package com.example.amlak;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class WelcomeActivity extends Activity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);
        LinearLayout root=new LinearLayout(this);
        root.setOrientation(1);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28,28,28,28);
        root.setBackgroundColor(Color.BLACK);

        ImageView logo=new ImageView(this);
        int id=getResources().getIdentifier("ramsar_welcome","drawable","com.example.amlak");
        if(id!=0) logo.setImageResource(id);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        root.addView(logo,new LinearLayout.LayoutParams(-1,0,1));

        TextView welcome=new TextView(this);
        welcome.setText("WELCOME TO");
        welcome.setTextColor(0xFFC7A35B);
        welcome.setTextSize(17);
        welcome.setGravity(Gravity.CENTER);
        welcome.setLetterSpacing(.18f);
        root.addView(welcome);

        TextView brand=new TextView(this);
        brand.setText("RAMSAR CITY");
        brand.setTextColor(0xFFE5BD67);
        brand.setTextSize(31);
        brand.setTypeface(Typeface.SERIF,Typeface.BOLD);
        brand.setGravity(Gravity.CENTER);
        brand.setPadding(0,8,0,24);
        root.addView(brand);

        Button enter=new Button(this);
        enter.setText("ورود به برنامه");
        enter.setTextColor(Color.BLACK);
        enter.setAllCaps(false);
        enter.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFC7A35B));
        root.addView(enter,new LinearLayout.LayoutParams(-1,dp(54)));
        enter.setOnClickListener(v->{
            startActivity(new Intent(this,MainActivity.class));
            finish();
        });
        setContentView(root);
    }
    int dp(int v){return (int)(v*getResources().getDisplayMetrics().density+.5f);}
}
