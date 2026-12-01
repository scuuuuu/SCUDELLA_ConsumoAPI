import org.example.API;
import org.example.Database;
import org.example.Pokemon;

import static java.lang.IO.println;
import static java.lang.IO.readln;

void main(){
    API api = API.getInstance();
    Database database=null;
    try {
        database = Database.getInstance();
    }catch(Exception e){
        println("errore db"+e.getMessage());
    }
    Pokemon pokemon=null;
    do{
        String id=readln("Inserisci id di un pokemon:");
        try{
            pokemon=database.getPokemon(Integer.parseInt(id));
        }catch(Exception e){
            println("Errore: "+e.getMessage());
        }
        if(pokemon==null){
            try{
                pokemon=api.getPokemonById(Integer.parseInt(id));
                println(pokemon);
                database.InsertPokemon(pokemon);
                println("pokemon aggiunto al database");
            }catch(Exception e){
                System.err.println(e.getMessage());
            }
        }else{
            println("Pokemon già presente nel db");
            println(pokemon);   
        }
    }while(true);

}