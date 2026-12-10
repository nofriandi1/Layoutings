package com.example.layoutings;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class KomentarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_komentar);

        EditText etKomentar = findViewById(R.id.etKomentar);
        Button btnKirim = findViewById(R.id.btnKirimKomentar);

        btnKirim.setOnClickListener(v -> {
            String isi = etKomentar.getText().toString().trim();
            if (isi.isEmpty()) {
                Toast.makeText(this, "Komentar masih kosong", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Terima kasih atas komentar Anda", Toast.LENGTH_LONG).show();
                etKomentar.setText("");
            }
        });
    }
}
