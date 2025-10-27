package np.edu.kathford.customadapterwithgridview;

import android.graphics.Movie;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
public class MainActivity extends AppCompatActivity {
    private GridView movieGridView;
    private ArrayList<MovieModel> movieModels;
    private MovieAdapter movieAdapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        movieGridView = findViewById(R.id.movieGridView);

        initData();

        //create object of movie adapter and pass data to adapter
        movieAdapter = new MovieAdapter(MainActivity.this, movieModels);
        movieGridView.setAdapter(movieAdapter);

        movieGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                MovieModel movieModel = movieModels.get(position);
                Toast.makeText(MainActivity.this, "clicked"+movieModel.getMovieName(), Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void initData() {
        movieModels = new ArrayList<>();

        MovieModel movieModel = new MovieModel("https://www.iposters.co.uk/media/catalog/product/0/5/0524BE_3.jpg?store=default&image-type=image",
                "Beauty and Beast");
        movieModels.add(movieModel);

        movieModel = new MovieModel("https://i2.wp.com/raisingwhasians.com/wp-content/uploads/2015/06/Ant-Man-Avengers-movie-poster.jpg",
                "Ant Man");
        movieModels.add(movieModel);

        movieModel = new MovieModel("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTfAQlORY5zceggMbf-oGO7p4rVgxeb25zI5w&usqp=CAU",
                "Dora");
        movieModels.add(movieModel);

        movieModel = new MovieModel("https://www.iposters.co.uk/media/catalog/product/0/5/0524BE_3.jpg?store=default&image-type=image",
                "Beauty and Beast");
        movieModels.add(movieModel);

        movieModel = new MovieModel("https://i2.wp.com/raisingwhasians.com/wp-content/uploads/2015/06/Ant-Man-Avengers-movie-poster.jpg",
                "Ant Man");
        movieModels.add(movieModel);

        movieModel = new MovieModel("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTfAQlORY5zceggMbf-oGO7p4rVgxeb25zI5w&usqp=CAU",
                "Dora");
        movieModels.add(movieModel);

        movieModel = new MovieModel("https://www.iposters.co.uk/media/catalog/product/0/5/0524BE_3.jpg?store=default&image-type=image",
                "Beauty and Beast");
        movieModels.add(movieModel);

        movieModel = new MovieModel("https://i2.wp.com/raisingwhasians.com/wp-content/uploads/2015/06/Ant-Man-Avengers-movie-poster.jpg",
                "Ant Man");
        movieModels.add(movieModel);

        movieModel = new MovieModel("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTfAQlORY5zceggMbf-oGO7p4rVgxeb25zI5w&usqp=CAU",
                "Dora");
        movieModels.add(movieModel);
    }
}
