package org.example.entities;

import java.util.ArrayList;

public class Sport extends Student {
    ArrayList<String> sports = new ArrayList<>();

    public Sport() {
        sports.add("AFC");
        sports.add("ALK");
        sports.add("AVT");
        sports.add("SPS");
        sports.add("DXD");
        sports.add("TXT");
    }
}
