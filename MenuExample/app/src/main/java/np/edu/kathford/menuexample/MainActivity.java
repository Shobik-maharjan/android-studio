package np.edu.kathford.menuexample;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView paragraphTextView;
    private Button popupMenuButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        paragraphTextView = findViewById(R.id.paragraphTextView);
        popupMenuButton = findViewById(R.id.popUpMenuButton);

        registerForContextMenu(paragraphTextView);

        popupMenuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                PopupMenu popupMenu = new PopupMenu(MainActivity.this,v);
                popupMenu.inflate(R.menu.popup_menu);
                popupMenu.show();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.options_menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){

            case R.id.notification:
                Toast.makeText(this,"Clicked Notification", Toast.LENGTH_LONG).show();
                break;

            case R.id.setting:
                Toast.makeText(this, "Clicked Setting", Toast.LENGTH_SHORT).show();
                break;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.context_menu,menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()){
            case R.id.copy:
                Toast.makeText(this, "Clicked Copy", Toast.LENGTH_SHORT).show();
                break;
            case R.id.cut:
                Toast.makeText(this, "Clicked cut", Toast.LENGTH_SHORT).show();
                break;
            case R.id.selectAll:
                Toast.makeText(this, "Selected All", Toast.LENGTH_SHORT).show();
                break;
        }
        return super.onContextItemSelected(item);
    }
}