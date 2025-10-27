package np.edu.kathford.sqliteexample;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import np.edu.kathford.sqliteexample.helper.StudentDBHelper;
import np.edu.kathford.sqliteexample.model.StudentModel;

public class MainActivity extends AppCompatActivity {
    private EditText fullNameEditText, addressEditText;
    private Button saveButton;
    private TextView studentInfoTextView;
    private StudentDBHelper studentDBHelper;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        studentDBHelper = new StudentDBHelper(MainActivity.this);

        fullNameEditText = findViewById(R.id.fullNameEditText);
        addressEditText = findViewById(R.id.addressEditText);
        studentInfoTextView = findViewById(R.id.studentInfoTextView);
        saveButton = findViewById(R.id.saveButton);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String fullName = fullNameEditText.getText().toString().trim();
                String address = addressEditText.getText().toString().trim();

                if(!fullName.isEmpty() && !address.isEmpty()){
                    StudentModel studentModel = new Stude   ntModel(fullName, address);
                    long rowId = studentDBHelper.addStudent(studentModel);
                    if(rowId > 0){
                        //handle success part
                        fullNameEditText.setText(null);
                        addressEditText.setText(null);
                        Toast.makeText(MainActivity.this, "Student info added successfully",
                                Toast.LENGTH_SHORT).show();
                    }else{
                        Toast.makeText(MainActivity.this, "Unable to insert student info", 
                                Toast.LENGTH_SHORT).show();
                    }

                }else{
                    Toast.makeText(MainActivity.this, "All field are required",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
