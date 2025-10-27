package np.edu.kathford.jsonparseexample;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    private final String jsonResponse = "{\n" +
            "\t\"userId\": 1,\n" +
            "\t\"id\": 1,\n" +
            "\t\"title\": \"delectus aut autem\",\n" +
            "\t\"completed\": false\n" +
            "}";

    private final String jsonArrayResponse = "[{\n" +
            "\t\t\"userId\": 1,\n" +
            "\t\t\"id\": 1,\n" +
            "\t\t\"title\": \"delectus aut autem\",\n" +
            "\t\t\"completed\": false\n" +
            "\t},\n" +
            "\t{\n" +
            "\t\t\"userId\": 1,\n" +
            "\t\t\"id\": 2,\n" +
            "\t\t\"title\": \"quis ut nam facilis et officia qui\",\n" +
            "\t\t\"completed\": false\n" +
            "\t}\n" +
            "]";

    private TextView parsedJsonTextView;


    private StringBuilder stringBuilder;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        parsedJsonTextView = findViewById(R.id.parsedJsonTextView);
        try {
            JSONObject jsonObject = new JSONObject(jsonResponse);
            int userId = jsonObject.getInt("userId");
            int id = jsonObject.getInt("id");
            String title = jsonObject.getString("title");
            boolean isCompleted = jsonObject.getBoolean("completed");

            parsedJsonTextView.setText("" + userId + " " + id + " " + title + " " + isCompleted);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }


        try {
            stringBuilder = new StringBuilder();
            JSONArray jsonArray = new JSONArray(jsonArrayResponse);


            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                int userId = jsonObject.getInt("userId");
                int id = jsonObject.getInt("id");
                String title = jsonObject.getString("title");
                boolean isCompleted = jsonObject.getBoolean("completed");
                stringBuilder.append("" + userId + " " + id + " " + title + " " + isCompleted + " \n");

            }

        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        parsedJsonTextView.setText(stringBuilder.toString());
    }
}
