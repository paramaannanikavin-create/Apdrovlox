package com.example.apdmacro;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;

public class TapAccessibilityService extends AccessibilityService {
    private static TapAccessibilityService instance;
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static Runnable job;
    private static volatile boolean running = false;

    @Override protected void onServiceConnected() { super.onServiceConnected(); instance = this; }
    @Override public void onAccessibilityEvent(AccessibilityEvent event) { }
    @Override public void onInterrupt() { stopMacro(); }
    @Override public void onDestroy() { stopMacro(); if(instance==this) instance=null; super.onDestroy(); }

    public static void startMacro(int x, int y, long interval, int repeat) {
        stopMacro();
        if (instance == null) return;
        running = true;
        final int[] count = {0};
        job = new Runnable() {
            @Override public void run() {
                if (!running || instance == null) return;
                if (repeat > 0 && count[0] >= repeat) { stopMacro(); return; }
                instance.tap(x,y);
                count[0]++;
                handler.postDelayed(this, interval);
            }
        };
        handler.post(job);
    }
    public static void stopMacro() {
        running = false;
        if (job != null) handler.removeCallbacks(job);
        job = null;
    }
    private void tap(float x, float y) {
        Path path = new Path(); path.moveTo(x,y);
        GestureDescription.StrokeDescription stroke = new GestureDescription.StrokeDescription(path,0,70);
        dispatchGesture(new GestureDescription.Builder().addStroke(stroke).build(), null, null);
    }
}
