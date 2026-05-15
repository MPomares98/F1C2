package com.example.f1c2;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnCamara, btnMusica, btnConfig, btnGaleria;
    private TextView tvResultado;

    private View vistaPresionada;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        btnCamara = findViewById(R.id.btnCamara);
        btnMusica = findViewById(R.id.btnMusica);
        btnConfig = findViewById(R.id.btnConfig);
        btnGaleria = findViewById(R.id.btnGaleria);
        tvResultado = findViewById(R.id.tvResultado);

        registerForContextMenu(btnCamara);
        registerForContextMenu(btnMusica);
        registerForContextMenu(btnConfig);
        registerForContextMenu(btnGaleria);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        vistaPresionada = v;

        getMenuInflater().inflate(R.menu.menu, menu);

        Button b = (Button) v;
        menu.setHeaderTitle("Opciones de " + b.getText().toString());
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Button botonActual = (Button) vistaPresionada;
        String nombreBoton = botonActual.getText().toString();

        int id = item.getItemId();

        if (id == R.id.opc_abrir) {
            Toast.makeText(this, "Abriendo " + nombreBoton + "...", Toast.LENGTH_SHORT).show();
            tvResultado.setText("Acción: Abrir " + nombreBoton);
            return true;
        }
        else if (id == R.id.opc_editar) {
            botonActual.setText(nombreBoton + " (Editado)");
            tvResultado.setText("Editar " + nombreBoton);
            return true;
        }
        else if (id == R.id.opc_desactivar) {
            botonActual.setEnabled(false);
            tvResultado.setText("Desactivar " + nombreBoton);
            return true;
        }
        else if (id == R.id.opc_info) {
            mostrarDialogoInfo(nombreBoton);
            tvResultado.setText("Información de " + nombreBoton);
            return true;
        }

        return super.onContextItemSelected(item);
    }

    private void mostrarDialogoInfo(String nombre) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Información de Herramienta");
        builder.setMessage("Herramienta: " + nombre + "\nEstado: Activa");
        builder.setPositiveButton("Aceptar", null);
        builder.create().show();
    }
}