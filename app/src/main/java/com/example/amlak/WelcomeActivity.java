package com.example.amlak;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class WelcomeActivity extends Activity {

    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable openMain = () -> {
        startActivity(new Intent(WelcomeActivity.this, MainActivity.class));
        finish();
    };

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(24), dp(24), dp(24), dp(24));
        root.setBackgroundColor(Color.BLACK);

        ImageView logo = new ImageView(this);

        int id = getResources().getIdentifier(
                "ramsar_welcome",
                "drawable",
                getPackageName()
        );

        if (id != 0) {
            logo.setImageResource(id);
        }

        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        logo.setAdjustViewBounds(true);

        LinearLayout.LayoutParams logoParams =
                new LinearLayout.LayoutParams(-1, dp(190));

        logoParams.bottomMargin = dp(22);
        root.addView(logo, logoParams);

        TextView welcome = new TextView(this);
        welcome.setText("WELCOME TO");
        welcome.setTextColor(0xFFC7A35B);
        welcome.setTextSize(17);
        welcome.setGravity(Gravity.CENTER);
        welcome.setLetterSpacing(0.18f);

        root.addView(welcome);

        TextView brand = new TextView(this);
        brand.setText("RAMSAR CITY");
        brand.setTextColor(0xFFE5BD67);
        brand.setTextSize(32);
        brand.setTypeface(Typeface.SERIF, Typeface.BOLD);
        brand.setGravity(Gravity.CENTER);
        brand.setPadding(0, dp(10), 0, 0);

        root.addView(brand);

        setContentView(root);

        handler.postDelayed(openMain, 2000);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(openMain);
        super.onDestroy();
    }

    private int dp(int v) {
        return (int) (v * getResources()
                .getDisplayMetrics().density + 0.5f);
    }
}
