package np.edu.kathford.customadapterwithgridview;

public class MovieModel {
    private String imageUrl;
    private String movieName;

    public MovieModel(String imageUrl, String movieName) {
        this.imageUrl = imageUrl;
        this.movieName = movieName;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public void setImageUrl(String imageUrl){
        this.imageUrl = imageUrl;
    }
}
