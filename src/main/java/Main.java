import java.util.Scanner;
// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

public class Main {
  public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
    System.out.println("Podaj wysokosc: ");
    int wysokosc = sc.nextInt();
    System.out.println("Podaj znak: ");
    char znak = sc.next().charAt(0);
    for (int i = 0; i < wysokosc; i++){
        for (int j = 0; j < wysokosc-i-1; j++){
            System.out.print(" ");
        }
        for (int j = 0; j <= i; j++){
            System.out.print(znak);
        }
        System.out.println();
    }
  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}