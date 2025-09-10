public interface FilmsInterface {
    void setTitle(String title);
    void setGenre(String genre);
    void setDirector(String director);
    void setMainActor(String mainActor);
    void setRating(int rating);
    void setReleaseDate(String releaseDate);
    void setDuration(int duration);

    Films build();
}
