//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FilmDirector filmDirector = new FilmDirector();
        FilmsBuilder filmsBuilder = new FilmsBuilder();

        Films film = filmDirector.constructTheBoys(filmsBuilder);
        System.out.println(film);
    }
}