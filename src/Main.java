import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> nomes = Arrays.asList("Ana", "Bruno", "Carlos", "Amanda", "Beatriz");

        FiltroNome filtroNome = nome -> nome.startsWith("A");

        System.out.println("Nomes que começam com a letra A:");

        nomes.stream()
                .filter(nome -> filtroNome.testar(nome))
                .forEach(System.out::println);
    }
}