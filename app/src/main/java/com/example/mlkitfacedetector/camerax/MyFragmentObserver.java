package com.example.mlkitfacedetector.camerax;

import android.util.Log;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

public class MyFragmentObserver implements DefaultLifecycleObserver {
    @Override
    public void onCreate(LifecycleOwner owner) {
        Log.d("Lifecycle", "Fragment onCreate observed");
    }

    @Override
    public void onStart(LifecycleOwner owner) {
        Log.d("Lifecycle", "Fragment onStart observed");
    }

    @Override
    public void onStop(LifecycleOwner owner) {
        Log.d("Lifecycle", "Fragment onStop observed");
    }
}