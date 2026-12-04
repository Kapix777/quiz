package com.example.quiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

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
    String[] odp2 ={"odp4","odp5","odp6"};
    String[] odp3 ={"odp7","odp8","odp9"};

    int[] poprawne = {0,0,0};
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

            sprawdz_odpowiedzi(v);
            obecne_pytanie += 1;
            if(obecne_pytanie > 2){
                obecne_pytanie = 0;
                wynik = 0;
            }
            nastepne_pytanie(v);

            TextView wyniki = findViewById(R.id.wyniki);
            String wyn = String.valueOf(wynik);
            wyniki.setText(wyn);

        });

    }
    public void sprawdz_odpowiedzi(View view){
        RadioGroup radioGroup = findViewById(R.id.radioGroup);
        int odp = radioGroup.getCheckedRadioButtonId();
        if(odp == R.id.odp1){
            if(poprawne[obecne_pytanie] == 0){
                wynik+=1;
            }
        }
        if(odp == R.id.odp2){
            if(poprawne[obecne_pytanie] == 1){
                wynik+=1;
            }
        }
        if(odp == R.id.odp3){
            if(poprawne[obecne_pytanie] == 2){
                wynik+=1;
            }
        }

        radioGroup.clearCheck();
    }

    public void nastepne_pytanie(View view){
        TextView pytanie = findViewById(R.id.pytanie);
        ImageView obrazek = findViewById(R.id.obrazek);
        pytanie.setText(pytania[obecne_pytanie]);
        obrazek.setImageResource(obrazki[obecne_pytanie]);
        RadioButton radio1 = findViewById(R.id.odp1);
        RadioButton radio2 = findViewById(R.id.odp2);
        RadioButton radio3 = findViewById(R.id.odp3);

        if (obecne_pytanie==0){
            radio1.setText(odp1[0]);
            radio2.setText(odp1[1]);
            radio3.setText(odp1[2]);
        }
        if (obecne_pytanie==1){
            radio1.setText(odp2[0]);
            radio2.setText(odp2[1]);
            radio3.setText(odp2[2]);
        }
        if (obecne_pytanie==2){
            radio1.setText(odp3[0]);
            radio2.setText(odp3[1]);
            radio3.setText(odp3[2]);
        }

    }
}