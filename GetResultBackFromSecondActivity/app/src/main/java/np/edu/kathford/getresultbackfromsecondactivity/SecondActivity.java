package np.edu.kathford.getresultbackfromsecondactivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity implements View.OnClickListener{

    private EditText userNameEditText;
    private Button previousButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        userNameEditText = findViewById(R.id.userNameEditText);
        previousButton = findViewById(R.id.previousButton);

        previousButton.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        String username = userNameEditText.getText().toString().trim();

        if (!username.isEmpty()){
            Intent intent = getIntent();
            intent.putExtra("username",username);
            setResult(100,intent);
            finish();
        }else{
            Toast.makeText(this, "Invalid username", Toast.LENGTH_SHORT).show();
        }
    }
}
