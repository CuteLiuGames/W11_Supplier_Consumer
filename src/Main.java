import java.util.function.Consumer;
import java.util.function.Supplier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Supplier<Double> supplier = Math::random;
        System.out.println(supplier.get());

        Consumer<String> c1 = s1 -> System.out.println(s1 + " | c1");
        Consumer<String> c2 = s2 -> System.out.println(s2 + " | c2");
        c1.andThen(c2).accept("Hello!");

    }
}