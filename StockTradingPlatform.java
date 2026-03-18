import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class User {
    double balance = 10000;
    HashMap<String, Integer> portfolio = new HashMap<>();
}

public class StockTradingPlatform {

    static ArrayList<Stock> market = new ArrayList<>();
    static User user = new User();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample stocks
        market.add(new Stock("TCS", 3500));
        market.add(new Stock("Infosys", 1500));
        market.add(new Stock("Reliance", 2800));

        while (true) {
            System.out.println("\n1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewMarket();
                    break;
                case 2:
                    buyStock(sc);
                    break;
                case 3:
                    sellStock(sc);
                    break;
                case 4:
                    viewPortfolio();
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void viewMarket() {
        for (Stock s : market) {
            System.out.println(s.name + " : ₹" + s.price);
        }
    }

    static void buyStock(Scanner sc) {
        System.out.print("Enter stock name: ");
        String name = sc.next();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        for (Stock s : market) {
            if (s.name.equalsIgnoreCase(name)) {
                double cost = s.price * qty;

                if (user.balance >= cost) {
                    user.balance -= cost;
                    user.portfolio.put(name,
                        user.portfolio.getOrDefault(name, 0) + qty);

                    System.out.println("Stock bought!");
                } else {
                    System.out.println("Insufficient balance.");
                }
                return;
            }
        }
        System.out.println("Stock not found.");
    }

    static void sellStock(Scanner sc) {
        System.out.print("Enter stock name: ");
        String name = sc.next();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (user.portfolio.containsKey(name) &&
            user.portfolio.get(name) >= qty) {

            for (Stock s : market) {
                if (s.name.equalsIgnoreCase(name)) {
                    double revenue = s.price * qty;
                    user.balance += revenue;

                    user.portfolio.put(name,
                        user.portfolio.get(name) - qty);

                    System.out.println("Stock sold!");
                    return;
                }
            }
        } else {
            System.out.println("Not enough stock.");
        }
    }

    static void viewPortfolio() {
        System.out.println("\nBalance: ₹" + user.balance);
        System.out.println("Your Stocks:");

        for (String key : user.portfolio.keySet()) {
            System.out.println(key + " : " + user.portfolio.get(key));
        }
    }
}