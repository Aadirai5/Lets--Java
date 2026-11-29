// Creates a fixed-size List view backed by an object/reference-type array.
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {

        String[] arr = {"Apple", "Banana", "Mango"};

        List<String> list = Arrays.asList(arr);

        System.out.println(list);
    }
}