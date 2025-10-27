package np.edu.kathford.passingactivity1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
private TextView SecondTextView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activty_second);
        SecondTextView=findViewById(R.id.secondTextView);

        Intent i=getIntent();
        String name=i.getStringExtra("name");
        String address=i.getStringExtra("address");
        String age=i.getStringExtra("age");
        String gender=i.getStringExtra("gender");

        SecondTextView.setText("Name: " + name +"\n"+"Address:" + address +"\n"+"Age:"+ age + "\n"
                +"Gender:"+ gender);

    }
}
