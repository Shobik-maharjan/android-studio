package np.edu.kathford.remoteserverexample;

import java.util.ArrayList;

import np.edu.kathford.remoteserverexample.entities.PostRequest;
import np.edu.kathford.remoteserverexample.entities.PostResponse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface APIService {
    @POST("posts")
    Call<PostResponse> submitPost(@Body PostRequest postRequest);

    @GET("posts")
    Call<ArrayList<PostRequest>> getAllPosts();
}

