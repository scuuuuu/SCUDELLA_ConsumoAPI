package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Database {
    private Connection connection;
    private static Database instance;

    private Database() throws SQLException {
        connection = DriverManager.getConnection("jdbc:sqlite:database.db");
    }
    public static Database getInstance() throws SQLException {
        if(instance == null){
            instance=new Database();
        }
        return instance;
    }
    public void InsertPokemon(Pokemon pokemon) throws SQLException {
        if(!testConnection()){
            throw new SQLException();
        }
        String query = "INSERT INTO Pokemon (IdPokemon, Nome, Tipo1, Tipo2) VALUES (?, ?, ?, ?)";
        PreparedStatement statement = null;
        try{
            statement = connection.prepareStatement(query);
            statement.setInt(1,pokemon.id());
            statement.setString(2,pokemon.name());
            statement.setString(3,pokemon.types().getFirst().type().name());
            statement.setString(4,pokemon.types().getLast().type().name());
            statement.execute();
        }catch(SQLException e){
            throw new SQLException("Errore");
        }
    }

    public boolean testConnection(){
        try {
            return connection.isValid(5);
        } catch (SQLException e) {
            return false;
        }
    }
}
