package mx.edu.tesoem.isc.tsdmh_7s22_252_cinm_p1p67;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText Number1,Number2;
    Button btnSumar;
    TextView Resultado;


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
        Number1 = findViewById(R.id.editTextText3);   // ID debe coincidir con el XML
        Number2 = findViewById(R.id.editTextText2);
        btnSumar = findViewById(R.id.button);
        Resultado = findViewById(R.id.textView4);

        btnSumar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String num1 = Number1.getText().toString();
                String num2 = Number2.getText().toString();

                if (!num1.isEmpty() && !num2.isEmpty()) {
                    int resultado = Integer.parseInt(num1) + Integer.parseInt(num2);
                    Resultado.setText("Resultado: " + resultado);
                } else {
                    Resultado.setText("Por favor, ingrese ambos números.");
                }
            }
        });
    }
}