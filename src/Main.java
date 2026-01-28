public class Main {
    public static void main(String[] args) {
        UserManager userManager = new UserManager();

        userManager.addUser(new User("Didarbek Ramazanov", "didarchiktop@gmail.com", "user"));
        userManager.addUser(new User("Artem Shypenko", "shupenkoart@gmail.com", "user"));
        userManager.addUser(new User("Anton Olshanskiy", "antoshka666@gmail.com", "user"));

        userManager.removeUser("didarchiktop@gmail.com");
        userManager.printUsers();
    }
}