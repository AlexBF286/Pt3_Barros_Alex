package com.example.pt3_barros_alex;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int countOnCreate = 0;
    private int countOnStart = 0;
    private int countOnRestart = 0;
    private int countOnResume = 0;
    private int countOnPause = 0;
    private int countOnStop = 0;
    private int countOnDestroy = 0;

    private TextView tvOnCreate, tvOnStart, tvOnRestart, tvOnResume, tvOnPause, tvOnStop, tvOnDestroy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvOnCreate = findViewById(R.id.tvOnCreate);
        tvOnStart = findViewById(R.id.tvOnStart);
        tvOnRestart = findViewById(R.id.tvOnRestart);
        tvOnResume = findViewById(R.id.tvOnResume);
        tvOnPause = findViewById(R.id.tvOnPause);
        tvOnStop = findViewById(R.id.tvOnStop);
        tvOnDestroy = findViewById(R.id.tvOnDestroy);

        countOnCreate++;
        updateTextView(tvOnCreate, R.string.onCreate, countOnCreate);

        Log.d("CicloVida", "onCreate llamado");
    }

    @Override
    protected void onStart() {
        super.onStart();
        countOnStart++;
        updateTextView(tvOnStart, R.string.onStart, countOnStart);

        Log.d("CicloVida", "onStart llamado");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        countOnRestart++;
        updateTextView(tvOnRestart, R.string.onRestart, countOnRestart);

        Log.d("CicloVida", "onRestart llamado");
    }

    @Override
    protected void onResume() {
        super.onResume();
        countOnResume++;
        updateTextView(tvOnResume, R.string.onResume, countOnResume);

        Log.d("CicloVida", "onResume llamado");
    }

    @Override
    protected void onPause() {
        super.onPause();
        countOnPause++;
        updateTextView(tvOnPause, R.string.onPause, countOnPause);

        Log.d("CicloVida", "onPause llamado");
    }

    @Override
    protected void onStop() {
        super.onStop();
        countOnStop++;
        updateTextView(tvOnStop, R.string.onStop, countOnStop);

        Log.d("CicloVida", "onStop llamado");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        countOnDestroy++;
        updateTextView(tvOnDestroy, R.string.onDestroy, countOnDestroy);

        Log.d("CicloVida", "onDestroy llamado");
    }

    private void updateTextView(TextView tv, int stringId, int count) {
        if (tv != null) {
            tv.setText(getString(stringId, count));
        }
    }
}
