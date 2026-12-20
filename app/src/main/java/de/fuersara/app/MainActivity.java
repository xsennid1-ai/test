import android.os.Handler;
import android.os.Looper;
import android.view.animation.AlphaAnimation;package de.fuersara.app;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER); if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD); return t;
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(141,49,91));
        getWindow().setNavigationBarColor(Color.rgb(74,32,56));
        ReminderScheduler.scheduleDaily(this);
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 44);
        }

        ScrollView scroll = new ScrollView(this);
        LinearLayout page = new LinearLayout(this); page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL); page.setPadding(dp(22), dp(28), dp(22), dp(30));
        page.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{Color.rgb(255,232,241), Color.rgb(255,246,249), Color.rgb(250,220,233)}));
        scroll.addView(page); setContentView(scroll);

        TextView hearts = text("♡  ♥  ♡", 30, Color.rgb(196,67,119), true);
        page.addView(hearts, new LinearLayout.LayoutParams(-1, dp(48)));
        TextView title = text("Für Sara", 34, Color.rgb(141,49,91), true);
        page.addView(title);
        TextView subtitle = text("Du bist mein Lieblingsmensch ❤️", 17, Color.rgb(133,75,99), false);
        LinearLayout.LayoutParams subp = new LinearLayout.LayoutParams(-1, -2); subp.topMargin = dp(8); subp.bottomMargin = dp(20); page.addView(subtitle, subp);

        ImageView photo = new ImageView(this); photo.setImageResource(R.drawable.euer_foto); photo.setScaleType(ImageView.ScaleType.CENTER_CROP);
        photo.setBackground(shape(Color.WHITE, 24)); photo.setClipToOutline(true);
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(-1, dp(390)); pp.bottomMargin = dp(22); page.addView(photo, pp);

        TextView message = text("Auch wenn ich gerade nicht bei dir bin, bist du immer in meinem Herzen. Ich liebe dich und vermisse dich. 🥰", 18, Color.rgb(111,55,82), false);
        message.setPadding(dp(18), dp(18), dp(18), dp(18)); message.setBackground(shape(Color.WHITE, 24));
        page.addView(message, new LinearLayout.LayoutParams(-1, -2));

        Button miss = new Button(this); miss.setText("Wenn du mich vermisst  ❤️"); miss.setAllCaps(false); miss.setTextSize(17); miss.setTextColor(Color.WHITE);
        miss.setBackground(shape(Color.rgb(194,67,119), 28));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, dp(58)); bp.topMargin = dp(24); bp.bottomMargin = dp(14); page.addView(miss, bp);
        miss.setOnClickListener(v -> {
            ImageView big = new ImageView(this); big.setImageResource(R.drawable.euer_foto); big.setAdjustViewBounds(true); big.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LinearLayout box = new LinearLayout(this); box.setPadding(dp(12), dp(12), dp(12), dp(12)); box.setOrientation(LinearLayout.VERTICAL); box.setGravity(Gravity.CENTER); box.setBackground(shape(Color.rgb(255,239,246), 20));
            box.addView(big, new LinearLayout.LayoutParams(-1, dp(380)));
            TextView words = text("Ich wär jetzt am liebsten bei dir und würde dich ganz fest in den Arm nehmen. Dein Held liebt dich! ❤️", 18, Color.rgb(141,49,91), true);
            words.setPadding(dp(8), dp(16), dp(8), dp(8)); box.addView(words);
            new AlertDialog.Builder(this).setTitle("Eine Umarmung für Sara ❤️").setView(box).setPositiveButton("Ganz viele Küsse 😘", (d,w) -> {}).show();
        });
        TextView footer = text("In Liebe – dein Held ❤️", 16, Color.rgb(141,49,91), true);
        page.addView(footer);
    }
}
