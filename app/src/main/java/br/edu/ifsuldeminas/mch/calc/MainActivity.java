package br.edu.ifsuldeminas.mch.calc;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import de.congrace.exp4j.Calculable;
import de.congrace.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "CALC";

    private TextView textViewResultado;
    private TextView textViewUltimaExpressao;

    private String expressao = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewResultado = findViewById(R.id.textViewResultadoID);
        textViewUltimaExpressao = findViewById(R.id.textViewUltimaExpressaoID);

        configurarBotoes();
    }

    private void configurarBotoes() {

        int[] botoes = {
                R.id.buttonZeroID, R.id.buttonUmID, R.id.buttonDoisID,
                R.id.buttonTresID, R.id.buttonQuatroID, R.id.buttonCincoID,
                R.id.buttonSeisID, R.id.buttonSeteID, R.id.buttonOitoID,
                R.id.buttonNoveID
        };

        // NÚMEROS
        for (int id : botoes) {
            Button b = findViewById(id);
            b.setOnClickListener(v -> adicionarTexto(b.getText().toString()));
        }

        // OPERAÇÕES
        configurarOperador(R.id.buttonSomaID, "+");
        configurarOperador(R.id.buttonSubtracaoID, "-");
        configurarOperador(R.id.buttonMultiplicacaoID, "*");
        configurarOperador(R.id.buttonDivisaoID, "/");

        // VÍRGULA
        findViewById(R.id.buttonVirgulaID).setOnClickListener(v -> adicionarTexto("."));

        // PORCENTAGEM (simples: divide por 100)
        findViewById(R.id.buttonPorcentoID).setOnClickListener(v -> {
            expressao += "/100";
            atualizarTela();
        });

        // RESET (C)
        findViewById(R.id.buttonResetID).setOnClickListener(v -> {
            expressao = "";
            textViewResultado.setText("0");
            textViewUltimaExpressao.setText("");
        });

        // DELETE (D)
        findViewById(R.id.buttonDeleteID).setOnClickListener(v -> {
            if (!expressao.isEmpty()) {
                expressao = expressao.substring(0, expressao.length() - 1);
                atualizarTela();
            }
        });

        // IGUAL
        findViewById(R.id.buttonIgualID).setOnClickListener(v -> calcular());
    }

    private void configurarOperador(int id, String operador) {
        findViewById(id).setOnClickListener(v -> adicionarTexto(operador));
    }

    private void adicionarTexto(String texto) {
        expressao += texto;
        atualizarTela();
    }

    private void atualizarTela() {
        textViewResultado.setText(expressao);
    }

    private void calcular() {
        try {
            Calculable calc = new ExpressionBuilder(expressao).build();
            double resultado = calc.calculate();

            textViewUltimaExpressao.setText(expressao);
            textViewResultado.setText(String.valueOf(resultado));

            expressao = String.valueOf(resultado);

        } catch (Exception e) {
            Log.e(TAG, "Erro: " + e.getMessage());
            textViewResultado.setText("Erro");
        }
    }
}