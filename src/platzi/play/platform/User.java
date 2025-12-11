package platzi.play.platform;

import platzi.play.contenido.Movie;

import java.time.LocalDate;

public class User {
    public String name;
    public String email;
    public LocalDate dateRegistrer;
//  public String password;

    public User(String name, String email){
        this.name = name;
        this.email = email;
        dateRegistrer = LocalDate.now();
    }

    public void watchMovie(Movie movie){
        System.out.println(name + " is watching ");
        movie.reproduce();
    }


    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public User(String name) {
        this.name = name;
    }
}
