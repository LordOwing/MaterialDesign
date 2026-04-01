package com.example.materialdesign;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.view.View;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText titleInput;
    private FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EdgeToEdge.enable(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_coordinator_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        titleInput = findViewById(R.id.titleInput);
        fab = findViewById(R.id.fab_title);

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(titleInput.length()>0){
                    String title = titleInput.getText().toString();


                    Snackbar.make(view, "Zapisano " + title + "!", Snackbar.LENGTH_LONG)
                            .setAction("COFNIJ", new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {

                                    titleInput.setText("");
                                }
                            })
                            .show();
                    titleInput.setError(null);
                }else{
                    titleInput.setError("Tytuł nie może być pusty!");
                }

            }
        });
    }
}