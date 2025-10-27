package np.edu.kathford.signuoform;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class SignupActivity extends Activity {

    private EditText fullNameEditText;
    private EditText addressEditText;
    private EditText mobileNumberEditText;
    private Button signupButton;
    private TextView resultTextView;
    private RadioGroup genderRadioGroup;
    private Spinner countrySpinner;

    private String TAG = SignupActivity.class.getCanonicalName();
    private String selectedGenderValue;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        initViews();

        buttonClickListener();

        genderRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int checkedId) {

                RadioButton radioButton = (RadioButton) findViewById(checkedId);
                selectedGenderValue = radioButton.getText().toString().trim();
                Log.i(TAG, selectedGenderValue);
            }
        });
    }
    private void initViews() {
            fullNameEditText = findViewById(R.id.fullNameEditText);
            addressEditText = findViewById(R.id.addressEditText);
            mobileNumberEditText = findViewById(R.id.mobileEditText);
            genderRadioGroup = findViewById(R.id.genderRadioGroup);
            countrySpinner = findViewById(R.id.countrySpinner);
            signupButton = findViewById(R.id.signupButton);
            resultTextView = findViewById(R.id.resultTextView);
        }

        private void buttonClickListener() {
            signupButton.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    String fullName = fullNameEditText.getText().toString().trim();
                    String address = addressEditText.getText().toString().trim();
                    String mobileNumber = mobileNumberEditText.getText().toString().trim();
                    String country = countrySpinner.getSelectedItem().toString();

                    Log.i(TAG,country);

                    resultTextView.setText("Full Name: "+fullName+ "\n"+" Address: "+address +"\n"+
                            "Mobile Number: "+ mobileNumber +"\n"+ " Gender: " + selectedGenderValue);

//                    int checkedRadioButtonId = genderRadioGroup.getCheckedRadioButtonId();
//                    RadioButton genderRadioButton = findViewById(checkedRadioButtonId);
//                    String genderValue = genderRadioButton.getText().toString().trim();

//                    Log.i(TAG, selectedGenderValue);


                    if (fullName != null && !fullName.isEmpty()) {
                        if (fullName.length() >= 3) {
                            if (address!= null && !address.isEmpty()){
                                if (mobileNumber != null && !mobileNumber.isEmpty()) {
                                Toast.makeText(SignupActivity.this, "Form validation success",Toast.LENGTH_LONG).show();
                                } else {
                                    mobileNumberEditText.setError("Mobile number field is empty");
                                }
                            }else{
                                addressEditText.setError("Address field is empty");
                            }
                        } else {
                            fullNameEditText.setError("Invalid full name");
                        }
                    } else {
                        fullNameEditText.setError("Full name field is empty");
                    }
                }
            });
        }
    }


