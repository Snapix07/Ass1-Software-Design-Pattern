public class FilmDirector {
    public Films constructTheBoys(FilmsBuilder builder) {
        builder.setTitle("The Boys");
        builder.setGenre("Superhero");
        builder.setDirector("Eric Kripke");
        builder.setMainActor("Karl Urban");
        builder.setRating(8);
        builder.setReleaseDate("2019-07-26");
        builder.setDuration(60);
        return builder.build();
    }
}
