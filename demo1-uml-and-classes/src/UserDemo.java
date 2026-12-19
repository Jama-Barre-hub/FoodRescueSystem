/*
 * Project: Food Rescue System (BICS 1304 Practical Demo 1, Group 5)
 * Author: Jama Barre Adan
 * Matric Number: 2516191
 */

/**
 * Demonstrates the User class: create an object, read its values,
 * update the name and email, and confirm that the ID is unchanged.
 */
public class UserDemo {

    public static void main(String[] args) {
        User user = new User("U001", "Ali", "ali@example.com");
        System.out.println("ID: " + user.getUserId());
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());

        user.setName("Ali Hassan");
        user.setEmail("ali.hassan@example.com");
        System.out.println("Updated name: " + user.getName());
        System.out.println("Updated email: " + user.getEmail());
        System.out.println("Unchanged ID: " + user.getUserId());
    }
}
