package np.edu.kathford.settingdialogcontent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button calculateButton;
    private Button cancelButton;
    private EditText firstNumberEditText;
    private EditText secondNumberEditText;
    private TextView resultTextView;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        calculateButton = findViewById(R.id.calculateButton);
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);

                builder.setCancelable(false);
                LayoutInflater inflater = getLayoutInflater();
                View dialogView = inflater.inflate(R.layout.dialog_calculate,null);

                EditText firstNumberEditText = dialogView.findViewById(R.id.firstNumberEditText);
                EditText secondNumberEditText = dialogView.findViewById(R.id.secondNumberEditText);
                Button calculateButton = dialogView.findViewById(R.id.calculateButton);
                Button cancelButton = dialogView.findViewById(R.id.cancelButton);
                TextView resultTextView = dialogView.findViewById(R.id.resultTextView);
                calculateButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String firstNumber = firstNumberEditText.getText().toString();
                        String secondNumber = secondNumberEditText.getText().toString();
                        int result = Integer.parseInt(firstNumber) + Integer.parseInt((secondNumber));
                        resultTextView.setText("The result is : "+ result);
                    }
                });
                builder.setView(dialogView);

                AlertDialog alertDialog = builder.create();
                alertDialog.show();

                cancelButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        alertDialog.dismiss();
                    }
                });
            }
        });
    }
}
