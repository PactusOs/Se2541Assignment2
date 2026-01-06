package org.example.entities;

import java.util.ArrayList;

public class SportClub extends Student {
    ArrayList<String> clubs = new ArrayList<>();

    public SportClub() {
        clubs.add("AFC");
        clubs.add("ALK");
        clubs.add("AVT");
        clubs.add("SPS");
        clubs.add("DXD");
        clubs.add("TXT");
    }
}
