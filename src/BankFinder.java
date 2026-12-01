import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Scanner;

public class BankFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first 3 digits of your bank account: ");
        String prefix = scanner.nextLine().trim();

        if (prefix.length() != 3 || !prefix.matches("\\d{3}")) {
            System.out.println("Invalid input. Please enter exactly 3 digits.");
            return;
        }

        String urlString = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";
        boolean found = false;

        try {
            URL url = URI.create(urlString).toURL();
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(url.openStream(), Charset.forName("Windows-1250")))) {

                String line;
                while ((line = br.readLine()) != null) {
                    if (line.startsWith(prefix)) {
                        String[] columns = line.split("\t");
                        if (columns.length >= 2) {
                            String bankNumber = columns[0].trim();
                            String bankName = columns[1].trim();
                            System.out.println("Abbreviated bank number: " + bankNumber);
                            System.out.println("Bank name: " + bankName);
                            found = true;
                            break;
                        }
                    }
                }
            }

            if (!found) {
                System.out.println("No bank found matching the digits: " + prefix);
            }

        } catch (IOException e) {
            System.out.println("Error loading data from NBP: " + e.getMessage());
        }
    }
}