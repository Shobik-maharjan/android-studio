package np.edu.kathford.customadapterwithgridview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class MovieAdapter extends ArrayAdapter<MovieModel> {
    private ArrayList<MovieModel>movieModels;

    public MovieAdapter(@NonNull Context context, ArrayList<MovieModel> movieModels){
        super(context, R.layout.item_movie,movieModels);
        this.movieModels = movieModels;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.item_movie,parent,false);

        ImageView movieImageView = view.findViewById(R.id.movieImageView);
        TextView movieNameTextView = view.findViewById(R.id.movieNameTextView);

        MovieModel movieModel = movieModels.get(position);
        movieNameTextView.setText(movieModel.getMovieName());

        Picasso.get().load(movieModel.getImageUrl()).into(movieImageView);
        return view;
    }
}
