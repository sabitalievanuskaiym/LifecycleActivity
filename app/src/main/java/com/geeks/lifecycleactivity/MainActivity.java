package com.geeks.lifecycleactivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.d("ololo", "onCreate MainActivity");

        findViewById(R.id.btn_open).setOnClickListener(v -> {

            //Обработка клика
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
//            finish();
        });

        imageView = findViewById(R.id.image_view);

        imageView.setOnClickListener(v -> {
            onImageClick();
        });

        findViewById(R.id.btn_url).setOnClickListener(v -> {
            openUrl("https://www.netflix.com/kg-ru/");
        });
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        Uri uri = Uri.parse(url);
        intent.setData(uri);
        startActivity(intent);
    }

    private void onImageClick() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        startActivityForResult(intent, 100);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == RESULT_OK && data != null){

            // системный адрес картинки
            Uri uri = data.getData();
            imageView.setImageURI(uri);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("ololo", "onResume MainActivity");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("ololo", "onStop MainActivity");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("ololo", "onStart MainActivity");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("ololo", "onPause MainActivity");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("ololo", "onDestroy MainActivity");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("ololo", "onRestart MainActivity");
    }
}