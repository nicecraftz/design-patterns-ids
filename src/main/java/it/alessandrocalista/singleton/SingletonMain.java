package it.alessandrocalista.singleton;

public class SingletonMain {
    static void main() {
        Database.getInstance().hello();
        Database.getInstance().hello();
    }
}
