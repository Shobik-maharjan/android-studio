package np.edu.kathford.remoteserverexample;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import np.edu.kathford.remoteserverexample.entities.PostRequest;
import np.edu.kathford.remoteserverexample.entities.PostResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class MainActivity extends AppCompatActivity {

    private EditText titleEditText, bodyEditText;
    private Button submitButton;
    private Retrofit retrofit;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        titleEditText = findViewById(R.id.titleEditText);
        bodyEditText = findViewById(R.id.bodyEditText);
        submitButton = findViewById(R.id.submitButton);
        retrofit= APIHelper.getInstance();

        APIService apiService=retrofit.create(APIService.class);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String title = titleEditText.getText().toString().trim();
                String body = bodyEditText.getText().toString().trim();

                if (!title.isEmpty() || !body.isEmpty()) {
                    //call your api here
                    PostRequest postRequest=new PostRequest().setTitle(title).setBody(body).setUserId(String.valueOf(1));
                    Call<PostResponse> call=apiService.submitPost(postRequest);

                    call.enqueue(new Callback<PostResponse>() {
                        public void onResponse(Call<PostResponse>call, Response<PostResponse>response){
                            if(response.code()==201){
                                System.out.println("response"+response.body());
                                Toast.makeText(MainActivity.this, "Created post"
                                                +response.body().getId(),
                                        Toast.LENGTH_SHORT).show();
                            }
                        }

                        public void onFailure(Call<PostResponse>call,Throwable t){
                            Toast.makeText(MainActivity.this, t.getMessage(),
                                    Toast.LENGTH_SHORT).show();
                        }

                    });

                } else {
                    Toast.makeText(MainActivity.this,
                            "All fields are requried!",
                            Toast.LENGTH_SHORT).show();

                }

            }
        });
    }
}