// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    System.out.println("Podaj pierwszą liczbę (a): ");
    int a = scanner.nextInt();
    System.out.println("Podaj drugą liczbę (b): ");
    int b = scanner.nextInt();

    int sum = a + b;
    System.out.println("Suma liczb " + a + " i " + b + " wynosi: " + sum);
    scanner.close();
  
    
    
  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}