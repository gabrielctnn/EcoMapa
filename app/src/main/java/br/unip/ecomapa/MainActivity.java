package br.unip.ecomapa;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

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

        RecyclerView rvPontos = findViewById(R.id.rvPontos);
        rvPontos.setLayoutManager(new LinearLayoutManager(this));

        List<Ponto> listaDePontos = new ArrayList<>();
        listaDePontos.add(new Ponto("Ponto Reciclável", "0,0 km - Aberto agora"));
        listaDePontos.add(new Ponto("Ponto Reciclável", "0,0 km - Aberto agora"));

        PontoAdapter adapter = new PontoAdapter(listaDePontos);
        rvPontos.setAdapter(adapter);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);

        // Garante que o ícone do Mapa comece selecionado
        bottomNavigation.setSelectedItemId(R.id.nav_mapa);

        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_perfil) {
                Intent intent = new Intent(MainActivity.this, PerfilActivity.class);
                startActivity(intent);
                overridePendingTransition(0, 0);
                return true;
            }
            return false;
        });
                bottomNavigation.setOnItemSelectedListener(item -> {
                    int id = item.getItemId();

                    // ADICIONE ESTE BLOCO ABAIXO:
                    if (id == R.id.nav_eventos) {
                        startActivity(new Intent(MainActivity.this, EventosActivity.class));
                        overridePendingTransition(0, 0); // Remove a animação de transição
                        return true;
                    }
                    // FIM DO BLOCO PARA ADICIONAR

                    else if (id == R.id.nav_perfil) {
                        Intent intent = new Intent(MainActivity.this, PerfilActivity.class);
                        startActivity(intent);
                        overridePendingTransition(0, 0);
                        return true;
                    }
                    return false;
                }
        );
    }
}