package org.gabsy.carrosselacme;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView txtFoto;
    ImageView imgFotos;

    Button btnPrimeiro, btnAnterior, btnProximo, btnUltimo;

    private int[] images = {
            R.drawable.foto1,
            R.drawable.foto2,
            R.drawable.foto3,
            R.drawable.foto4,
            R.drawable.foto5,
            R.drawable.foto6,
            R.drawable.foto7,
            R.drawable.foto8,
            R.drawable.foto9,
            R.drawable.foto10
    };

    private String[] textos = {
            "FOTO 1 - A",
            "FOTO 1 - B",
            "FOTO 1 - C",
            "FOTO 1 - D",
            "FOTO 1 - E",
            "FOTO 1 - F",
            "FOTO 1 - G",
            "FOTO 1 - H",
            "FOTO 1 - I",
            "FOTO 1 - J"
    };

    private int indice = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtFoto = (TextView) findViewById(R.id.txtFoto);

        imgFotos = (ImageView) findViewById(R.id.imgFotos);

        btnPrimeiro = (Button) findViewById(R.id.btnPrimeiro);
        btnAnterior = (Button) findViewById(R.id.btnAnterior);
        btnProximo = (Button) findViewById(R.id.btnProximo);
        btnUltimo = (Button) findViewById(R.id.btnUltimo);

        atualizarImagem();

        btnPrimeiro.setOnClickListener(v -> {
            indice = 0;
            atualizarImagem();
        });

        btnAnterior.setOnClickListener(V -> {
            if(indice > 0){
                indice--;
            } else{
                indice = images.length - 1;
            }
            atualizarImagem();
        });

        btnProximo.setOnClickListener(V ->{
            if(indice < images.length - 1){
                indice++;
            } else{
                indice = 0;
            }
            atualizarImagem();
        });

        btnUltimo.setOnClickListener(V ->{
            indice = images.length - 1;
            atualizarImagem();
        });
    }

    private void atualizarImagem(){
        imgFotos.setImageResource(images[indice]);
        txtFoto.setText(textos[indice]);
    }
}