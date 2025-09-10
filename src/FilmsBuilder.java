public class FilmsBuilder implements FilmsInterface {
    private Films films=new Films();
    @Override
    public void setTitle(String title) {
        films.setTitle(title);
    }

    @Override
    public void setGenre(String genre) {
        films.setGenre(genre);
    }

    @Override
    public void setDirector(String director) {
        films.setDirector(director);
    }

    @Override
    public void setMainActor(String mainActor) {
        films.setMainActor(mainActor);
    }

    @Override
    public void setRating(int rating) {
        films.setRating(rating);
    }

    @Override
    public void setReleaseDate(String releaseDate) {
        films.setReleaseDate(releaseDate);
    }

    @Override
    public void setDuration(int duration) {
        films.setDuration(duration);
    }

    @Override
    public Films build() {
        return films;
    }
}
