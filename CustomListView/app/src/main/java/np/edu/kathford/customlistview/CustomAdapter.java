package np.edu.kathford.customlistview;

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

public class CustomAdapter extends ArrayAdapter<CategoryModel> {
    private ArrayList<CategoryModel> categoryModels;
    public CustomAdapter(@NonNull Context context, ArrayList<CategoryModel> categoryModels) {
        super(context, R.layout.item_category, categoryModels);
        this.categoryModels = categoryModels;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(getContext());
        View view = inflater.inflate(R.layout.item_category,parent,false);

        ImageView categoryImageView = view.findViewById(R.id.categoryImageView);
        TextView categoryNameTextView = view.findViewById(R.id.categoryNameTextView);

        CategoryModel categoryModel = categoryModels.get(position);

        categoryNameTextView.setText(categoryModel.getCategoryName());
        Picasso.get().load(categoryModel.getImageUrl()).into(categoryImageView);

        return view;
    }
}
