package np.edu.kathford.passingactivity1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class FirstActivity extends AppCompatActivity {
    private EditText NameEditText,AddressEditText,AgeEditText;
    private Button SubmitButton;
    private RadioButton MaleRadioButton,FemaleRadioButton,OtherRadioButton;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);

        NameEditText=findViewById(R.id.nameEditText);
        AddressEditText= findViewById(R.id.addressEditText);
        AgeEditText=findViewById(R.id.ageEditText);
        SubmitButton=findViewById(R.id.submitButton);
        MaleRadioButton=findViewById(R.id.maleRadioButton);
        FemaleRadioButton=findViewById(R.id.femaleRadioButton);
        OtherRadioButton=findViewById(R.id.otherRadioButton);

        SubmitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //getting data from edittext
                String name=NameEditText.getText().toString().trim();
                String address=AddressEditText.getText().toString().trim();
                String age=AgeEditText.getText().toString().trim();

                //getting data from radio button
                String gender="";
                if(MaleRadioButton.isChecked()){
                    gender="Male";
                } else if(FemaleRadioButton.isChecked()){
                    gender="female";
                }else {
                gender="other";
                }

                Intent i = new Intent(FirstActivity.this, SecondActivity.class);
                i.putExtra("name", name);
                i.putExtra("address", address);
                i.putExtra("age", age);
                i.putExtra("gender", gender);
                startActivity(i);

            }
            }
        );
    }
}
