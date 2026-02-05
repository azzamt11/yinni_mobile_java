package io.yinni.yinnimobile;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
import android.view.Gravity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Creating UI in Java for a true "ground-up" start
        TextView textView = new TextView(this);
        textView.setText("Success! Yinni App is Running.");
        textView.setGravity(Gravity.CENTER);
        textView.setTextSize(24);
        
        setContentView(textView);
    }
}
