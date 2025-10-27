package np.edu.kathford.simpleinterest;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        OnClick();
    }
    EditText amt,rate,time;
    Button btn;
    TextView txt1,txt2;
    public void OnClick(){
        amt=(EditText) findViewById(R.id.amt);
        rate=(EditText) findViewById(R.id.rate);
        time=(EditText)findViewById(R.id.time);
        btn=(Button) findViewById(R.id.btn);
        txt1=(TextView) findViewById(R.id.txt1);
        txt2=(TextView) findViewById(R.id.txt2);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int principal=Integer.parseInt(amt.getText().toString());
                int year=Integer.parseInt(time.getText().toString());
                int percent=Integer.parseInt(rate.getText().toString());
                int interest;
                interest=(principal*year*percent)/100;
                int totalAmt=principal+interest;

                txt1.setText("Total Interest is:"+String.valueOf(interest));
                txt2.setText("Total Amount is:"+String.valueOf(totalAmt));

            }
        });
    }
}
