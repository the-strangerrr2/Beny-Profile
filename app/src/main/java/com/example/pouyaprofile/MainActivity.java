package com.example.pouyaprofile;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnFollow, btnMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnFollow = findViewById(R.id.btnFollow);
        btnMessage = findViewById(R.id.btnMessage);

        btnFollow.setOnClickListener(v ->
                Toast.makeText(this, "You followed Beny ✅", Toast.LENGTH_SHORT).show()
        );

        btnMessage.setOnClickListener(v ->
                Toast.makeText(this, "Message sent to Pouya 📩", Toast.LENGTH_SHORT).show()
        );
    }
}
