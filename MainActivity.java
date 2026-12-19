package com.example.apdmacro;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private EditText xField, yField, intervalField, repeatField;
    private TextView status;
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView label(String s, int size) { TextView t = new TextView(this); t.setText(s); t.setTextColor(Color.WHITE); t.setTextSize(size); return t; }
    private EditText field(String hint, String value) { EditText e = new EditText(this); e.setSingleLine(true); e.setHint(hint); e.setText(value); e.setTextColor(Color.WHITE); e.setHintTextColor(0xFF91A0B8); e.setPadding(dp(12),0,dp(12),0); e.setBackgroundColor(0xFF1B2940); return e; }
    private Button button(String text) { Button b = new Button(this); b.setText(text); b.setTextColor(Color.WHITE); b.setAllCaps(false); b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFF1769AA)); return b; }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(dp(20),dp(24),dp(20),dp(20)); root.setBackgroundColor(0xFF080D18);
        TextView title = label("APD MACRO HELPER", 23); title.setTypeface(null,1); root.addView(title);
        TextView sub = label("Simple Android tap sequence helper", 13); sub.setTextColor(0xFF9FB1C9); root.addView(sub);
        addSpace(root,18);
        status = label("Status: Ready", 14); status.setTextColor(0xFF7DD3FC); root.addView(status);
        addSpace(root,12);
        root.addView(label("Tap location (screen coordinates)",15)); addSpace(root,5);
        LinearLayout coords = new LinearLayout(this); coords.setOrientation(LinearLayout.HORIZONTAL);
        xField = field("X", "500"); yField = field("Y", "900");
        coords.addView(xField,new LinearLayout.LayoutParams(0,dp(52),1)); addGap(coords,8); coords.addView(yField,new LinearLayout.LayoutParams(0,dp(52),1)); root.addView(coords);
        addSpace(root,12); root.addView(label("Tap interval (milliseconds)",15)); intervalField = field("Interval", "1500"); root.addView(intervalField,new LinearLayout.LayoutParams(-1,dp(52)));
        addSpace(root,12); root.addView(label("Repeat count (0 = continuous)",15)); repeatField = field("Repeat", "10"); root.addView(repeatField,new LinearLayout.LayoutParams(-1,dp(52)));
        addSpace(root,16);
        Button access = button("Enable Accessibility Service"); root.addView(access); access.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        addSpace(root,8);
        Button start = button("Start Tap Macro"); root.addView(start); start.setOnClickListener(v -> {
            try {
                int x = Integer.parseInt(xField.getText().toString().trim());
                int y = Integer.parseInt(yField.getText().toString().trim());
                long interval = Math.max(500, Long.parseLong(intervalField.getText().toString().trim()));
                int repeat = Math.max(0, Integer.parseInt(repeatField.getText().toString().trim()));
                TapAccessibilityService.startMacro(x,y,interval,repeat);
                status.setText("Status: Macro requested — check accessibility permission");
            } catch(Exception ex) { status.setText("Please enter valid numbers."); }
        });
        addSpace(root,8);
        Button stop = button("Stop Macro"); root.addView(stop); stop.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFF9B3038)); stop.setOnClickListener(v -> { TapAccessibilityService.stopMacro(); status.setText("Status: Stopped"); });
        addSpace(root,16);
        TextView note = label("Use only where automation is allowed. This app does not bypass Roblox anti-cheat and cannot guarantee that a game will permit macros. Coordinates depend on your screen and may tap the wrong control.",12); note.setTextColor(0xFF9FB1C9); root.addView(note);
        setContentView(root);
    }
    private void addSpace(LinearLayout l,int h){ View v=new View(this); l.addView(v,new LinearLayout.LayoutParams(1,dp(h))); }
    private void addGap(LinearLayout l,int w){ View v=new View(this); l.addView(v,new LinearLayout.LayoutParams(dp(w),1)); }
}
