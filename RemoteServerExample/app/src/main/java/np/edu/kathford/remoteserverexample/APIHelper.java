package np.edu.kathford.remoteserverexample;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class APIHelper {

    static private Retrofit retrofit = null;
    static private String BASE_URL = "https://jsonplaceholder.typicode.com/";
    static public Retrofit getInstance(){
        if(retrofit == null){
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}
