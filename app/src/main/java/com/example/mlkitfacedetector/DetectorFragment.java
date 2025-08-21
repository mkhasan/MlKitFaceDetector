package com.example.mlkitfacedetector;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.Fragment;

import com.example.mlkitfacedetector.camerax.CameraManager;
import com.example.mlkitfacedetector.camerax.GraphicOverlay;
import com.example.mlkitfacedetector.camerax.MyFragmentObserver;

import java.io.File;

public class DetectorFragment extends Fragment {

    final String TAG = this.getClass().getSimpleName();
    final String licenseKey = "4F5A465276310081840A83CE90783DCFD381E44D62C79E47E01E8371F52E56E11881D9913B74F7B659DAC58ADA3F95D821721F274FE9A168";

    private Long mDeltaTime = 0L;
    PreviewView previewView_finder;
    GraphicOverlay graphicOverlay_finder;

    CameraManager cameraManager;

    ImageView imageView;
    public DetectorFragment newInstance() {

        DetectorFragment fragment = new DetectorFragment();

        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getLifecycle().addObserver(new MyFragmentObserver());
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_face_detector, container, false);

        previewView_finder = view.findViewById(R.id.previewView_finder);
        graphicOverlay_finder = view.findViewById(R.id.graphicOverlay_finder);
        imageView = view.findViewById(R.id.image_view);

        try {

            createCameraManager();
            cameraManager.startCamera();

        } catch (Exception e) {
            e.printStackTrace();
            Log.e("Init error", e.getMessage());
        }

        return view;
    }

    private void createCameraManager() {
        cameraManager = new CameraManager(
                requireContext(),
                previewView_finder,
                this,
                graphicOverlay_finder
        );
    }

    public void detect() {
        Log.e("Main", "detecting");
        readFile();
    }


    private void readFile() {
        String fileName = "my_image_1755687373301.jpg"; // your file name
        File downloadsFolder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        File imageFile = new File(downloadsFolder, fileName);

        if(imageFile.exists()) {
            Bitmap bitmap = BitmapFactory.decodeFile(imageFile.getAbsolutePath());
            // use the bitmap in an ImageView
            imageView.setImageBitmap(bitmap);
        } else {
            Log.e("Main", "file not found");
        }
    }
}

