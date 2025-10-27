package np.edu.kathford.passingdatatoactivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.w3c.dom.Text;

public class SecondActivity extends AppCompatActivity {

    private TextView greetingTextView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        greetingTextView = findViewById(R.id.greetingTextView);
        Intent intent = getIntent();
        String username = intent.getStringExtra("username");
        greetingTextView.setText("Namaste, " + username);


    }
}
