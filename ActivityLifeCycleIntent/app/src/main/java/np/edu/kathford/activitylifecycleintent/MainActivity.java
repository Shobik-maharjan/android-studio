package np.edu.kathford.activitylifecycleintent;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private String TAG = MainActivity.class.getName();
    private Button nextButton;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nextButton = findViewById(R.id.nextButton);
        nextButton.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                startActivity(intent);


            }
        });

        Log.d(TAG, "Inside onCreate() callback method");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "Inside onStart() callback method");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "Inside onResume() callback method");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "Inside onPause() callback method");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "Inside onStop() callback method");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "Inside onRestart() callback method");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "Inside onDestroy() callback method");
    }
}
