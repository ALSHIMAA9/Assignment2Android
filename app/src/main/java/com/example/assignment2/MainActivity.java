package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button androidcourse;
    Button ioscourse;
    Button fullstackcourse;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
       androidcourse=findViewById(R.id.Androidbut);
        ioscourse=findViewById(R.id.iosbut);
        fullstackcourse=findViewById(R.id.fullstackbut);

        androidcourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,AndroidActivity.class);
                startActivity(intent);
            }
        });
      ioscourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,iosActivity.class);
                startActivity(intent);
            }
        });
        fullstackcourse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this, FullStackActivity.class);
                startActivity(intent);
            }
        });
    }
}