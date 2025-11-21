package com.example.tricportation;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class PaymentActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        Button btnPay = findViewById(R.id.btnPayNow);
        btnPay.setOnClickListener(v ->
                Toast.makeText(this, "Payment Successful!", Toast.LENGTH_LONG).show()
        );
    }
}
