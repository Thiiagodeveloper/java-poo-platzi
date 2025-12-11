package platzi.play.contenido;

import java.time.LocalDate;

public class Movie {
    public String name;
    public String decription;
    public String gender;
    public int duration;
    public double qualification;
    public LocalDate dateRelease;
    public boolean available;

    public Movie(String name, String gender, int duration){
        this.name = name;
        this.duration = duration;
        this.dateRelease = LocalDate.now();
        this.gender = gender;
        this.available = true;

    }

    public Movie(String name, String gender, int duration, double qualification) {
        this(name,gender,duration);
        this.score(qualification);;
    }

    public void reproduce(){
        System.out.println("Reproducing .." + name);
    }

    public String getCardMovie(){
        return name + "(" + dateRelease.getYear() + ")" + "\n" +
                "Gender: " + gender + "\n" +
                "qualification: " + qualification + "/5";
    }

    public void score(double calification){
        if(calification >= 0 && calification <= 5){
            this.qualification = calification;
        }
    }

    public boolean isPopular(){
        return qualification >= 4;
    }

    public String getName(){
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getDecription() {
        return decription;
    }

    public int getDuration() {
        return duration;
    }

    public LocalDate getDateRelease() {
        return dateRelease;
    }

    public boolean isAvailable() {
        return available;
    }


    public void setDecription(String decription) {
        this.decription = decription;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

