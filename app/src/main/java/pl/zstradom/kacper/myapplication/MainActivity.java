
package pl.zstradom.kacper.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView licznik, komunikat, trafienia;
    Button start, stop;

    Handler handler = new Handler();
    int cyfra = 0;
    int wynik = 0;
    int czas = 500;
    boolean dziala = false;

    Runnable zmianaCyfry = new Runnable() {
        @Override
        public void run() {
            if (dziala) {
                cyfra++;

                if (cyfra > 9) {
                    cyfra = 0;
                }

                licznik.setText("" + cyfra);

                handler.postDelayed(this, czas);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        licznik = findViewById(R.id.tvCounter);
        komunikat = findViewById(R.id.tvMessage);
        trafienia = findViewById(R.id.tvHits);

        start = findViewById(R.id.btnStart);
        stop = findViewById(R.id.btnStop);

        start.setOnClickListener(v -> {

            cyfra = 0;
            licznik.setText("0");
            komunikat.setText("");

            dziala = true;

            start.setEnabled(false);
            stop.setEnabled(true);

            handler.postDelayed(zmianaCyfry, czas);
        });

        stop.setOnClickListener(v -> {

            dziala = false;
            handler.removeCallbacks(zmianaCyfry);

            start.setEnabled(true);
            stop.setEnabled(false);

            if (cyfra == 7) {
                wynik++;
                komunikat.setText("Trafienie!");

                czas = Math.max(200, czas - 50);
            } else {
                komunikat.setText("Pudło! Zatrzymano na " + cyfra);
            }

            trafienia.setText("Trafienia: " + wynik);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dziala = false;
        handler.removeCallbacks(zmianaCyfry);
    }
}
