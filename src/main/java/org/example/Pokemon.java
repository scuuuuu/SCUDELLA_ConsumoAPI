package org.example;

import java.util.List;

//record immutabile
public record Pokemon(int id, String name, List<Types> types) {

}
