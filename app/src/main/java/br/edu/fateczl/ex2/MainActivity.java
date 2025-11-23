package br.edu.fateczl.ex2;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etA;
    private EditText etB;
    private EditText etC;
    private TextView tvResD;
    private TextView tvResR1;
    private TextView tvResR2;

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

        etA = findViewById(R.id.etA);
        etA.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        etC = findViewById(R.id.etC);
        etC.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        etB = findViewById(R.id.etB);
        etB.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        Button btnCalc = findViewById(R.id.btnCalc);
        tvResD = findViewById(R.id.tvResDelta);
        tvResD.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        tvResR1 = findViewById(R.id.tvResR1);
        tvResR1.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        tvResR2 = findViewById(R.id.tvResR2);
        tvResR2.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

        btnCalc.setOnClickListener(click -> validarEntradas());
    }

    private void validarEntradas() {
        boolean valid = validarCampos();
        if (valid) {
            calc();
        }
    }

    private boolean validarCampos() {
        if (etA.getText().toString().isEmpty()) {
            Toast.makeText(this,
                    R.string.preencher_a,
                    Toast.LENGTH_LONG).show();
            Log.e("a_vazio",
                    getString(R.string.preencher_a));
            etA.requestFocus();
            return false;
        }
        if (etB.getText().toString().isEmpty()) {
            Toast.makeText(this,
                    R.string.preencher_b,
                    Toast.LENGTH_LONG).show();
            Log.e("b_vazio",
                    getString(R.string.preencher_b));
            etB.requestFocus();
            return false;
        }
        if (etC.getText().toString().isEmpty()) {
            Toast.makeText(this,
                    R.string.preencher_c,
                    Toast.LENGTH_LONG).show();
            Log.e("tempo_vazio",
                    getString(R.string.preencher_c));
            etC.requestFocus();
            return false;
        }
        return true;
    }

    private void calc() {
        Controle ctrl = new Controle();

        double a = Double.parseDouble(etA.getText().toString());
        double b = Double.parseDouble(etB.getText().toString());
        double c = Double.parseDouble(etC.getText().toString());

        if (a == 0) {
            tvResD.setText(R.string.equacaoNao2Grau);
            etA.setText("");
            etA.requestFocus();
            return;
        }

        double delta = ctrl.eqBhaskara(a, b, c);

        double root1 = 0;
        double root2 = 0;
        if (delta >= 0) {
            root1 = ctrl.root1(a, b, delta);
            if (delta > 0) {
                root2 = ctrl.root2(a, b, delta);
            }
        }

        String bufferD = getString(R.string.delta) + delta;
        tvResD.setText(bufferD);

        String bufferR1 = getString(R.string.r1) + root1;
        tvResR1.setText(bufferR1);

        String bufferR2 = getString(R.string.r2) + root2;
        tvResR2.setText(bufferR2);

        limpaCampos();
    }

    private void limpaCampos() {
        etA.setText("");
        etB.setText("");
        etC.setText("");
        etA.requestFocus();
    }

}