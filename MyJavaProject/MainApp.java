import mathops.MathHelper;
import stringops.StringHelper;

public class MainApp {
    public static void main(String[] args) {
        MathHelper math = new MathHelper();
        StringHelper str = new StringHelper();

        System.out.println("Sum: " + math.add(10, 20));
        System.out.println("Uppercase: " + str.toUpper("hello java"));
    }
}
