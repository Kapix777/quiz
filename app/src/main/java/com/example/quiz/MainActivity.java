package com.example.quiz;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    int wynik = 0;
    String[] pytania ={"Pytanie 1","Pytanie 2","Pytanie 3"};
    int[] obrazki = {
            R.drawable.obraz1,
            R.drawable.obraz2,
            R.drawable.obraz3
    };
    String[] odp1 ={"odp1","odp2","odp3"};
    String[] odp2 ={"odp1","odp2","odp3"};
    String[] odp3 ={"odp1","odp2","odp3"};
    int obecne_pytanie = 0;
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
        Button btn_sprawdz_odp = findViewById(R.id.btn_sprawdz_odp);

        btn_sprawdz_odp.setOnClickListener(v->{

        });
    }
}