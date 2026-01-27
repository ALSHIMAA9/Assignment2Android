package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        new Handler(getMainLooper()).postDelayed(new Runnable() {

            @Override
            public void run() {
                navgation_to_main();
            }
            private void navgation_to_main() {
                Intent intent=new Intent(MainActivity2.this,MainActivity3.class);
              startActivity(intent);
              finish();

            }
        },3000L);



    }
}