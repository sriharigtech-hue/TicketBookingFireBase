package com.example.ticketbookingfb.model;

import com.google.firebase.database.PropertyName;

public class Location {

    private int Id;
    private String Name;

    public Location() {
        // Needed empty constructor for Firebase
    }

    public int getId() {
        return Id;
    }


    public void setId(int id) {
        this.Id = id;
    }


    public String getName() {
        return Name;
    }


    public void setName(String name) {
        this.Name = name;
    }

    @Override
    public String toString() {
        return Name; // spinner will display country name
    }
}
