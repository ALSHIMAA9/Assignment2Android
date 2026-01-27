package com.example.assignment2;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity4 extends AppCompatActivity {

    ImageView imageView;
    TextView textView;
    contant contantt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);
        initView();



            contantt= getIntent().getSerializableExtra(contant.CONTENT_SCREAN, contant.class);


         if (contantt!=null)
        {
            imageView.setImageResource(contantt.getImagview());
            textView.setText(contantt.getTextview());
        }




    }

    private void initView() {
        imageView=findViewById(R.id.imgback);
        textView=findViewById(R.id.textback);
    }
}