package com.example.discountcalculatorbasic;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvOutput, tvDiscount;
    EditText etValue, etDiscount;
    Button btnCalculate, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Toolbar myToolbar = findViewById(R.id.my_toolbar);
        setSupportActionBar(myToolbar);

        tvOutput = findViewById(R.id.tvOutput);
        tvDiscount = findViewById(R.id.tvDiscount);
        etDiscount = findViewById(R.id.etDiscount);
        etValue = findViewById(R.id.etValue);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);

        // Calculate button action
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String valueInput = etValue.getText().toString().trim();
                    String discountInput = etDiscount.getText().toString().trim();

                    if (valueInput.isEmpty() || discountInput.isEmpty()) {
                        Toast.makeText(MainActivity.this, "Please enter both value and discount!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    double value = Double.parseDouble(valueInput);
                    double discount = Double.parseDouble(discountInput);

                    if (discount > 100 || discount < 0) {
                        Toast.makeText(getApplicationContext(), "Discount must be between 0 and 100!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    double result = value - (value * discount / 100.0);

                    tvOutput.setText(String.format("%.2f", result));
                    tvDiscount.setText(discount + "%");

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Invalid input! Please enter numbers only.", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "An error occurred. Please try again.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Reset button
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etValue.setText("");
                etDiscount.setText("");
                tvOutput.setText("0.00");
                tvDiscount.setText("0%");
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int selected = item.getItemId();


        if (selected == R.id.about) {
            Toast.makeText(this, "about clicked", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, AboutActivity.class);
            startActivity(intent);
            return true;

        }else if (selected == R.id.settings) {
            Toast.makeText(this, "settings clicked", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }


}