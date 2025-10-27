package np.edu.kathford.passingdatatoactivity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class FirstActivity extends AppCompatActivity {

    private EditText userNameEditText;
    private Button submitButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);

        userNameEditText = findViewById(R.id.userNameEditText);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = userNameEditText.getText().toString().trim();

                if (!username.isEmpty()){
                    Intent intent = new Intent(FirstActivity.this, SecondActivity.class);
                    intent.putExtra("username",username);
                    startActivity(intent);

                }else{
                    userNameEditText.setError("Username is empty");
                    Toast.makeText(FirstActivity.this,"Username is empty",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
