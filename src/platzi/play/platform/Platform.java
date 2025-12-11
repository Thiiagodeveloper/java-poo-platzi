package platzi.play.platform;

import platzi.play.contenido.Movie;

import java.util.ArrayList;
import java.util.List;

public class Platform {
    public String name;
    public List<Movie> content;


    public Platform(String name){
        this.name = name;
        this.content = new ArrayList<>();
    }

    public void add(Movie element){
        this.content.add(element);
    }

    public void delete(Movie element){
        this.content.remove(element);
    }

    public void showTitles(){
        for(Movie movie : content){
            System.out.println(movie.getName());
        }
    }

    public String getName() {
        return name;
    }

    public List<Movie> getContent() {
        return content;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContent(List<Movie> content) {
        this.content = content;
    }
}


