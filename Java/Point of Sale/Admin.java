
/**
 * Write a description of class Admin here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Admin
{
    public int id;
    public String name;
    private String username;
    private String password;
    
    public Admin (int id, String name, String username, String password) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
    }
    
    // Boolean method to determine if the password is entered correctly
    public boolean validatePassword(String inputPassword) {
        if (this.password.equals(inputPassword)) {
            return true;
        }
        else
        {
            return false;
        }
    }
    
    // Method to add a new admin.
    public void add() {
        System.out.println("Admin has been added.");
    }
    
    // Method to update the user password if they request it.
    public void update(String updatePassword) {
        this.password = updatePassword;
        System.out.println("Admin has been updated.");
    }

}


