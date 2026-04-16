package com.mdoumaci.poc2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    int clicks = 0, resets = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        TextView appName = findViewById(R.id.app_name);
        appName.setBackgroundColor(1);

        TextView clickCount = findViewById(R.id.click_count);
        TextView resetCount = findViewById(R.id.reset_count);
        Button clickButon = findViewById(R.id.click_button);
        Button resetButon = findViewById(R.id.reset_button);

        clickButon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                clicks++;
                clickCount.setText(String.format("%s clicks", ++clicks));
                if (clicks == 5) {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://hextree.io"));
                    startActivity(browserIntent);
                }
            }
        });

        resetButon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               if (resets == clicks && resets == 0)
                    return;

                resetCount.setText(String.format("%s Resets", ++resets));
                clicks = 0;
                clickCount.setText(String.format("%s clicks", clicks));
            }
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            return insets;
        });
    }
}