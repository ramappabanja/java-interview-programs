public class ReferenceTest {
    public static void main(String[] args) {
        User user = new User("Ramappa");
        modify(user);
        System.out.println(user.getName()); // Result: Adhvaith

        reset(user);
        System.out.println(user.getName()); // Result: Still Adhvaith
    }

    public static void modify(User u) {
        u.setName("Adhvaith"); // Changes the object attribute at the address
    }

    public static void reset(User u) {
        u = new User("Guest"); // Points the local variable 'u' to a NEW address
        // The original 'user' variable in main() still points to the old address
    }
}