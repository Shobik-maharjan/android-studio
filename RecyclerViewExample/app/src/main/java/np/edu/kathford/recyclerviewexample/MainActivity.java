package np.edu.kathford.recyclerviewexample;

import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<ProductModel> productModelArrayList;
    private RecyclerView productRecyclerView;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        productRecyclerView = findViewById(R.id.productRecyclerView);
        initData();
        //create object of product adapter
        ProductAdapter productAdapter = new ProductAdapter(productModelArrayList);
        //create object of layout manager
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity.this,
                LinearLayoutManager.VERTICAL,false);
        //set layout to layout manager
        productRecyclerView.setLayoutManager(linearLayoutManager);
        //set adapter to recyclerview
        productRecyclerView.setAdapter(productAdapter);
    }

    private void initData(){
        productModelArrayList = new ArrayList<>();
        ProductModel productModel = new ProductModel("Converse","Loreum ipsum",
                2000.00,R.drawable.sample);
        productModelArrayList.add(productModel);

        productModel = new ProductModel("Caliber","Loreum ipsum",
                3000.00,R.drawable.sample);
        productModelArrayList.add(productModel);

        productModel = new ProductModel("Nike","Loreum ipsum",
                3500.00,R.drawable.sample);
        productModelArrayList.add(productModel);

        productModel = new ProductModel("Goldstar","Loreum ipsum",
                1500.00,R.drawable.sample);
        productModelArrayList.add(productModel);

        productModel = new ProductModel("Adidas","Loreum ipsum",
                4000.00,R.drawable.sample);
        productModelArrayList.add(productModel);

        productModel = new ProductModel("Converse","Loreum ipsum",
                2000.00,R.drawable.sample);
        productModelArrayList.add(productModel);

        productModel = new ProductModel("Caliber","Loreum ipsum",
                3000.00,R.drawable.sample);
        productModelArrayList.add(productModel);

        productModel = new ProductModel("Nike","Loreum ipsum",
                3500.00,R.drawable.sample);
        productModelArrayList.add(productModel);

        productModel = new ProductModel("Goldstar","Loreum ipsum",
                1500.00,R.drawable.sample);
        productModelArrayList.add(productModel);

        productModel = new ProductModel("Adidas","Loreum ipsum",
                4000.00,R.drawable.sample);
        productModelArrayList.add(productModel);
    }
}
