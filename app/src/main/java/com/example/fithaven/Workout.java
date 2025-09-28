package com.example.fithaven;


//model for each workout
public class Workout {
    private String name;
    private String instructions;
    private int durationSeconds;

    public Workout(String name, String instructions, int durationSeconds){
        this.name = name;
        this.instructions = instructions;
        this.durationSeconds = durationSeconds;
    }

    public String getName(){return name;}
    public String getInstructions(){return instructions;}
    public int getDurationSeconds(){return durationSeconds;}
}
