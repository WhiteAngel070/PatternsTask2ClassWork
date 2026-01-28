import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private List<User> users;

    public UserManager() {
        this.users = new ArrayList<>();
    }

    public void addUser(User user) {
        this.users.add(user);
    }

    private User findUser(String email){
        for(User user : this.users) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }

    public void removeUser(String email) {
         User user = findUser(email);
         if (user != null) {
             this.users.remove(user);
         }
    }

    public void updateUser(String email, String newEmail, String newName, String newRole) {
        User user = findUser(email);
        if (user != null) {
            user.setName(newName);
            user.setEmail(newEmail);
            user.setRole(newRole);
        }
    }

    public void printUsers(){
        for(User user : this.users){
            System.out.println(user);
        }
    }
}


