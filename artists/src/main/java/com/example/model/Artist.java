package com.example.model;

import java.util.List;
import java.util.ArrayList;

public class Artist {

    private Integer id;
    private String name;
    private String nationality;
    private List<Track> tracks = new ArrayList<>();

    public Artist(String name, String nationality){
        this.name=name;
        this.nationality=nationality;
        this.id=-1;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getNationality() {
        return nationality;
    }
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    
    
}
