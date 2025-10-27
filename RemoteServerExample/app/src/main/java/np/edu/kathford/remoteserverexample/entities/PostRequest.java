package np.edu.kathford.remoteserverexample.entities;

public class PostRequest {
    private String title;
    private String body;
    private String userId;

    public String getTitle() {
        return title;
    }

    public PostRequest setTitle(String title) {
        this.title = title;
        return this;
    }

    public String getBody() {
        return body;
    }

    public PostRequest setBody(String body) {
        this.body = body;
        return this;
    }

    public String getUserId() {
        return userId;
    }

    public PostRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
}
