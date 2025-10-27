package np.edu.kathford.recyclerviewexample;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private ArrayList<ProductModel> productModelArrayList;
    public ProductAdapter(ArrayList<ProductModel> productModelArrayList){
        this.productModelArrayList = productModelArrayList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view =  layoutInflater.inflate(R.layout.item_product,parent,false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        ProductModel productModel = productModelArrayList.get(position);

        holder.productNameTextView.setText(productModel.getProductName());
        holder.productDescTextView.setText((productModel.getProductDescription()));
        holder.productPriceTextView.setText("NPR " + productModel.getProductPrice());

        Picasso.get().load(productModel.getImageUrl()).into(holder.productImageView);
        holder.addToCartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
    }

    @Override
    public int getItemCount() {
        return productModelArrayList.size();
    }

    public class ProductViewHolder extends RecyclerView.ViewHolder{
        ImageView productImageView;
        TextView productNameTextView, productDescTextView,productPriceTextView;
        Button addToCartButton;
        public ProductViewHolder(@NonNull View itemView){
            super(itemView);

            productImageView = itemView.findViewById(R.id.productImageView);
            productDescTextView = itemView.findViewById(R.id.descriptionTextView);
            productNameTextView = itemView.findViewById(R.id.titleTextView);
            productPriceTextView = itemView.findViewById(R.id.priceTextView);
            addToCartButton = itemView.findViewById(R.id.addCartButton);

        }
    }
}
