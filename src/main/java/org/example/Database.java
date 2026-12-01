package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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

    public Pokemon getPokemon(int id) throws SQLException {
        if(!testConnection()){
            throw new SQLException();
        }
        String query =  "SELECT * FROM Pokemon WHERE IdPokemon = ?";
        try{
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            ResultSet set=statement.executeQuery();
            if(set.next()){
                int idPokemon=set.getInt("IdPokemon");
                String name=set.getString("Nome");
                Type tipo1=new Type(set.getString("Tipo1"));
                Type tipo2=new Type(set.getString("Tipo2"));
                Types types1=new Types(tipo1);
                Types types2=new Types(tipo2);
                List<Types> lista=new ArrayList<Types>();
                lista.add(types1);
                lista.add(types2);
                return new Pokemon(idPokemon,name,lista);
            }else{
                return null;
            }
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
