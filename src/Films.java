public class Films {
    private String title;
    private String genre;
    private String director;
    private String mainActor;
    private int rating;
    private String releaseDate;
    private int duration;

    //getter
    public String getTitle() {
        return title;
    }
    public String getGenre() {
        return genre;
    }
    public String getDirector() {

        return director;
    }
    public String getMainActor() {
        return mainActor;
    }
    public int getRating() {
        return rating;
    }
    public String getReleaseDate() {
        return releaseDate;

    }
    public int getDuration() {
        return duration;
    }
    //setter
    public void setTitle(String title) {
        this.title = title;

    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public void setMainActor(String mainActor) {
        this.mainActor = mainActor;
    }
    public void setRating(int rating) {
        this.rating = rating;

    }
    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;

    }
    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Film{" +
                "title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", director='" + director + '\'' +
                ", mainActor='" + mainActor + '\'' +
                ", rating=" + rating +
                ", releaseDate='" + releaseDate + '\'' +
                ", duration=" + duration +
                '}';
    }


}
