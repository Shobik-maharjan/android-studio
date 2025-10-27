package np.edu.kathford.workingwithresources;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

public class WorkingWithResourceActivity extends AppCompatActivity {

    private Spinner itemSpinner;
    private LinearLayout linearLayout;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // find view by id from layout
        setContentView(R.layout.activity_resource_example);
        itemSpinner = findViewById(R.id.itemSpinner);
        linearLayout = findViewById(R.id.linearLayout);

        // get resource file from res folder
        Drawable drawable = ResourcesCompat.getDrawable(getResources(),R.drawable.background,null);

        // setting drawable to linearLayour as a background
        String[] items = getResources().getStringArray(R.array.items);

        linearLayout.setBackground(drawable);

        // defining array adapter for spinner
        ArrayAdapter arrayAdapter = new ArrayAdapter(this,android.R.layout.simple_list_item_1,items);

        // setting array adapter to spinner
        itemSpinner.setAdapter(arrayAdapter);
    }
}
