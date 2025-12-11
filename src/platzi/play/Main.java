package platzi.play;

import platzi.play.Util.ScannerUtils;
import platzi.play.contenido.Movie;
import platzi.play.platform.Platform;
import platzi.play.platform.User;
import java.time.LocalDate;

public class Main {
    public static final String VERSION = "1.0.0";
    public static final String NAME_PLATFORM = "Crunchyrol";

    public static void main(String[] args) {
        Platform platform = new Platform(NAME_PLATFORM);
        System.out.println("Crunchyrol v" + VERSION);

        String name = ScannerUtils.captureText("Name of content");
        String gender = ScannerUtils.captureText("Name of gender");
        int duration = ScannerUtils.captureInt("Duration of content");
        double qualification = ScannerUtils.captureDouble("Calification content");


        //Movie
        Movie movie = new Movie(name, gender, duration, qualification);
        Movie movie2 = new Movie("Bleach","Seinin",200,5);
        System.out.println(movie.getCardMovie());

        //Platform
        platform.add(movie);
        platform.add(movie2);
        System.out.println("Numbers of elemetns in platform: " + platform.getContent().size());

        platform.showTitles();


        //User
        User user = new User("Santiago","santiagoloaiza@gmail.com");

        user.watchMovie(movie);


    }
}
