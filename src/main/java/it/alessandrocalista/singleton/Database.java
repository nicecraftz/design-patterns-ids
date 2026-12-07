package it.alessandrocalista.singleton;

public final class Database {
    private static Database instance;

    private Database() {

    }

    public static Database getInstance() {
        if(instance == null) instance = new Database();
        return instance;
    }

    public void hello() {
        System.out.println("Ciao dall'oggetto: " + hashCode() + "!");
    }
}
