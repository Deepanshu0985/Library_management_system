package user;

import Books.Book;

public abstract class User {
    protected int id;
    protected String name;
    protected String email;
    String role;

    public abstract String getRole();

    // Optionally add constructor
    public User(int id, String name, String email, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email;}
    public void showuser(){
        System.out.println("User ID: " + id + ", Name: " + name + ", Email: " + email + ", Role: " + role);
    }
}
