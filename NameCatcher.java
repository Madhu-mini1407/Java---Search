import java.util.ArrayList;

public class NameCatcher {
    public static void main(String[] args) {

        ArrayList<String> namesList = new ArrayList<>();

        namesList.add("Harry");
        namesList.add("Hermione");
        namesList.add("Ron");

        String targetName = "Hermione";

        namesList.forEach(name -> {
            if (name.equals(targetName)) {
                System.out.println("Eureka!");
            }
        });
    }
}