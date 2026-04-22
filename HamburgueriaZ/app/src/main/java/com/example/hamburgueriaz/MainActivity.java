package com.example.hamburgueriaz;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int quantidade = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText nomeCliente = findViewById(R.id.nome_cliente);
        CheckBox bacon = findViewById(R.id.adicional_bacon);
        CheckBox queijo = findViewById(R.id.adicional_queijo);
        CheckBox onion = findViewById(R.id.adicional_onionrings);

        TextView quantidadeText = findViewById(R.id.quantidade_escolhida);
        TextView precoTotal = findViewById(R.id.preco_total);
        TextView resumoPedido = findViewById(R.id.resumopedido);

        Button btnMais = findViewById(R.id.adicionar_quantidade);
        Button btnMenos = findViewById(R.id.subtrair_quantidade);
        Button btnEnviar = findViewById(R.id.enviar_pedido);

        btnMais.setOnClickListener(v -> {
            quantidade++;
            quantidadeText.setText(String.valueOf(quantidade));
            atualizarPreco(precoTotal, bacon, queijo, onion);
        });

        btnMenos.setOnClickListener(v -> {
            if (quantidade > 0) {
                quantidade--;
                quantidadeText.setText(String.valueOf(quantidade));
                atualizarPreco(precoTotal, bacon, queijo, onion);
            }
        });

        btnEnviar.setOnClickListener(v -> {
            int preco = calcularPreco(bacon, queijo, onion);

            String resumo =
                    "Nome do cliente: " + nomeCliente.getText().toString() + "\n" +
                            "Tem Bacon? " + (bacon.isChecked() ? "Sim" : "Não") + "\n" +
                            "Tem Queijo? " + (queijo.isChecked() ? "Sim" : "Não") + "\n" +
                            "Tem Onion Rings? " + (onion.isChecked() ? "Sim" : "Não") + "\n" +
                            "Quantidade: " + quantidade + "\n" +
                            "Preço final: R$ " + preco;

            resumoPedido.setText(resumo);

            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra(Intent.EXTRA_SUBJECT,
                    "Pedido de " + nomeCliente.getText().toString());
            intent.putExtra(Intent.EXTRA_TEXT, resumo);

            startActivity(intent);
        });
    }

    private void atualizarPreco(TextView precoTotal,
                                CheckBox bacon,
                                CheckBox queijo,
                                CheckBox onion) {
        int preco = calcularPreco(bacon, queijo, onion);
        precoTotal.setText("Preço Total: R$ " + preco);
    }

    private int calcularPreco(CheckBox bacon,
                              CheckBox queijo,
                              CheckBox onion) {
        int precoBase = 20;
        int total = precoBase * quantidade;

        if (bacon.isChecked()) total += 2 * quantidade;
        if (queijo.isChecked()) total += 2 * quantidade;
        if (onion.isChecked()) total += 3 * quantidade;

        return total;
    }
}
