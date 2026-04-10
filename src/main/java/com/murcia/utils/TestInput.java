import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class TestInput {
  public static void main(String args[]) {
    String name = "";
    int x=10;
    int y=25;
    int z=x+y;
    System.out.println(Double.parseDouble("4"));
    int t = Input.readInt("Input int: ");
    System.out.println("int: " + t);
    double f = Input.readReal("Input real: ");
    System.out.println("real: " + f);

    name = Input.readText("Input name: ");
    System.out.println("name: " + name);
  }
}

class Input {
    private static Scanner scn = new Scanner(System.in);

    public static double readReal(String mss) {
        String aux = readText(mss).replace(',', '.');
        if (Pattern.compile("^(-+)*\\d*(.\\d*)?$").matcher(aux).find())
            return Double.parseDouble(aux);
        return 0;
    }

    public static int readInt(String mss) {
        return (int)readReal(mss);
    }

    public static String readText(String mss) {
        System.out.print(mss);
        return scn.nextLine();
    }
}