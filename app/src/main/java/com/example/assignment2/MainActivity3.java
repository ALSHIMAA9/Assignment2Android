package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    Button AndroidButton;
    Button IosButton;
    Button FullStackButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        initView();
        initLisner();
    }

    private void initLisner() {
        Intent intent=new Intent(this, MainActivity4.class);
        AndroidButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               contant contantt=new contant(R.string.contentAndroid,R.id.butand);
               intent.putExtra(contant.CONTENT_SCREAN,contantt);
               startActivity(intent);


            }
        });
       IosButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                contant contantt=new contant(R.string.contentios,R.id.butios);
               intent.putExtra(contant.CONTENT_SCREAN,contantt);
                startActivity(intent);
            }
        });
        FullStackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                contant contantt=new contant(R.string.contentfullstack,R.id.butfull);
                getIntent().putExtra(contant.CONTENT_SCREAN,contantt);
                startActivity(intent);

            }
        });
    }

    private void initView() {
        AndroidButton=findViewById(R.id.butand);
        IosButton=findViewById(R.id.butios);
        FullStackButton=findViewById(R.id.butfull);

    }
}