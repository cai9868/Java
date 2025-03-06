package Uesr;

import Operation.IOPeration;

public abstract class User {
    protected String name;
    public IOPeration[] ioPerations;

    public User(String name) {
        this.name = name;
    }
    public abstract  int menu();


}
