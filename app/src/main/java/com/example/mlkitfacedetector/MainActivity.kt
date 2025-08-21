package com.example.mlkitfacedetector

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.mlkitfacedetector.ui.theme.MlKitFaceDetectorTheme

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MlKitFaceDetectorTheme {
                CameraFragmentView()
                /*
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }

                 */
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MlKitFaceDetectorTheme {
        Greeting("Android")
    }
}

@Composable
fun CameraFragmentView(
) {


    val activity = LocalContext.current as FragmentActivity
    val fragmentTag = "face_detection_fragment"
    val viewId = remember { View.generateViewId() }
    val fm = activity.supportFragmentManager
    val fragment = DetectorFragment().newInstance()

    var save by remember { mutableStateOf(false) }

    if (save == true) {
        if (fm.findFragmentByTag(fragmentTag) == null) {
            fm.beginTransaction().replace(viewId, fragment, fragmentTag)
                .commitNowAllowingStateLoss()
        } else {
            //reStartDetector
            val detectorFragment: DetectorFragment =
                fm.findFragmentByTag(fragmentTag) as DetectorFragment
            detectorFragment.detect()
            //fm.beginTransaction().remove(fragment).commit()
        }
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .width(1200.dp)
            .height(1560.dp)
            .padding(start = 48.dp, top = 40.dp, end = 48.dp, bottom = 48.dp)
    ) {

        AndroidView(
            factory = { ctx ->
                FrameLayout(ctx).apply {
                    id = viewId
                }.apply {

                }
            },
            update = { view ->

            },
        )
        Column (
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(100.dp)
        )
        {
            Button(onClick = {
                // Action when button is clicked
                Log.e("Main", "clicked")
                save = true
            }) {
                Text(text = "Click Me")
            }
        }
    }

    LaunchedEffect(Unit) {
        //setState(DetectionState.Detecting)
        Log.d("FaceDetector", "LaunchedEffect(Unit)")
        fm.beginTransaction().replace(viewId, fragment, fragmentTag).commitNowAllowingStateLoss()

    }

    fm.setFragmentResultListener("image", activity) { _: String?, result: Bundle ->
        val image = result.getString("imageKey")!!.replace("\\n".toRegex(), "")

        //if (requestCode == EdgeGateRequestCode.IDENTIFY.code) {
          //  onFaceDetected.invoke(image)
        //}
    }

}
