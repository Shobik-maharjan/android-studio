package np.edu.kathford.customlistview;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView categoryListView;
    private ArrayList<CategoryModel> categoryModels;
    private CustomAdapter customAdapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        categoryListView = findViewById(R.id.categoryListView);
        initData();

        customAdapter = new CustomAdapter(MainActivity.this, categoryModels);

        categoryListView.setAdapter(customAdapter);

        categoryListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                System.out.println("selected index"+position);
                CategoryModel categoryModel = categoryModels.get(position);
                //initially fragment initialize
                //pass bundle and pass categoryModel
                Toast.makeText(MainActivity.this, categoryModel.getCategoryName(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    //source of data
    private void initData(){
        categoryModels = new ArrayList<>();

        CategoryModel categoryModel = new CategoryModel("Jeans","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS75ebrwvgVW5Ks_oLfCbG8Httf3_9g-Ynl_Q&usqp=CAU");
        categoryModels.add(categoryModel);

        categoryModel = new CategoryModel("Shirts","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS75ebrwvgVW5Ks_oLfCbG8Httf3_9g-Ynl_Q&usqp=CAU");
        categoryModels.add(categoryModel);

        categoryModel = new CategoryModel("Suits","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS75ebrwvgVW5Ks_oLfCbG8Httf3_9g-Ynl_Q&usqp=CAU");
        categoryModels.add(categoryModel);

        categoryModel = new CategoryModel("Jackets","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS75ebrwvgVW5Ks_oLfCbG8Httf3_9g-Ynl_Q&usqp=CAU");
        categoryModels.add(categoryModel);

        categoryModel = new CategoryModel("Shirts","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS75ebrwvgVW5Ks_oLfCbG8Httf3_9g-Ynl_Q&usqp=CAU");
        categoryModels.add(categoryModel);

        categoryModel = new CategoryModel("Suits","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS75ebrwvgVW5Ks_oLfCbG8Httf3_9g-Ynl_Q&usqp=CAU");
        categoryModels.add(categoryModel);

        categoryModel = new CategoryModel("Jackets","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS75ebrwvgVW5Ks_oLfCbG8Httf3_9g-Ynl_Q&usqp=CAU");
        categoryModels.add(categoryModel);

    }
}
