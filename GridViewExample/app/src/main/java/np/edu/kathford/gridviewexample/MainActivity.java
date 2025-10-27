package np.edu.kathford.gridviewexample;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.GridView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private GridView gridView;
    private String[] data = {"Item 1", "Item 2", "Item 3", "Item 4", "Item 5"};


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        gridView = findViewById(R.id.gridView);

        ArrayAdapter<String> adapter = new ArrayAdapter(MainActivity.this, R.layout.item_gridview, data);

        gridView.setAdapter(adapter);
    }
}
