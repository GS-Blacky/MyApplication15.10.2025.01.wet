package com.example.myapplication1510202501wet;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    Button Okbut;
    ListView listView;
    SeekBar seekBar;
    TextView wiek;
    TextView bottomText;
    EditText ImNa;
    EditText cel;
    EditText czas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Okbut = findViewById(R.id.OkButt);
        listView = findViewById(R.id.listView);
        seekBar = findViewById(R.id.seekBar1);
        wiek = findViewById(R.id.wiek);
        bottomText = findViewById(R.id.bottomText);
        ImNa = findViewById(R.id.ImNaWl);
        cel = findViewById(R.id.celWiz);
        czas = findViewById(R.id.czasWiz);

        String[] items = {"pies", "kot", "Swinka morska"};

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );

        listView.setAdapter(adapter);

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        Okbut.setOnClickListener(v -> {
            String imnatxt = String.valueOf(ImNa.getText());
            String celtxt = String.valueOf(cel.getText());
            String czastxt = String.valueOf(czas.getText());
            bottomText.setText(imnatxt + ", " + celtxt + ", " + czastxt);

        });
    }
}