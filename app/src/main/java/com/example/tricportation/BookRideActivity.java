package com.example.tricportation;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class BookRideActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_ride);

        EditText pickup = findViewById(R.id.pickup);
        EditText destination = findViewById(R.id.destination);
        Button btnConfirm = findViewById(R.id.btnConfirmRide);

        btnConfirm.setOnClickListener(v -> {
            Toast.makeText(this, "Driver is on the way!", Toast.LENGTH_LONG).show();
        });
    }
}
