package com.example.egzaminpoczta;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    RadioButton rPocztowka, rList, rPaczka;
    Button btnSprawdz, btnZatwierdz;
    TextView txtCena;
    EditText txtUlica, txtKod, txtMiasto;
    float price;
    ImageView imageView;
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
        rPocztowka = findViewById(R.id.radioPocztowka);
        rList = findViewById(R.id.radioList);
        rPaczka = findViewById(R.id.radioPaczka);
        btnSprawdz = findViewById(R.id.btnSprawdz);
        btnZatwierdz = findViewById(R.id.btnZatwierdz);
        txtCena = findViewById(R.id.txtCena);
        txtUlica = findViewById(R.id.txtUlica);
        txtMiasto = findViewById(R.id.txtMiasto);
        txtKod = findViewById(R.id.txtKod);
        imageView = findViewById(R.id.imageView);
        btnSprawdz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(rPocztowka.isChecked())
                {
                    price = 1f;
                    imageView.setImageResource(R.drawable.pocztowka);
                }
                else if(rList.isChecked())
                {
                    price = 1.5f;
                    imageView.setImageResource(R.drawable.list);
                }
                else if(rPaczka.isChecked())
                {
                    price = 10f;
                    imageView.setImageResource(R.drawable.paczka);
                }
                txtCena.setText("Cena: " + price + " zł");
            }
        });
        btnZatwierdz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(txtKod.getText().toString().length() == 5)
                {
                    if(!txtKod.getText().toString().matches("\\d+"))
                    {
                        new AlertDialog.Builder(MainActivity.this).setMessage("Kod pocztowy powinien się składać z samych cyfr").setPositiveButton("OK", null).show();
                    }
                    else{
                        new AlertDialog.Builder(MainActivity.this).setMessage("Dane przesyłki zostały wprowadzone").setPositiveButton("OK", null).show();
                    }
                }
                else{
                    new AlertDialog.Builder(MainActivity.this).setMessage("Nieprawidłowa liczba cyfr w kodzie pocztowym").setPositiveButton("OK", null).show();
                }
            }
        });
    }
}