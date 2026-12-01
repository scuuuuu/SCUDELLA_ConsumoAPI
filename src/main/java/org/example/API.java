package org.example;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {
    private final String urlBase = "https://pokeapi.co/api/v2/";
    private HttpClient client; //libreria che fa da client http
    private static API instance;
    private API() {
        client = HttpClient.newHttpClient();
    }
public static API getInstance() {
        if(instance == null){
            instance = new API();
        }
        return instance;
}
    public Pokemon getPokemonByName(String name) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(urlBase + "pokemon/" + name))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if(response.statusCode() != 200) {
            throw new IOException("Errore " + response.statusCode());
        }
        Gson gson = new Gson();

        return gson.fromJson(response.body(), Pokemon.class);//gli attributi devono avere lo stesso nome di quelli del json senno scoppia
        //viene deserializzato solo i parametri che gli vengono passati
    }
    public Pokemon getPokemonById(int id) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(urlBase + "/pokemon/" + id))
                .build();

        HttpResponse<String> response=client.send(request,HttpResponse.BodyHandlers.ofString());
        if(response.statusCode()!=200){
            throw new IOException("Errore: "+response.statusCode());
        }

        Gson gson = new Gson();

        Pokemon pokemon = gson.fromJson(response.body(),Pokemon.class);
        return pokemon;
    }

}
