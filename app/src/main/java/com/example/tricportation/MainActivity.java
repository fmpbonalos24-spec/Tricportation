package com.example.tricportation;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnBookRide).setOnClickListener(v ->
                startActivity(new Intent(this, BookRideActivity.class)));

        findViewById(R.id.btnTrackDriver).setOnClickListener(v ->
                startActivity(new Intent(this, TrackDriverActivity.class)));

        findViewById(R.id.btnPayment).setOnClickListener(v ->
                startActivity(new Intent(this, PaymentActivity.class)));

        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }
}
